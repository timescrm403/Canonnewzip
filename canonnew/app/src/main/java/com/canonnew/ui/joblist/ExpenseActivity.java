package com.canonnew.ui.joblist;

import android.app.Activity;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.Admin;
import com.canonnew.model.Expense;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONException;
import org.json.JSONObject;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class ExpenseActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener {
    private TextView TransacId, AvailBal, TxtDate;
    private Spinner Ledgername, Underledger, Transactype;
    private EditText Description, Amount;
    private Expense expense;
    String client, minusAmount;
    private Retrofit mClient;
    private API mAPI;
    private Button BtnUpdate;
    String date,avilablebalance="";
    Spinner Empname;
    private Admin admin;
    String strTransType;
    LinearLayout EmployeContainer;
    Toolbar t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expense);
        init();
        getDetails();
        // Toast.makeText(ExpenseActivity.this, "cancelled"+spinnerMap.get(Underledger.getSelectedItemPosition()), Toast.LENGTH_LONG).show();
    }

    private void init() {
        //TransacId = (TextView) findViewById(R.id.transactionid);
        mClient = RestAdapter.getInstance().getRetrofit();
        mAPI = mClient.create(API.class);
        Empname = (Spinner) findViewById(R.id.employeename);
        AvailBal = (TextView) findViewById(R.id.availablebalance);
        Ledgername = (Spinner) findViewById(R.id.ledgername);
        Ledgername.setOnItemSelectedListener(this);
        Underledger = (Spinner) findViewById(R.id.underledger);
        Underledger.setOnItemSelectedListener(this);
        Transactype = (Spinner) findViewById(R.id.transactiontype);
        Transactype.setOnItemSelectedListener(this);

        Description = (EditText) findViewById(R.id.desription);
        Amount = (EditText) findViewById(R.id.amount);
        TxtDate = (TextView) findViewById(R.id.date_id);

        BtnUpdate=(Button)findViewById(R.id.update_id);
        BtnUpdate.setOnClickListener(this);

        final Calendar c = Calendar.getInstance();

        EmployeContainer=(LinearLayout)findViewById(R.id.employeContainer_id);
        EmployeContainer.setVisibility(View.GONE);

        t1 =  findViewById(R.id.toolbar);
        t1.setTitle("");
        setSupportActionBar(t1);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);

        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
        date = df.format(c.getTime());
       // date=day+"-"+month+"-"+year;
       // c.set(year, month, day);


        TxtDate.setText(date);
       //Empname.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName));
        Amount.addTextChangedListener(new TextWatcher() {
                int f,c;
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                }
                @Override
                public void onTextChanged(CharSequence s, int i, int i1, int i2) {
                  //  dataListList.get(getAdapterPosition()).setPrice(editPrice.getText().toString());
                    if (strTransType.equals("Debitor")){
                        if (!s.toString().equals("")) {
                           double f=0.0;
                          double  c=0.0;
                            c = Double.parseDouble(s.toString());
                            f = (Double.parseDouble(minusAmount)-c);
                            AvailBal.setText(String.valueOf(f));
                        } else {
                            AvailBal.setText(minusAmount);
                        }
                    }else {
                        if (!s.toString().equals("")) {
                            f=0;
                            c=0;
                            c = Integer.parseInt(s.toString());
                            f = (Integer.parseInt(minusAmount)+c);
                            AvailBal.setText(String.valueOf(f));
                        } else {
                            AvailBal.setText(minusAmount);
                        }
                    }
                }
                @Override
                public void afterTextChanged(Editable editable) {
                }

            });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch(item.getItemId()){
            case android.R.id.home:
                setResult(Activity.RESULT_OK);
                finish();
                break;

        }
        return true;
    }
    private void getDetails() {

        if (Helper.isConnected(ExpenseActivity.this)) {
            showLoadingDialog(this);

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            Call<Expense> register = api.getLedgerbranch("GetLedgers",id,branchid);
            register.enqueue(new Callback<Expense>() {
                @Override
                public void onResponse(Call<Expense> call, Response<Expense> response) {

                    if (response != null && response.body() != null) {

                        expense = response.body();
                        loadJobDatas(expense);
                    }
                }
                @Override
                public void onFailure(Call<Expense> call, Throwable t) {
                    Helper.showAlert(ExpenseActivity.this, "Could not able to fetch Machine details");
                }
            });

            API api1 = RestAdapter.getInstance().getRetrofit().create(API.class);

            Call<Admin> call = api1.getAdminLocationsbranch("GetTechnicationList",id,branchid);
            call.enqueue(new Callback<Admin>() {
                @Override
                public void onResponse(Call<Admin> call, Response<Admin> response) {
                    hideLoading();
                    try {
                        if (response != null) {
                             admin = response.body();
                            loadTechnician(admin);
                        }
                        hideLoading();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                @Override
                public void onFailure(Call<Admin> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(ExpenseActivity.this, "Try Again");
                }
            });
            hideLoading();
        } else {
            Helper.showAlert(ExpenseActivity.this, "Internet is not connected");
        }
    }


    private void loadJobDatas(Expense expense) {
        if (expense != null) {
            if (expense.getLedgers() != null) {
                //String[] items = new String[expense.getLedgers().size()];
                List<String> items = new ArrayList<String>();
                items.add("");
                for (int i = 0; i < expense.getLedgers().size(); i++) {
                    items.add(expense.getLedgers().get(i).getLedgerName());
                }
                generateSpinner(items, Ledgername);
            }
            if (expense.getUnderLedgers() != null) {
               // String[] items = new String[expense.getUnderLedgers().size()];
                List<String> items = new ArrayList<String>();
                items.add("");
                for (int i = 0; i < expense.getUnderLedgers().size(); i++) {
                    items.add(expense.getUnderLedgers().get(i).getUnderLedger());
                }
                generateSpinner(items, Underledger);
            }
           // String[] items = {" Debitor", "Creditor"};
            List<String> items = new ArrayList<String>();
            items.add("");
            items.add("Debitor");
            items.add("Creditor");
            generateSpinner(items, Transactype);

        }
    }
    private void loadTechnician(Admin admin){
        if (admin != null) {
            if (admin.getTechnicationList() != null) {
               // String[] items = new String[admin.getTechnicationList().size()];
                List<String> items = new ArrayList<String>();
                items.add("");
                for (int i = 0; i < admin.getTechnicationList().size(); i++) {
                    items.add(admin.getTechnicationList().get(i).getEmpname());
                }
                generateSpinner(items, Empname);
            }
        }
    }


    private void generateSpinner( List<String> items, Spinner spinner) {
        ArrayAdapter aa = new ArrayAdapter(this, android.R.layout.simple_spinner_item, items);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(aa);
    }
    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.update_id:
               // Toast.makeText(getApplicationContext(), avilablebalance, Toast.LENGTH_SHORT).show();
                Update();
                break;
                default:
                    break;
        }
    }
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Spinner spinner = (Spinner) parent;
        if (spinner.getId() == R.id.ledgername) {
            try {
                client = parent.getItemAtPosition(position).toString();
                passdata(client);
            } catch (Exception e) {
                e.printStackTrace();
            }
            // Toast.makeText(getApplicationContext(), "" + client, Toast.LENGTH_SHORT).show();
            //do this
        }
        if (spinner.getId() == R.id.underledger) {
            try {
                String Check = parent.getItemAtPosition(position).toString();
                if (Check.equals("Advance Amount")){
                    EmployeContainer.setVisibility(View.VISIBLE);
                }
                else {
                    EmployeContainer.setVisibility(View.GONE);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            // Toast.makeText(getApplicationContext(), "" + client, Toast.LENGTH_SHORT).show();
            //do this
        }
        if (spinner.getId() == R.id.transactiontype) {
                strTransType = parent.getItemAtPosition(position).toString();
                 Amount.setText("");
                if (strTransType.equals("") || client.equals("")){
                    Amount.setEnabled(false);
                    Amount.setInputType(InputType.TYPE_NULL);
                    Amount.setFocusable(false);
                }
                else {
                    Amount.setEnabled(true);
                    Amount.setInputType(InputType.TYPE_CLASS_NUMBER);
                    Amount.setFocusable(true);
                    Amount.setFocusableInTouchMode(true);
                    Amount.setClickable(true);
                }
            // Toast.makeText(getApplicationContext(), "" + client, Toast.LENGTH_SHORT).show();
            //do this
        }

    }
    private void passdata(String client) {
        for (int i = 0; i < expense.getLedgers().size(); i++) {
            if (expense.getLedgers().get(i).getLedgerName().equals(client)) {
                // Toast.makeText(this, ""+clientLists.get(0).getMachineDetails().get(i).getQuotationId(), Toast.LENGTH_LONG).show();
                minusAmount = expense.getLedgers().get(i).getOpeningBalance();
                avilablebalance= expense.getLedgers().get(i).getOpeningBalance();
            }
        }
        if (strTransType.equals("") || client.equals("")){
            Amount.setEnabled(false);
            Amount.setInputType(InputType.TYPE_NULL);
            Amount.setFocusable(false);
        }
        else {
            Amount.setEnabled(true);
            Amount.setInputType(InputType.TYPE_CLASS_NUMBER);
            Amount.setFocusable(true);
            Amount.setFocusableInTouchMode(true);
            Amount.setClickable(true);
        }

        AvailBal.setText(minusAmount);

        /*if (client.equals("")){
            minusAmount="";
            AvailBal.setText(minusAmount);
            Amount.setEnabled(false);
            Amount.setInputType(InputType.TYPE_NULL);
            Amount.setFocusable(false);
        }else {
            AvailBal.setText(minusAmount);
            if (Integer.parseInt(minusAmount)<0){
                Amount.setEnabled(false);
                Amount.setInputType(InputType.TYPE_NULL);
                Amount.setFocusable(false);
            }
            else {
                Amount.setEnabled(true);
                Amount.setInputType(InputType.TYPE_CLASS_NUMBER);
                Amount.setFocusable(true);
                Amount.setFocusableInTouchMode(true);
                Amount.setClickable(true);

            }
        }*/
    }
    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
    public void Update() {
        String strLedgerName = Ledgername.getSelectedItem().toString();
        String strUnderLedgerName = Underledger.getSelectedItem().toString();
      //  String strTransType = Transactype.getSelectedItem().toString();
        String strDescription = Description.getText().toString();
        String strAmount = Amount.getText().toString();
        String strEmpName ="";
        strEmpName = Empname.getSelectedItem().toString();
      /*  if (TextUtils.isEmpty(strAmount)) {
            Amount.setError("Please enter Amount");
            Amount.requestFocus();
            return;
        }*/

        /*if (TextUtils.isEmpty(strDescription)) {
            Description.setError("Please enter Description");
            Description.requestFocus();
            return;
        }*/
        if (TextUtils.isEmpty(strLedgerName)) {
            TextView errorText = (TextView)Ledgername.getSelectedView();
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select Value");
            return;
        }
        if (TextUtils.isEmpty(strUnderLedgerName)) {
            TextView errorText = (TextView)Underledger.getSelectedView();
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select Value");
            return;
        }
        if (TextUtils.isEmpty(strTransType)) {
            TextView errorText = (TextView)Transactype.getSelectedView();
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select Value");
            return;
        }
        /*if (TextUtils.isEmpty(strEmpName)) {
            TextView errorText = (TextView)Empname.getSelectedView();
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select Value");
            return;
        }*/

        if (TextUtils.isEmpty(strAmount)) {
            Amount.setError("Please enter Amount");
            Amount.requestFocus();
            return;
        }
        if(Integer.parseInt(strAmount)>Integer.parseInt(avilablebalance)||Integer.parseInt(avilablebalance)<=0){
            Toast.makeText(getApplicationContext(), "Enter Correct Price", Toast.LENGTH_SHORT).show();
            return;
        }
        String strLedgerCode="";
        String strUnderLedgerCode="";
        String strEmpNameCode="";
        for (int i = 0; i < expense.getLedgers().size(); i++) {
            if (expense.getLedgers().get(i).getLedgerName().equals(strLedgerName)) {
                // Toast.makeText(this, ""+clientLists.get(0).getMachineDetails().get(i).getQuotationId(), Toast.LENGTH_LONG).show();
                strLedgerCode = expense.getLedgers().get(i).getLedgerId();
            }

        }
        for (int i = 0; i < expense.getUnderLedgers().size(); i++) {
            if (expense.getUnderLedgers().get(i).getUnderLedger().equals(strUnderLedgerName)) {
                // Toast.makeText(this, ""+clientLists.get(0).getMachineDetails().get(i).getQuotationId(), Toast.LENGTH_LONG).show();
                strUnderLedgerCode = expense.getUnderLedgers().get(i).getUnderLedgerId();
            }

        }
        if (strEmpName.equals("")){
           // Toast.makeText(getApplicationContext(),"hii ",Toast.LENGTH_SHORT).show();
            if (Helper.isConnected(this)) {
                showLoadingDialog(this);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
                String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

                mAPI.getUpdateLedgerbranchWithoutEmp("UpdateLedgers", date,strTransType,strAmount,strLedgerCode,strUnderLedgerCode,strDescription,AppPreferences.getStringValue(this, PreferenceKeys.keyAdminId),id,branchid).enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                        if (response.body() != null) {
                            String responseMessage = Helper.fromStream(response.body().byteStream());
                            try {
                                //JSONArray jsonArray = new JSONArray(responseMessage);
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                //JSONObject techObj = jsonArray.getJSONObject(0);
                                if (jsonObject.has("Info")) {
                                    String result = jsonObject.getString("Info");
                                    if (result.equals("true")) {
                                        hideLoading();
                                        Toast.makeText(ExpenseActivity.this, "Expenses Updated", Toast.LENGTH_LONG).show();
                                        getDetails();
                                        Amount.setText("");
                                        Description.setText("");
                                        minusAmount="";
                                    } else {
                                        hideLoading();
                                        Toast.makeText(ExpenseActivity.this, "Please Try again", Toast.LENGTH_LONG).show();
                                    }
                                }
                            } catch (JSONException e) {
                                hideLoading();
                                e.printStackTrace();
                            }
                        } else {
                            hideLoading();
                            Toast.makeText(ExpenseActivity.this, "Please try again", Toast.LENGTH_LONG).show();
                        }
                    }
                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        hideLoading();
                        Helper.showAlert(ExpenseActivity.this, "Could not Update Location. Try again.");

                    }
                });

            } else {
                Helper.showAlert(this, "Internet is not connected");
            }
        }else {
            for (int i = 0; i < admin.getTechnicationList().size(); i++) {
                if (admin.getTechnicationList().get(i).getEmpname().equals(strEmpName)) {
                    // Toast.makeText(this, ""+clientLists.get(0).getMachineDetails().get(i).getQuotationId(), Toast.LENGTH_LONG).show();
                    strEmpNameCode = admin.getTechnicationList().get(i).getEmpid();
                }
            }
            if (Helper.isConnected(this)) {
                showLoadingDialog(this);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
                String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

                mAPI.getUpdatebranchLedger("UpdateLedgers", date,strTransType,strAmount,strLedgerCode,strUnderLedgerCode,strDescription,AppPreferences.getStringValue(this, PreferenceKeys.keyAdminId),strEmpNameCode,id,branchid).enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        if (response.body() != null) {
                            String responseMessage = Helper.fromStream(response.body().byteStream());
                            try {
                                //JSONArray jsonArray = new JSONArray(responseMessage);
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                //JSONObject techObj = jsonArray.getJSONObject(0);
                                if (jsonObject.has("Info")) {
                                    String result = jsonObject.getString("Info");
                                    if (result.equals("true")) {
                                        hideLoading();
                                        Toast.makeText(ExpenseActivity.this, "Expenses Updated", Toast.LENGTH_LONG).show();
                                        getDetails();
                                        Amount.setText("");
                                        Description.setText("");
                                        minusAmount="";

                                    } else {
                                        hideLoading();
                                        Toast.makeText(ExpenseActivity.this, "Please Try again", Toast.LENGTH_LONG).show();

                                    }

                                }
                            } catch (JSONException e) {
                                hideLoading();
                                e.printStackTrace();
                            }
                        } else {
                            hideLoading();
                            Toast.makeText(ExpenseActivity.this, "Please try again", Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        hideLoading();
                        Helper.showAlert(ExpenseActivity.this, "Could not Update Location. Try again.");

                    }
                });

            } else {
                Helper.showAlert(this, "Internet is not connected");
            }
        }
    }
}