package com.canonnew.ui.admin;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;

import android.text.Html;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.Map.AdminbranchActivity;
import com.canonnew.Map.Api;
import com.canonnew.Map.Client;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.BranchModel;
import com.canonnew.model.JobData;
import com.canonnew.model.MachineList;
import com.canonnew.ui.BaseAppcompatActivty;
import com.canonnew.ui.createjob.DatePickerFragment;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class AdminCreateJobActivity extends BaseAppcompatActivty implements
        AdapterView.OnItemSelectedListener, View.OnClickListener {
    private Spinner spinMachineList;
    private Spinner spinJobType;
    private Spinner spinMainComplaint,spinbranch;
    private Spinner spinPartComplaint;
    private Spinner spinPriority;
    private Spinner spinReceivedBy;
    private Spinner spinManager;
    private Spinner spinTechnician;
    private TextView lblComittedDate;
    private EditText txtComment;
    Retrofit mclient;
    Api mAPIInterface;
    private ArrayList<MachineList.MachineInfo> machineInfos;
    private String customerID;
    private String machineID;
    BranchModel jobbranch;
    String branchid="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_job);
         branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

        // getSupportActionBar().setTitle("CityPowerPoint-ADMIN");
        init();
    }

    private void init() {
       //spinMachineList =  findViewById(R.id.spinMachineList);
       // spinJobType = findViewById(R.id.spinJobType);
        spinMainComplaint =  findViewById(R.id.spinMainComplaint);
        spinMainComplaint.setOnItemSelectedListener(this);
        spinbranch =  findViewById(R.id.spinbranch);
        spinbranch.setOnItemSelectedListener(this);
      //  spinPartComplaint.setOnItemSelectedListener(this);
      //  spinPriority.setOnItemSelectedListener(this);
      //  spinReceivedBy.setOnItemSelectedListener(this);
      //  spinManager.setOnItemSelectedListener(this);
       // spinTechnician.setOnItemSelectedListener(this);
        lblComittedDate = findViewById(R.id.lblComittedDate);
        findViewById(R.id.lnrComittedDate).setOnClickListener(this);
        txtComment = findViewById(R.id.txtDescription);
        findViewById(R.id.btnCreateJob).setOnClickListener(this);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            machineInfos = bundle.getParcelableArrayList("machines");
            customerID = bundle.getString("customerID");
            machineID = bundle.getString("MachineID");
            String[] machineList = new String[machineInfos.size()];
            for (int i=0; i<machineInfos.size(); i++){
                machineList[i] = machineInfos.get(i).MachineInfo;
            }

            generateSpinner(machineList, spinMachineList);
        }

        getJobData();
        getbranch();
    }

    private void getbranch() {
        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);

        mAPIInterface.getbranch("GetBranches").enqueue(new Callback<BranchModel>() {
            @Override
            public void onResponse(Call<BranchModel> call, Response<BranchModel> response) {
                // Toast.makeText(getContext(),response.body().getDrivers().get(0).getUsername().toString(),Toast.LENGTH_SHORT).show();
                hideLoading();
                try {
                    if (response.body() != null) {
                         jobbranch = response.body();
                        loadJobbranch(jobbranch);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }

            @Override
            public void onFailure(Call<BranchModel> call, Throwable t) {
                hideLoading();
                Toast.makeText(getApplicationContext(), Html.fromHtml("<font color='#e3f2fd' ><b>" + "Could Not Able To Login. Try Again! " + "</b></font>"), Toast.LENGTH_LONG).show();

            }
        });
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        }

    private void getJobData(){
        try {
            showLoadingDialog(this);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<JobData> call = api.getbranchJobData(id,branchid);
            call.enqueue(new Callback<JobData>() {
                @Override
                public void onResponse(Call<JobData> call, Response<JobData> response) {
                    try {
                        if (response != null) {
                            JobData jobData = response.body();
                            loadJobDatas(jobData);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    hideLoading();
                }

                @Override
                public void onFailure(Call<JobData> call, Throwable t) {
                    hideLoading();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadJobDatas(JobData jobData){
        try {
            if (jobData != null) {
                if (jobData.getParts() != null) {
                    String[] items = new String[jobData.getParts().size()];
                    for (int i=0; i<jobData.getParts().size(); i++){
                        items[i] = jobData.getParts().get(i).getDescription();
                    }
                    generateSpinner(items, spinMainComplaint);
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadJobbranch(BranchModel jobData){
        try {
            if (jobData != null) {
                if (jobData.getBranches() != null) {
                    String[] items = new String[jobData.getBranches().size()];
                    for (int i=0; i<jobData.getBranches().size(); i++){
                        items[i] = jobData.getBranches().get(i).getName();
                    }
                    generateSpinner(items, spinbranch);
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void generateSpinner(String[] items, Spinner spinner){
        ArrayAdapter aa = new ArrayAdapter(this, android.R.layout.simple_spinner_item, items);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        try {
            spinner.setAdapter(aa);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.lnrComittedDate:
                DialogFragment newFragment = new DatePickerFragment(lblComittedDate);
                newFragment.show(getSupportFragmentManager(), "datePicker");
                break;
            case R.id.btnCreateJob:

                String branchname =  spinbranch.getSelectedItem().toString();
                String jobbranchid="";

                for(int i=0;i<jobbranch.getBranches().size();i++){

                    if(branchname.equalsIgnoreCase(jobbranch.getBranches().get(i).getName())){
                        jobbranchid=jobbranch.getBranches().get(i).getId();
                    }

                }
               // Toast.makeText(getApplicationContext(),jobbranchid,Toast.LENGTH_SHORT).show();
                //String machineId = machineInfos.get(spinMachineList.getSelectedItemPosition()).MachineId;
                String mainComplaint = spinMainComplaint.getSelectedItem().toString();
                String selectedDate = lblComittedDate.getText().toString();
                String details = txtComment.getText().toString();
                API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                Calendar c = Calendar.getInstance();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
                String strCurrentdate = simpleDateFormat.format(c.getTime());
                showLoadingDialog(this);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
                String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

                Call<ResponseBody> createJob = api.createbranchJob("InsertJobCustomer",
                        customerID, machineID, mainComplaint, details, "None", strCurrentdate,selectedDate,id,jobbranchid,branchid);
                createJob.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        hideLoading();
                        try {
                            if (response.body() != null){
                                Toast.makeText(AdminCreateJobActivity.this, "Job Created", Toast.LENGTH_LONG).show();
                                setResult(Activity.RESULT_OK);
                                finish();
                            }else{
                                Toast.makeText(AdminCreateJobActivity.this, "Could not create the job, Something went wrong. Please try after some time.", Toast.LENGTH_LONG).show();

                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
//                        dialog.cancel();
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        hideLoading();
                        Toast.makeText(AdminCreateJobActivity.this, "Something went wrong. Please try after some time.", Toast.LENGTH_LONG).show();
//                        dialog.cancel();
                    }
                });

                break;
                default:break;
        }
    }
}
