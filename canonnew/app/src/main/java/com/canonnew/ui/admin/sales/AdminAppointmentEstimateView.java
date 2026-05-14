package com.canonnew.ui.admin.sales;

import android.app.Activity;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.QuotationDetails;
import com.canonnew.model.SalesEmployeList;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class AdminAppointmentEstimateView extends AppCompatActivity implements View.OnClickListener {

    private TextView txtCustomerDetails,txtCommitedOn,txtAllocatedTo,txtAllocatedToHeading;
    private LinearLayout linearAllocate;
    private RecyclerView recyclerView;
    private Button button;
    AppointmentEstimateViewAdapter adapter;
    String[] technianName;
    String[] technicianId;
    String techId,strappointmentId,strCustomerDetails,strCommitedOn,strAllocatedTo;

    private QuotationDetails quotationDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_appointment_estimate_view);

        strappointmentId= getIntent().getStringExtra("jobid");
        strCustomerDetails= getIntent().getStringExtra("customerInfo");
        strCommitedOn= getIntent().getStringExtra("committedon");
        strAllocatedTo= getIntent().getStringExtra("attendedby");
        init();
        getDetails();
    }

    private void init() {
        txtCustomerDetails=findViewById(R.id.customer_info);
        txtCommitedOn=findViewById(R.id.committed_on);
        txtAllocatedTo=findViewById(R.id.Allocate_to);
        txtAllocatedToHeading=findViewById(R.id.Allocate_toHeading);

        linearAllocate=findViewById(R.id.allocate_layout);

        recyclerView=findViewById(R.id.recycler_view);

        button=findViewById(R.id.id_Update);
        button.setOnClickListener(this);

        txtCustomerDetails.setText(""+strCustomerDetails);
        txtCommitedOn.setText(""+strCommitedOn);
        //txtAllocatedTo.setText(""+strAllocatedTo);

        if (strAllocatedTo !=null && !strAllocatedTo.equals("")){
            txtAllocatedToHeading.setText("Attended By");
            txtAllocatedTo.setText(""+strAllocatedTo);

        }
        else {
            txtAllocatedToHeading.setVisibility(View.GONE);
            txtAllocatedTo.setVisibility(View.GONE);
        }

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.id_Update:
                update();
                break;
        }

    }

    private void update() {

        if (Helper.isConnected(this)) {

            showLoadingDialog(AdminAppointmentEstimateView.this);
            API  api = RestAdapter.getInstance().getRetrofit1().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchidid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            Call<SalesEmployeList> call = api.getSalesbranchEmployees("GetSalesEmployees",id,branchidid);
            call.enqueue(new Callback<SalesEmployeList>() {
                @Override
                public void onResponse(Call<SalesEmployeList> call, Response<SalesEmployeList> response) {
                    if (response.body() != null) {
                        SalesEmployeList salesEmployeList = response.body();
                        if (salesEmployeList.salesEmployees != null) {
                            technianName = new String[salesEmployeList.salesEmployees.size()];
                            technicianId = new String[salesEmployeList.salesEmployees.size()];

                            for (int i=0; i<salesEmployeList.getSalesEmployees().size(); i++){
                                technicianId[i] =salesEmployeList.salesEmployees.get(i).empId;
                                technianName[i] =salesEmployeList.salesEmployees.get(i).empName;
                            }

                            AlertDialog.Builder builder = new AlertDialog.Builder(AdminAppointmentEstimateView.this,  R.style.AppTheme_Dialog_Dark);
                            builder.setTitle("Allocate To");



                            builder.setSingleChoiceItems(technianName, -1, (dialogInterface, i) -> techId = technicianId[i]);
                            builder.setPositiveButton("Allocate", (dialogInterface, i) -> {
                                API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
                                showLoadingDialog(AdminAppointmentEstimateView.this);
                                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

                                Call<ResponseBody> callAssign = api.ReallocateJobTobranchTechnician("ReAllocateAppoinment",techId, strappointmentId,id,branchidid);
                                callAssign.enqueue(new Callback<ResponseBody>() {
                                    @Override
                                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                        hideLoading();

                                        if (response.body()!=null){
                                            setResult(Activity.RESULT_OK);
                                            finish();
                                        }
                                    }

                                    @Override
                                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                                        hideLoading();
                                        Toast.makeText(AdminAppointmentEstimateView.this, "Could not allocate the job now, kindly try after some time.", Toast.LENGTH_LONG).show();
                                    }
                                });
                            });
                            builder.create().show();

                        }
                    }
                    hideLoading();
                }

                @Override
                public void onFailure(Call<SalesEmployeList> call, Throwable t) {
                    hideLoading();
                    Toast.makeText(AdminAppointmentEstimateView.this, "Could not able to fetch technician list, please try after some time.", Toast.LENGTH_LONG).show();
                }
            });
        }
        else {
            Helper.showAlert(this, "Internet is not connected");
        }



    }

    private void getDetails() {
        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchidid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            Call<QuotationDetails> call = api.getSalesbranchQuotationDetails("GetAppoinmentQuoteDetails",strappointmentId,id,branchidid);
            call.enqueue(new Callback<QuotationDetails>() {
                @Override
                public void onResponse(Call<QuotationDetails> call, Response<QuotationDetails> response) {


                    try {
                        if (response.body() != null) {
                            quotationDetails=response.body();
                            adapter = new AppointmentEstimateViewAdapter(quotationDetails);
                            RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(getApplicationContext());
                            recyclerView.setLayoutManager(mLayoutManager);
                            recyclerView.setItemAnimator(new DefaultItemAnimator());
                            recyclerView.setAdapter(adapter);
                            adapter.notifyDataSetChanged();
                            //  txtQuotationDate.setText(estimationList.getQuotationDetails().get(0).getQuotationdate());
                            // txtNetAmount.setText(estimationList.getQuotationDetails().get(0).getNetAmount());
                            hideLoading();

                        }
                        hideLoading();
                    } catch (Exception e) {
                        hideLoading();
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(Call<QuotationDetails> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(AdminAppointmentEstimateView.this, "There Is No Data");
                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }


}
