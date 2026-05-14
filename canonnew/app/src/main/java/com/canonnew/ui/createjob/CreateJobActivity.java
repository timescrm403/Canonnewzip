package com.canonnew.ui.createjob;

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

import com.canonnew.Map.Api;
import com.canonnew.Map.Client;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.BranchModel;
import com.canonnew.model.JobData;
import com.canonnew.model.MachineList;
import com.canonnew.ui.BaseAppcompatActivty;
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

public  class CreateJobActivity extends BaseAppcompatActivty implements AdapterView.OnItemSelectedListener, View.OnClickListener {

    private Spinner spinMainComplaint,spinbranch;
    private TextView lblComittedDate;
    private EditText txtComment;
    private String strMachineId;
    private String CustomerID;

    private ArrayList<MachineList.MachineInfo> machineInfos;
    BranchModel jobbranch;
    String branchid="";
    Retrofit mclient;
    Api mAPIInterface;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_job);
        //  getSupportActionBar().setTitle("TimesPartnerServices-CLIENT");
      //  getSupportActionBar().setSubtitle(AppPreferences.getStringValue(this, PreferenceKeys.keyIsClientName));
        init();
    }

    private void init() {

        spinMainComplaint =  findViewById(R.id.spinMainComplaint);
        spinMainComplaint.setOnItemSelectedListener(this);
        spinbranch =  findViewById(R.id.spinbranch);
        spinbranch.setOnItemSelectedListener(this);
        lblComittedDate = findViewById(R.id.lblComittedDate);
        findViewById(R.id.lnrComittedDate).setOnClickListener(this);
        txtComment = findViewById(R.id.txtDescription);
        findViewById(R.id.btnCreateJob).setOnClickListener(this);
        CustomerID=AppPreferences.getStringValue(this, PreferenceKeys.keyCustomerId);
        Bundle bundle = getIntent().getExtras();
        /*if (bundle != null) {
            machineInfos = bundle.getParcelableArrayList("machines");
            strMachineId = bundle.getString("machine_id");
            String[] machineList = new String[machineInfos.size()];
            for (int i=0; i<machineInfos.size(); i++){
                machineList[i] = machineInfos.get(i).MachineInfo;
            }

        }*/

        if (bundle != null) {
            strMachineId = bundle.getString("machine_id");

        }
        getbranch();
        getJobData();
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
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
    private void getJobData(){
        showLoadingDialog(this);
        API api = RestAdapter.getInstance().getRetrofit().create(API.class);
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        Call<JobData> call = api.getJobData(id);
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
    }

    private void loadJobDatas(JobData jobData){
        if (jobData != null) {
            if (jobData.getParts() != null) {
                String[] items = new String[jobData.getParts().size()];
                for (int i=0; i<jobData.getParts().size(); i++){
                    items[i] = jobData.getParts().get(i).getDescription();
                }
                generateSpinner(items, spinMainComplaint);
            }
        }
    }
    private void loadJobbranch(BranchModel jobData){
        if (jobData != null) {
            if (jobData.getBranches() != null) {
                String[] items = new String[jobData.getBranches().size()];
                for (int i=0; i<jobData.getBranches().size(); i++){
                    items[i] = jobData.getBranches().get(i).getName();
                }
                generateSpinner(items, spinbranch);
            }
        }
    }
    private void generateSpinner(String[] items, Spinner spinner){
        ArrayAdapter aa = new ArrayAdapter(this, android.R.layout.simple_spinner_item, items);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(aa);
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
                String machineId = strMachineId;
                String mainComplaint = spinMainComplaint.getSelectedItem().toString();
                String selectedDate = lblComittedDate.getText().toString();
                String details = txtComment.getText().toString();
                API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                Calendar c = Calendar.getInstance();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
                String strCurrentdate = simpleDateFormat.format(c.getTime());

                if (selectedDate.isEmpty()) {
                    lblComittedDate.setError("Please choose Visting date");
                    return;
                }
                else {
                    lblComittedDate.setError(null);
                }

                if (details.isEmpty() || details.length() < 10) {
                    txtComment.setError("atleast 10 characters");
                    return;
                }
                else {
                    txtComment.setError(null);
                }


                showLoadingDialog(this);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
                branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

                Call<ResponseBody> createJob = api.createclientbranchJob("InsertJobCustomer",
                        CustomerID, machineId, mainComplaint, details, "None", strCurrentdate,selectedDate,id,branchid,jobbranchid);
                createJob.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        hideLoading();
                        try {
                            if (response.body() != null){
                                Toast.makeText(CreateJobActivity.this, "Job Created", Toast.LENGTH_LONG).show();
                                setResult(RESULT_OK);
                                finish();
                            }else{
                                Toast.makeText(CreateJobActivity.this, "Could not create the job, Something went wrong. Please try after some time.", Toast.LENGTH_LONG).show();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
//                        dialog.cancel();
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        hideLoading();
                        Toast.makeText(CreateJobActivity.this, "Something went wrong. Please try after some time.", Toast.LENGTH_LONG).show();
//                        dialog.cancel();
                    }
                });
                break;
            default:break;
        }
    }


}