package com.canonnew.ui.joblist.techsales;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.appcompat.app.AppCompatActivity;

import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.QuotationList;
import com.canonnew.ui.createjob.DatePickerFragment;
import com.canonnew.ui.joblist.FieldServiceReport;
import com.canonnew.ui.joblist.GPSTracker;
import com.canonnew.ui.joblist.adapter.QuotationAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;
import static com.canonnew.ui.joblist.MapsActivity.MY_PERMISSIONS_REQUEST_LOCATION;

public class TechSaleServiceReport extends AppCompatActivity implements View.OnClickListener{

    String cusdetails, desc,appointid="",servicetype="",sSubject="",Etotal="",strDate="",strCusDescription="",servicetypeId="",strTechFeedback="",strCusFeedback="";
    TextView customerdetail, description,Appointmentid,EtText,lblComittedDate,cusDescription,txtTechFeedback,txtCustomerfeedback;
    private RadioGroup StatusTypes;
    private LinearLayout quotationLayout,dateLayout,descriptionLayout;
    public QuotationAdapter quotationAdapter;
    private static List<QuotationList> quotationList = new ArrayList<>();
    private RecyclerView recyclerView;
    private Button updateBtn;
    GPSTracker gps;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tech_sale_service_report);

        cusdetails = getIntent().getExtras().getString("cusDetails");
        desc = getIntent().getExtras().getString("description");
        appointid = getIntent().getExtras().getString("appointmentid");
        gps = new GPSTracker(TechSaleServiceReport.this);
        init();

    }

    private void init() {

        customerdetail = (TextView) findViewById(R.id.cdetails);
        description = (TextView) findViewById(R.id.des);
        Appointmentid = (TextView) findViewById(R.id.appoid);
        EtText = findViewById(R.id.eamount);

        txtTechFeedback = (TextView) findViewById(R.id.tech_feed);
        txtCustomerfeedback = (TextView) findViewById(R.id.cus_feed);



        updateBtn=findViewById(R.id.id_update);
        updateBtn.setOnClickListener(this);

        quotationLayout=findViewById(R.id.linearf6);
        dateLayout=findViewById(R.id.date_box);
        descriptionLayout=findViewById(R.id.description_box);

        lblComittedDate = findViewById(R.id.lblComittedDate);
        lblComittedDate.setOnClickListener(this);
        cusDescription = findViewById(R.id.cus_description);
        recyclerView=(RecyclerView)findViewById(R.id.Recyler_View1);

        quotationLayout.setVisibility(View.GONE);
        dateLayout.setVisibility(View.GONE);
        descriptionLayout.setVisibility(View.GONE);



        customerdetail.setText(cusdetails);
        description.setText(desc);
        Appointmentid.setText(appointid);
        StatusTypes=(RadioGroup)findViewById(R.id.status_types);

        StatusTypes.setOnCheckedChangeListener((group, checkedId) -> {
            switch (checkedId) {
                case R.id.radioQuotation:
                    // do operations specific to this selection
                    servicetype = "Quotation";
                    txtCustomerfeedback.setError(null);
                   // Toast.makeText(getApplicationContext(), ""+servicetype, Toast.LENGTH_LONG).show();
                    dateLayout.setVisibility(View.GONE);
                    descriptionLayout.setVisibility(View.GONE);
                    Intent intent=new Intent(getApplicationContext(),EstimationSalesActivity.class);
                    startActivityForResult(intent, 3);
                    break;
                case R.id.radioCalllater:
                    // do operations specific to this selection
                    servicetype = "Call Later";
                    txtCustomerfeedback.setError(null);
                   // Toast.makeText(getApplicationContext(), ""+servicetype, Toast.LENGTH_LONG).show();
                    quotationLayout.setVisibility(View.GONE);
                    dateLayout.setVisibility(View.VISIBLE);
                    descriptionLayout.setVisibility(View.GONE);
                    break;
                case R.id.radioNotinterested:
                    // do operations specific to this selection
                    servicetype = "Not Interested";
                    txtCustomerfeedback.setError(null);
                   // Toast.makeText(getApplicationContext(), ""+servicetype, Toast.LENGTH_LONG).show();
                    quotationLayout.setVisibility(View.GONE);
                    dateLayout.setVisibility(View.GONE);
                    descriptionLayout.setVisibility(View.GONE);
                    break;
                case R.id.radioCompleted:
                    // do operations specific to this selection
                    servicetype = "Completed";
                    txtCustomerfeedback.setError(null);
                    // Toast.makeText(getApplicationContext(), ""+servicetype, Toast.LENGTH_LONG).show();
                    quotationLayout.setVisibility(View.GONE);
                    dateLayout.setVisibility(View.GONE);
                    descriptionLayout.setVisibility(View.GONE);
                    break;


            }
        });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {


        if (requestCode == 3) {
            // selectedItems=null;

            try {
                if (resultCode == Activity.RESULT_OK){
                    quotationLayout.setVisibility(View.VISIBLE);
                    quotationList = data.getParcelableArrayListExtra("mylist2");
                    Etotal = (String) data.getSerializableExtra("totAmount");

                    sSubject = (String) data.getSerializableExtra("sSubject");


                    EtText.setText("Total:  "+String.valueOf(Etotal));
                    quotationAdapter = new QuotationAdapter(null,null,quotationList,2);
                    final LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
                    layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
                    recyclerView.setLayoutManager(layoutManager);
                    recyclerView.setAdapter(quotationAdapter);
                    quotationAdapter.notifyDataSetChanged();
                    //Toast.makeText(FieldSerciceReport.this, "Size :"+ newDataListList.get(0).getTitle(), Toast.LENGTH_LONG).show();

                }
                if (resultCode == Activity.RESULT_CANCELED) {
                    Toast.makeText(TechSaleServiceReport.this, "cancelled", Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.lblComittedDate:
                DialogFragment newFragment = new DatePickerFragment(lblComittedDate);
                newFragment.show(getSupportFragmentManager(), "datePicker");
                break;

            case R.id.id_update:


                gps = new GPSTracker(TechSaleServiceReport.this);
                if(checkLocationPermission())  {
                    if (gps.canGetLocation()) {
                        update();
                    } else {
                        gps.showSettingsAlert();
                    }
                }


               
                break;
                
        }

    }
    @Override
    protected void onResume() {

        gps = new GPSTracker(this);
        super.onResume();

    }
    public boolean checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this,
                ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                    ACCESS_FINE_LOCATION)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.
                new AlertDialog.Builder(this)
                        .setTitle(R.string.title_location_permission)
                        .setMessage(R.string.text_location_permission)
                        .setPositiveButton("ok", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                //Prompt the user once explanation has been shown
                                ActivityCompat.requestPermissions(TechSaleServiceReport.this,
                                        new String[]{ACCESS_FINE_LOCATION},
                                        MY_PERMISSIONS_REQUEST_LOCATION);
                            }
                        })
                        .create()
                        .show();
            } else {
                // No explanation needed, we can request the permission.
                ActivityCompat.requestPermissions(this,
                        new String[]{ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);
            }
            return false;
        } else {
            return true;
        }
    }
    private void update() {

        if (servicetype.equals("")){
            Toast.makeText(getApplicationContext(), "Choose Status", Toast.LENGTH_LONG).show();
            return;
        }


        if (servicetype.equals("Quotation")){
            servicetypeId="10";

        }
        else if (servicetype.equals("Call Later")){
            servicetypeId="6";

        }
        else if (servicetype.equals("Not Interested")){
            servicetypeId="7";

        }
        else if (servicetype.equals("Completed")){
            servicetypeId="4";

        }

        ArrayList<String> selectedItems=new ArrayList<String>();

        selectedItems.clear();

        if (quotationList.isEmpty()){
            selectedItems.add("");

        }
        else {
            for (int i = 0; i < quotationList.size(); i++) {
                selectedItems.add(quotationList.get(i).getmodel()+","+quotationList.get(i).gethsn()+","+quotationList.get(i).getprice()+","+quotationList.get(i).getquantity()+","+quotationList.get(i).getgst()+","+quotationList.get(i).gettotalBasic()+","+quotationList.get(i).gettaxAmount()+","+quotationList.get(i).gettotalAmount());

            }
        }



            selectedItems.size();


        strDate=lblComittedDate.getText().toString();
        strCusDescription=cusDescription.getText().toString();
        strCusDescription=strCusDescription.replace("'"," ");
        strCusDescription=strCusDescription.replace("-"," ");
        strTechFeedback="";

        strTechFeedback=txtTechFeedback.getText().toString();
        strTechFeedback=strTechFeedback.replace("'"," ");
        strTechFeedback=strTechFeedback.replace("-"," ");
        strCusFeedback=txtCustomerfeedback.getText().toString();
        strCusFeedback=strCusFeedback.replace("'"," ");
        strCusFeedback=strCusFeedback.replace("-"," ");

        if (TextUtils.isEmpty(strCusFeedback)) {
            txtCustomerfeedback.setError("Please enter feedback ");
            return;
        }
        if (Helper.isConnected(TechSaleServiceReport.this)) {
            showLoadingDialog(this);
            API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<ResponseBody> register = api.updateAppointment("UpdateAppointment",appointid,servicetypeId,
                    selectedItems,Etotal,sSubject,strDate,strTechFeedback,strCusFeedback,id);
            register.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    if (response != null && response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        try {
                            //JSONArray jsonArray = new JSONArray(responseMessage);
                            JSONObject jsonObject = new JSONObject(responseMessage);
                            //JSONObject techObj = jsonArray.getJSONObject(0);
                            if (jsonObject.has("Status")) {
                                String result = jsonObject.getString("Status");
                                if (result.equals("true")) {
                                    hideLoading();
                                    Toast.makeText(TechSaleServiceReport.this, "Updated ", Toast.LENGTH_LONG).show();
                                    setResult(RESULT_OK);
                                     finish();
                                } else {
                                    hideLoading();
                                    Toast.makeText(TechSaleServiceReport.this, "Please Try again", Toast.LENGTH_LONG).show();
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
                    Helper.showAlert(TechSaleServiceReport.this, "Could not able to fetch Machine details");

                }
            });


        } else {
            Helper.showAlert(TechSaleServiceReport.this, "Internet is not connected");
        }
    }

}
