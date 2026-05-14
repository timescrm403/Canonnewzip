package com.canonnew.ui.admin;

import android.app.DatePickerDialog;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.AppointmentRegisterData;
import com.canonnew.model.EnquiryDataList;
import com.canonnew.model.MaterialDataList;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class AppointmentRegisterActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener {

    public TextView lblComittedDate,lblCallDate,txtQuantity,txtAdd,txtClear;
    private Spinner spinnerEnquiry,spinnerProduct;
    private ImageView imgAdd,imgSub;
    private RecyclerView recyclerView;
    private Button btnAddQuotation;
    String Amount1,customerID,machineID;
    private Retrofit mClient;
    private API mAPI;
    private EnquiryDataList enquiryDataList;
    private MaterialDataList materialDataList;
    public  int i;
    public String strProduct,strsubdescription,strquantity,strProductId,strCommittedDate,strCallDate,strEnquirform,strEnquiryId,strdescription;
    private EditText txtsubDescription,txtDescription;

    public ArrayList<AppointmentRegisterData> appointmentDataList=new ArrayList();
   String branchid="";
    public AppointmentRegisterAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointment_register);
        branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            customerID = bundle.getString("customerID");

        }
        init();
    }

    private void init() {


        mClient = RestAdapter.getInstance().getRetrofit1();
        mAPI = mClient.create(API.class);

        spinnerEnquiry = (Spinner) findViewById(R.id.enquiryForm_id);
        spinnerEnquiry.setOnItemSelectedListener(this);
        spinnerProduct = (Spinner) findViewById(R.id.product_id);
        spinnerProduct.setOnItemSelectedListener(this);
        txtQuantity = (TextView) findViewById(R.id.quantity_id);
        txtAdd = (TextView) findViewById(R.id.add_id);
        txtAdd.setOnClickListener(this);
        txtClear = (TextView) findViewById(R.id.clear_id);
        txtClear.setOnClickListener(this);
        final Calendar myCalendar = Calendar.getInstance();
        imgAdd = (ImageView) findViewById(R.id.increment_btn);
        imgSub = (ImageView) findViewById(R.id.decrement_btn);
        imgAdd.setOnClickListener(this);
        imgSub.setOnClickListener(this);
        lblComittedDate = findViewById(R.id.lblComittedDate);
        lblCallDate = findViewById(R.id.lblCallDate);
        SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MMM/yy", Locale.UK);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MMM/yy", Locale.UK);
        lblCallDate.setText(sdf1.format(myCalendar.getTime()));
        lblComittedDate.setText(sdf.format(myCalendar.getTime()));

        DatePickerDialog.OnDateSetListener date = new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                // TODO Auto-generated method stub
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "dd/MMM/yy"; //In which you need put here
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.UK);
                lblComittedDate.setText(sdf.format(myCalendar.getTime()));
                strCommittedDate = lblComittedDate.getText().toString();
            }

        };
        lblComittedDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(AppointmentRegisterActivity.this, date, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });

        DatePickerDialog.OnDateSetListener date1 = new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                // TODO Auto-generated method stub
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "dd/MMM/yy"; //In which you need put here
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.UK);
                lblCallDate.setText(sdf.format(myCalendar.getTime()));
                strCallDate = lblCallDate.getText().toString();
            }

        };
        lblCallDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(AppointmentRegisterActivity.this, date1, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });
        txtsubDescription = (EditText) findViewById(R.id.subdescription_id);
        txtDescription = (EditText) findViewById(R.id.description_id);
        btnAddQuotation =  findViewById(R.id.btnappointment_id);
        btnAddQuotation.setOnClickListener(this);

        recyclerView=(RecyclerView)findViewById(R.id.recyclerView);
        adapter = new AppointmentRegisterAdapter(appointmentDataList);
        final LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);

       getEnquiryData();
       getProductData();
    }

    private void getEnquiryData() {

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mAPI.getbranchEnquiryList("GetEnquiryFrom",id,branchid).enqueue(new Callback<EnquiryDataList>() {
                @Override
                public void onResponse(Call<EnquiryDataList> call, Response<EnquiryDataList> response) {
                    hideLoading();

                    if (response != null && response.body() != null) {
                        hideLoading();


                        enquiryDataList = response.body();
                        loadEnquiry();
                       // loadSpinner();
                    }

                }

                @Override
                public void onFailure(Call<EnquiryDataList> call, Throwable t) {
                    hideLoading();

                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void getProductData() {

        if (Helper.isConnected(this)) {
            //showLoadingDialog(this);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mAPI.getbranchMaterialList("GetMaterials",id,branchid).enqueue(new Callback<MaterialDataList>() {
                @Override
                public void onResponse(Call<MaterialDataList> call, Response<MaterialDataList> response) {
                    //hideLoading();

                    if (response != null && response.body() != null) {
                       // hideLoading();

                        materialDataList = response.body();
                        loadProduct();
                        // loadSpinner();
                    }

                }

                @Override
                public void onFailure(Call<MaterialDataList> call, Throwable t) {
                   // hideLoading();

                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }


    private void loadEnquiry(){
        if (enquiryDataList.getEnquiryList() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();
            items.add("");
            for (int i = 0; i < enquiryDataList.getEnquiryList().size(); i++) {
                items.add(enquiryDataList.getEnquiryList().get(i).getCompanyName());
            }
            generateSpinner(items, spinnerEnquiry);
        }
    }

    private void loadProduct(){
        if (materialDataList.getMaterialDetails() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();
            items.add("");
            for (int i = 0; i < materialDataList.getMaterialDetails().size(); i++) {
                items.add(materialDataList.getMaterialDetails().get(i).getDescription());
            }
            generateSpinner(items, spinnerProduct);
        }
    }


    private void generateSpinner( List<String> items, Spinner spinner) {
        ArrayAdapter aa = new ArrayAdapter(this, android.R.layout.simple_spinner_item, items);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(aa);
    }




    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            /*case R.id.lblComittedDate:
                DialogFragment newFragment = new DatePickerFragment(lblComittedDate);
                newFragment.show(getSupportFragmentManager(), "datePicker");
                break;
            case R.id.lblCallDate:
                DialogFragment newFragment1 = new DatePickerFragment(lblCallDate);
                newFragment1.show(getSupportFragmentManager(), "datePicker");
                break;*/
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

            case R.id.add_id:
                addData();
                clear();
                break;

            case R.id.clear_id:
                clear();
                break;
            case R.id.btnappointment_id:
                update();
                break;
        }

    }

    private void update() {

        if(!Secondvalidate()){
            return;
        }
        else {

            for (int i=0;i<enquiryDataList.getEnquiryList().size();i++){

                if (strEnquirform.equals(enquiryDataList.getEnquiryList().get(i).getCompanyName())){
                    strEnquiryId=enquiryDataList.getEnquiryList().get(i).getEnquiryId().toString();
                }
            }

            ArrayList<String> selectedItems=null;
            try {
                selectedItems = new ArrayList<String>();

                for (int i = 0; i < appointmentDataList.size(); i++) {
                    selectedItems.add(appointmentDataList.get(i).getProduct()+","+appointmentDataList.get(i).getProductId()+","+appointmentDataList.get(i).getDescription()+","+appointmentDataList.get(i).getQuantity());

                }
                selectedItems.size();
            } catch (Exception e) {
                e.printStackTrace();
            }


            if (Helper.isConnected(this)) {

                showLoadingDialog(this);

                API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

                Call<ResponseBody> call = api.getbranchAppointmentUpdate("CreateAppointment",strEnquiryId,customerID,strCommittedDate,strCallDate,selectedItems,id,branchid);
                call.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        hideLoading();

                        if (response.body() != null) {
                            String responseMessage = Helper.fromStream(response.body().byteStream());
                            try {
                                //JSONArray jsonArray = new JSONArray(responseMessage);
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                //JSONObject techObj = jsonArray.getJSONObject(0);
                                if (jsonObject.has("Status")){
                                    String result = jsonObject.getString("Status");
                                    if (result.equals("true")){
                                        Toast.makeText(AppointmentRegisterActivity.this, "Appointment Updated", Toast.LENGTH_LONG).show();
                                        setResult(RESULT_OK);
                                        finish();

                                    }
                                    else{
                                        Toast.makeText(AppointmentRegisterActivity.this, "Please try again", Toast.LENGTH_LONG).show();

                                    }


                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                        } else {
                            Toast.makeText(AppointmentRegisterActivity.this, "Please try again", Toast.LENGTH_LONG).show();
                        }
                        hideLoading();
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        hideLoading();
                        Toast.makeText(AppointmentRegisterActivity.this, "JOB status could not updated", Toast.LENGTH_LONG).show();
                    }
                });


            } else {
                Helper.showAlert(this, "Internet is not connected");


            }







        }
    }

    private void addData() {

        if(!Firstvalidate()){
            return;
        }
        else {

            for (int i=0;i<materialDataList.getMaterialDetails().size();i++){

                if (strProduct.equals(materialDataList.getMaterialDetails().get(i).getDescription())){
                    strProductId=materialDataList.getMaterialDetails().get(i).getMatId().toString();
                }
            }

                AppointmentRegisterData quotationList1 = new AppointmentRegisterData(strProduct,strProductId,strsubdescription,strquantity);
                appointmentDataList.add(quotationList1);
                adapter.notifyDataSetChanged();
                Toast.makeText(getApplicationContext(),"Added",Toast.LENGTH_SHORT).show();


        }
    }

    private void clear() {
        i=0;
        txtQuantity.setText("0");
        txtsubDescription.setText("");

        loadProduct();

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    public boolean Firstvalidate(){

        boolean valid = true;


        strProduct=spinnerProduct.getSelectedItem().toString();
        TextView errorText = (TextView)spinnerProduct.getSelectedView();
        strsubdescription = txtsubDescription.getText().toString();
        strsubdescription=strsubdescription.replace("'"," ");
        strsubdescription=strsubdescription.replace(","," ");
        strquantity = txtQuantity.getText().toString();



        if (strsubdescription.isEmpty() ) {
            txtsubDescription.setError("Enter Description");
            valid = false;
        } else {
            txtsubDescription.setError(null);
        }

        if (Integer.parseInt(strquantity)<=0){
            txtQuantity.setError("Enter Quantity");
            valid = false;
        }
        else {
            txtQuantity.setError(null);
        }

        if (TextUtils.isEmpty(strProduct)) {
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

    public boolean Secondvalidate(){

        boolean valid = true;


        strEnquirform=spinnerEnquiry.getSelectedItem().toString();
        TextView errorText = (TextView)spinnerEnquiry.getSelectedView();

        strCommittedDate = lblComittedDate.getText().toString();
       // strdescription = txtDescription.getText().toString();
        strCallDate = lblCallDate.getText().toString();



        if (strCommittedDate.isEmpty() ) {
            lblComittedDate.setError("Enter Description");
            valid = false;
        } else {
            lblComittedDate.setError(null);
        }
        if (strCallDate.isEmpty() ) {
            lblCallDate.setError("Enter Description");
            valid = false;
        } else {
            lblCallDate.setError(null);
        }
        /*if (strdescription.isEmpty() ) {
            txtDescription.setError("Enter Description");
            valid = false;
        } else {
            txtDescription.setError(null);
        }*/



        if (TextUtils.isEmpty(strEnquirform)) {
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select Value");
            valid = false;
        }
        else {
            errorText.setError(null);

        }

        if(appointmentDataList.size()<=0){
            Toast.makeText(getApplicationContext(),"Add Products",Toast.LENGTH_SHORT).show();
            valid = false;

        }


        return valid;
    }
}
