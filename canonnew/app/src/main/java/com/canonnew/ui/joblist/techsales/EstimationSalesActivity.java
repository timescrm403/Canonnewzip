package com.canonnew.ui.joblist.techsales;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.QuotationList;
import com.canonnew.model.TaxList;
import com.canonnew.ui.joblist.adapter.QuotationAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public  class EstimationSalesActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener,OnImageClickListener {

    private WebView webView;
    private EditText edtModelName,edtHsn,edtRate,edtSubject;
    private EditText edt1,edt2,edt3,edt4,edt5,edt6,edt7,edt8;
    private String st1,st2,st3,st4,st5,st6,st7,st8,sSubject;
    private Spinner gstSpinner;
    private TextView txtQuantity,txtAdd,txtClear,txtWholeAmount;
    private String sModelname,sHsn,sRate,sQuantity,sGst,sTotalBasic,sTaxAmount,sTotalAmount;
    private ImageView imgAdd,imgSub;
    public  int i;
    public QuotationAdapter quotationAdapter;
    private RecyclerView recyclerView;
    private TaxList taxList;
    private Retrofit mClient;
    private API mAPI;
    private static List<QuotationList> quotationList = new ArrayList<>();
    private Button btnAddQuotation;
    String Amount1,customerID,machineID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estimation_sales);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            customerID = bundle.getString("customerID");
            machineID = bundle.getString("MachineID");

        }

        init();
    }

    private void init() {

        mClient = RestAdapter.getInstance().getRetrofit1();
        mAPI = mClient.create(API.class);

        gstSpinner = (Spinner) findViewById(R.id.gst_id);
        gstSpinner.setOnItemSelectedListener(this);
        txtQuantity = (TextView) findViewById(R.id.quantity_id);
        txtAdd = (TextView) findViewById(R.id.add_id);
        txtAdd.setOnClickListener(this);
        txtClear = (TextView) findViewById(R.id.clear_id);
        txtWholeAmount = (TextView) findViewById(R.id.wholeamount_id);
        txtClear.setOnClickListener(this);
        edtModelName = (EditText) findViewById(R.id.model_name_id);
        edtHsn = (EditText) findViewById(R.id.hsn_id);
        edtRate = (EditText) findViewById(R.id.rate_id);
        imgAdd = (ImageView) findViewById(R.id.increment_btn);
        imgSub = (ImageView) findViewById(R.id.decrement_btn);
        imgAdd.setOnClickListener(this);
        imgSub.setOnClickListener(this);

        btnAddQuotation = (Button) findViewById(R.id.addQuotation_id);
        btnAddQuotation.setOnClickListener(this);

        edtSubject = (EditText) findViewById(R.id.subject_id);
       // edt1 = (EditText) findViewById(R.id.ed1_id);
      //  edt2 = (EditText) findViewById(R.id.ed2_id);
       // edt3 = (EditText) findViewById(R.id.ed3_id);
       // edt4 = (EditText) findViewById(R.id.ed4_id);

       // edt5 = (EditText) findViewById(R.id.ed5_id);
       /// edt6 = (EditText) findViewById(R.id.ed6_id);
      //  edt7 = (EditText) findViewById(R.id.ed7_id);
      //  edt8 = (EditText) findViewById(R.id.ed8_id);

        //loadSpinner();
        getTax();
        quotationList.clear();

        recyclerView=(RecyclerView)findViewById(R.id.recyclerView);
        quotationAdapter = new QuotationAdapter(quotationList,this,null,1);
        final LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(quotationAdapter);


        if (quotationList.size()>0){
            addTotal();

        }

    }

    private void getTax(){

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mAPI.getTaxInfo("GetTaxInfo",id).enqueue(new Callback<TaxList>() {
                @Override
                public void onResponse(Call<TaxList> call, Response<TaxList> response) {
                    hideLoading();

                    if (response != null && response.body() != null) {
                        hideLoading();

                        taxList = response.body();
                        loadSpinner();
                    }

                }

                @Override
                public void onFailure(Call<TaxList> call, Throwable t) {
                    hideLoading();

                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }

    }

    @Override
    public void onClick(View v) {

        switch (v.getId()){

            case R.id.add_id:
                addData();

                break;

            case R.id.clear_id:
                clear();
                break;

            case R.id.increment_btn:
                i++;
                txtQuantity.setText(String.valueOf(i));
                break;

            case R.id.decrement_btn:
                if (i>0){
                    i--;
                    txtQuantity.setText(String.valueOf(i));
                }
                break;

            case R.id.addQuotation_id:
                if (AppPreferences.getBooleanValue(this, PreferenceKeys.keyIsAdmin)) {
                    update();

                }else {
                    passDataBill();
                }

                break;


        }

    }


    private void loadSpinner(){

        if (taxList.getTaxInfo() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();
            items.add("");
            for (int i = 0; i < taxList.getTaxInfo().size(); i++) {
                items.add(taxList.getTaxInfo().get(i).getRate());
            }
            generateSpinner(items, gstSpinner);
        }

    }

    private void generateSpinner( List<String> items, Spinner spinner) {
        ArrayAdapter aa = new ArrayAdapter(this, android.R.layout.simple_spinner_item, items);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(aa);
    }

    private void clear() {
        i=0;
        txtQuantity.setText("0");
        edtModelName.setText("");
        edtHsn.setText("");
        edtRate.setText("");
        loadSpinner();

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    public boolean validate(){
        boolean valid = true;

        sModelname = edtModelName.getText().toString();
        sModelname=sModelname.replace("'"," ");
        sModelname=sModelname.replace(","," ");
        sHsn = edtHsn.getText().toString();
        sRate = edtRate.getText().toString();
        sQuantity = txtQuantity.getText().toString();
        sGst=gstSpinner.getSelectedItem().toString();
        TextView errorText = (TextView)gstSpinner.getSelectedView();


        if (sModelname.isEmpty() ) {
            edtModelName.setError("Enter Description");
            valid = false;
        } else {
            edtModelName.setError(null);
        }

        if (sHsn.isEmpty() ) {
            edtHsn.setError("Enter Hsn");
            valid = false;
        } else {
            edtHsn.setError(null);
        }

        if (sRate.isEmpty() ) {
            edtRate.setError("Enter Price");
            valid = false;
        } else {
            edtRate.setError(null);
        }

        if (Integer.parseInt(sQuantity)<=0){
            txtQuantity.setError("Enter Quantity");
            valid = false;
        }
        else {
            txtQuantity.setError(null);
        }

        if (TextUtils.isEmpty(sGst)) {
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select Value");
            valid = false;
        }
        else {
            errorText.setError(null);

        }

        return valid;
    }

    private void addData() {
        if(!validate()){
            return;
        }
        else {
            //sHsn,sRate,sQuantity,sGst,sTotalBasic,sTaxAmount,sTotalAmount;

            Double c=Double.parseDouble(sQuantity)*Double.parseDouble(sRate);

            sTotalBasic=String.format("%.2f", c);

            Double d=Double.parseDouble(sTotalBasic)*(Double.parseDouble(sGst)/100);

            sTaxAmount=String.format("%.2f", d);

            Double e=Double.parseDouble(sTaxAmount)+Double.parseDouble(sTotalBasic);

            sTotalAmount=String.format("%.2f", e);

            // Toast.makeText(this, "hiiiii", Toast.LENGTH_SHORT).show();

            //  Toast.makeText(this, "hiiiii "+sTotalBasic, Toast.LENGTH_SHORT).show();

            // Toast.makeText(this, "hiiiii "+sTaxAmount, Toast.LENGTH_SHORT).show();

            // Toast.makeText(this, "hiiiii "+sTotalAmount, Toast.LENGTH_SHORT).show();

            getClientId();
            clear();

        }


    }

    private  void getClientId() {
        QuotationList quotationList1 = new QuotationList(sModelname,sHsn,sRate,sQuantity,sGst,sTotalBasic,sTaxAmount,sTotalAmount);
        quotationList.add(quotationList1);
        quotationAdapter.notifyDataSetChanged();
        Toast.makeText(getApplicationContext(),"Added",Toast.LENGTH_SHORT).show();
        addTotal();
    }

    private void addTotal(){
        double f=0;

        for (int i=0;i<quotationList.size();i++){
            f+=Double.valueOf(quotationList.get(i).gettotalAmount());
        }

        txtWholeAmount.setText(String.valueOf(Math.round(f)));

    }

    @Override
    public void onImageClick(String imageData, String imageCode) { }

    @Override
    public void onSumClick(int totalPrice) {
        addTotal();
    }

    @Override
    public void onSumDoubleClick(double totalprice) {

    }

    @Override
    public void onNextActivity(boolean onnextactivity) {

    }

    private void passDataBill() {

       /* if (quotationList.size()<0){
            Toast.makeText(getApplicationContext(),"Add quotations",Toast.LENGTH_SHORT).show();
            return;
        }*/
        Amount1=txtWholeAmount.getText().toString();

       // st1=edt1.getText().toString();
       // st2=edt2.getText().toString();
       // st3=edt3.getText().toString();
       // st4=edt4.getText().toString();

      //  st5=edt5.getText().toString();
       // st6=edt6.getText().toString();
       // st7=edt7.getText().toString();
       // st8=edt8.getText().toString();

        sSubject=edtSubject.getText().toString();
        sSubject=sSubject.replace("'"," ");
        sSubject=sSubject.replace(","," ");

        if (sSubject.equalsIgnoreCase("")){
            edtSubject.setError("Enter Subject");
            return;
        }

        if (quotationList.size()==0){
            Toast.makeText(getApplicationContext(), "Add Details", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent returnIntent = new Intent();
        returnIntent.putParcelableArrayListExtra("mylist2", (ArrayList<QuotationList>) quotationList);
        returnIntent.putExtra("totAmount", Amount1);

        returnIntent.putExtra("sSubject", sSubject);

       // returnIntent.putExtra("st1", st1);
       // returnIntent.putExtra("st2", st2);
       // returnIntent.putExtra("st3", st3);
       // returnIntent.putExtra("st4", st4);

       // returnIntent.putExtra("st5", st5);
       // returnIntent.putExtra("st6", st6);
       // returnIntent.putExtra("st7", st7);
       // returnIntent.putExtra("st8", st8);

        setResult(Activity.RESULT_OK,returnIntent);
        finish();
    }

    private void update(){

        Amount1=txtWholeAmount.getText().toString();

        st1=edt1.getText().toString();
        st2=edt2.getText().toString();
        st3=edt3.getText().toString();
        st4=edt4.getText().toString();

        st5=edt5.getText().toString();
        st6=edt6.getText().toString();
        st7=edt7.getText().toString();
        st8=edt8.getText().toString();

        sSubject=edtSubject.getText().toString();
        sSubject=sSubject.replace("'"," ");
        sSubject=sSubject.replace(","," ");

        ArrayList<String> selectedItems=null;
        try {
            selectedItems = new ArrayList<String>();

            for (int i = 0; i < quotationList.size(); i++) {
                selectedItems.add(quotationList.get(i).getmodel()+","+quotationList.get(i).gethsn()+","+quotationList.get(i).getprice()+","+quotationList.get(i).getquantity()+","+quotationList.get(i).getgst()+","+quotationList.get(i).gettotalBasic()+","+quotationList.get(i).gettaxAmount()+","+quotationList.get(i).gettotalAmount());

            }
            selectedItems.size();
        } catch (Exception e) {
            e.printStackTrace();
        }


        if (Helper.isConnected(this)) {

            showLoadingDialog(this);

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<ResponseBody> call = api.AdminEstimateJob(AppPreferences.getStringValue(this, PreferenceKeys.keyAdminId),customerID,machineID,selectedItems,Amount1,sSubject,st1,st2,st3,st4,st5,st6,st7,st8,id);
            call.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    hideLoading();

                    if (response != null && response.body() != null) {

                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        if (Helper.isValidJSONFormat(responseMessage)) {
                            try {
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                if (jsonObject.has("ReOpen")) {
                                    Toast.makeText(getApplicationContext(), "Repair Letter updated", Toast.LENGTH_LONG).show();
                                    // suggestionMailDialog();
                                    //setResult(RESULT_OK);
                                    finish();
                                } else {
                                    Toast.makeText(getApplicationContext(), "Repair Letter couldn't updated", Toast.LENGTH_LONG).show();
                                }

                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }

                    } else {
                        Toast.makeText(getApplicationContext(), "JOB status could not updated", Toast.LENGTH_LONG).show();

                    }
                    hideLoading();
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    Toast.makeText(getApplicationContext(), "JOB status could not updated", Toast.LENGTH_LONG).show();
                }
            });


        } else {
            Helper.showAlert(this, "Internet is not connected");


        }

    }


}
