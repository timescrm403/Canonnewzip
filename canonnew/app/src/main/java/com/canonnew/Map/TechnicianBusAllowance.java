package com.canonnew.Map;

import android.app.DatePickerDialog;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.Amount;
import com.canonnew.model.TechnicianExpenseList;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class TechnicianBusAllowance extends AppCompatActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener  {

    private  TextView Empname,Date,AdvAmount,Availablebalance,expensetitle,title;

    String date,advAmount="0",strCommittedDate;
    final Calendar myCalendar = Calendar.getInstance();
    private  Spinner TransactionType;
    private  List<TechnicianExpenseList> technicianExpenseLists = new ArrayList<>();


    private Amount amountlist;
    LinearLayout amountlayout,creditlayout,titlelay;
    EditText des,amountdebit,amountcredit;

    String des1,debamount1,creditamount1,type,jobid,expensetitle1="4";

    Button update;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_technician_bus_allowance);
        jobid = getIntent().getExtras().getString("cusDetails");
        //Toast.makeText(getApplicationContext(),jobid,Toast.LENGTH_SHORT).show();

        init();

        if (AppPreferences.getBooleanValue(TechnicianBusAllowance.this, PreferenceKeys.keyisSales)){
          //  expensetitle.setText("Sales Executive Expense");
        }
        else {
           // expensetitle.setText(" Technician Expense");

        }

    }



    private void init() {

        Empname=(TextView)findViewById(R.id.empname);
        Date=(TextView)findViewById(R.id.date_id);
        AdvAmount=(TextView)findViewById(R.id.advanceamount);
        Availablebalance=(TextView)findViewById(R.id.availablebalance);
        titlelay=(LinearLayout)findViewById(R.id.titlelay);

        TransactionType=(Spinner) findViewById(R.id.transactiontype);
        TransactionType.setOnItemSelectedListener(this);

        amountlayout=(LinearLayout) findViewById(R.id.busamount);
        creditlayout=(LinearLayout) findViewById(R.id.creditoramount);
        expensetitle=(TextView)findViewById(R.id.expensetitle);




        des=findViewById(R.id.description);
        amountdebit=findViewById(R.id.amount);
        amountcredit=findViewById(R.id.amount1);
        update=(Button) findViewById(R.id.update_id);
        update.setOnClickListener(this);


        final Calendar c = Calendar.getInstance();
        loadspinner();
        getdata();

        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
        date = df.format(c.getTime());


        Empname.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName));
        Date.setText(date);
        strCommittedDate=Date.getText().toString();



        DatePickerDialog.OnDateSetListener date = new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                // TODO Auto-generated method stub
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "MM/dd/yy"; //In which you need put here
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.UK);
                Date.setText(sdf.format(myCalendar.getTime()));
                strCommittedDate = Date.getText().toString();
            }

        };
        Date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(TechnicianBusAllowance.this, date, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });


    }


    private void getdata() {

        if (Helper.isConnected(TechnicianBusAllowance.this)) {
            showLoadingDialog(this);

            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            API api1 = RestAdapter.getInstance().getRetrofit().create(API.class);
            Call<Amount> register1 = api1.getTechAdvanceAmount("GetTechAdvanceAmount",AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId),id);
            register1.enqueue(new Callback<Amount>() {
                @Override
                public void onResponse(Call<Amount> call, Response<Amount> response) {
                    hideLoading();
                    if (response.body()!=null){
                        amountlist=response.body();
                        AdvAmount.setText(""+amountlist.getAdvanceAmount().get(0).getTotalAmountInHand());
                        advAmount=AdvAmount.getText().toString();
                        if(Integer.parseInt(advAmount)<=0){
                            update.setVisibility(View.GONE);
                        }
                    }

                }

                @Override
                public void onFailure(Call<Amount> call, Throwable t) {
                    hideLoading();

                    Helper.showAlert(TechnicianBusAllowance.this, "Could not able to fetch Machine details");

                }

            });


            hideLoading();


        } else {
            Helper.showAlert(TechnicianBusAllowance.this, "Internet is not connected");
        }
    }


    private void loadspinner() {

        List<String> categories = new ArrayList<String>();

        categories.add("");
        categories.add("Debitor");
        categories.add("Creditor ");


        generateSpinner(categories, TransactionType);


    }


    private void generateSpinner( List<String> items, Spinner spinner) {
        ArrayAdapter <String> aa   = new ArrayAdapter(this,R.layout.spinner_item, items){



           @Override
            public boolean isEnabled ( int position){
                if (position == 0) {
                    // Disable the second item from Spinner
                    return false;
                } else {
                   return true;
               }
            }



            @Override
            public View getDropDownView ( int position, View convertView,
                                          ViewGroup parent){
                View view = super.getDropDownView(position, convertView, parent);
                TextView tv = (TextView) view;
                if (position == 0) {
                    // Set the disable item text color

                    tv.setTextColor(Color.RED);



                } else {
                    tv.setTextColor(Color.BLACK);
                }
                return view;
            }


        };






        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(aa);
    }





    @Override
    public void onClick(View v) {
        switch (v.getId()){

            case R.id.update_id:


                update();
                //Toast.makeText(getApplicationContext(),des1,Toast.LENGTH_SHORT).show();
               // Toast.makeText(getApplicationContext(),type,Toast.LENGTH_SHORT).show();
                //Toast.makeText(getApplicationContext(),creditamount1,Toast.LENGTH_SHORT).show();


            default:
                break;

        }


    }


    private void update() {








        ArrayList<String> editextvalues = new ArrayList<String>();



        des1=des.getText().toString();

        debamount1=amountdebit.getText().toString();

        creditamount1=amountcredit.getText().toString();
        editextvalues.add(expensetitle1+","+debamount1);

        type=TransactionType.getSelectedItem().toString();
        if(Integer.parseInt(debamount1)<=0){
            Toast.makeText(getApplicationContext(),"Enter Valid Amount",Toast.LENGTH_SHORT).show();
            return;
        }
       // Toast.makeText(getApplicationContext(),expensetitle1+","+debamount1,Toast.LENGTH_SHORT).show();



        if (Helper.isConnected(TechnicianBusAllowance.this)) {

            showLoadingDialog(this);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            Call<ResponseBody> register = api.updateTechExpense(editextvalues,AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId),strCommittedDate,des1,jobid,id);
            register.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    hideLoading();
                    Toast.makeText(TechnicianBusAllowance.this, "Updated ", Toast.LENGTH_LONG).show();

                    if (response != null && response.body() != null) {

                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        try {
                            //JSONArray jsonArray = new JSONArray(responseMessage);
                            JSONObject jsonObject = new JSONObject(responseMessage);
                            //JSONObject techObj = jsonArray.getJSONObject(0);
                            if (jsonObject.has("Info")) {
                                String result = jsonObject.getString("Info");
                                if (result.equals("true")) {
                                    hideLoading();

                                    Toast.makeText(TechnicianBusAllowance.this, "Updated ", Toast.LENGTH_LONG).show();
                                    setResult(RESULT_OK);
                                    finish();


                                } else {
                                    hideLoading();
                                    Toast.makeText(TechnicianBusAllowance.this, "Please Try again", Toast.LENGTH_LONG).show();

                                }

                            }
                        } catch (JSONException e) {
                            hideLoading();
                            e.printStackTrace();
                        }


                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(TechnicianBusAllowance.this, "Could not able to fetch Machine details");

                }
            });


        } else {
            Helper.showAlert(TechnicianBusAllowance.this, "Internet is not connected");
        }

    }












    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

        Spinner spinner = (Spinner) parent;

        if (spinner.getId() == R.id.transactiontype) {
            String title = parent.getItemAtPosition(position).toString();

            if (title.equals("")){
                return;
            }else {
                passdata(title);
            }

        }

    }




    private void passdata(String title) {

        if (title.equals("Debitor")){




        }


        else {


        }


    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
}
