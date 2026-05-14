package com.canonnew.ui.joblist;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.JobListTech;
import com.canonnew.ui.createjob.CreateJobActivity;
import com.canonnew.ui.jobdetails.JobDetailsActivity;
import com.canonnew.ui.joblist.adapter.JobTechListAdapter;
import com.canonnew.ui.joblist.updatejob.UpdateJobActivity;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;



public class TechnicianJobListActivity extends AppCompatActivity implements  View.OnClickListener, JobTechListAdapter.StatusChangeListner{

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines;
    private JobTechListAdapter adapter;
    private int[] status;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_technician_job_list);
        //getSupportActionBar().setTitle("AMRUTA-TECHNICIAN");
        init();
    }

    private void init() {
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progress);
        lblNoMachines = findViewById(R.id.lblNoJobs);

        status = getResources().getIntArray(R.array.status);

        LinearLayoutManager manager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new JobTechListAdapter(this, null, this);
        adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);

        getJobs(AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId));
    }

    private void getJobs(String machineId) {
        if (Helper.isConnected(this)) {
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<JobListTech> call = api.getTechnicianJobs("GetTechnicianJobInfo", machineId,id);
            call.enqueue(new Callback<JobListTech>() {
                @Override
                public void onResponse(Call<JobListTech> call, Response<JobListTech> response) {
                    if (response != null) {
                        JobListTech jobList = response.body();
                        ArrayList<JobListTech.Jobs> jobs = new ArrayList<>();
                        try {
                            if (jobList.OpenJobs != null){
                                JobListTech.Jobs openJobs = new JobListTech.Jobs();
                                openJobs.header = "Open Jobs";
                                jobs.add(openJobs);
                                jobs.addAll(jobList.OpenJobs);
                            }
                            if (jobList.AllocatedJobs != null){
                                JobListTech.Jobs job = new JobListTech.Jobs();
                                job.header = "Allocated Jobs";
                                jobs.add(job);
                                jobs.addAll(jobList.AllocatedJobs);
                            }
                            if (jobList.InProgressJobs != null){
                                JobListTech.Jobs job = new JobListTech.Jobs();
                                job.header = "In-Progress Jobs";
                                jobs.add(job);
                                jobs.addAll(jobList.InProgressJobs);
                            }
                            if (jobList.CompletedJobs != null){
                                JobListTech.Jobs job = new JobListTech.Jobs();
                                job.header = "Completed Jobs";
                                jobs.add(job);
                                jobs.addAll(jobList.CompletedJobs);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        adapter.refreshItem(jobs);
                    }
                }

                @Override
                public void onFailure(Call<JobListTech> call, Throwable t) {
                    Helper.showAlert(TechnicianJobListActivity.this, "Could not able to fetch job list");
                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }
    private  AlertDialog dialog;
    int changestatus = 0;
    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.btnAddJob:
                Intent intent = new Intent(this, CreateJobActivity.class);
                intent.putParcelableArrayListExtra("machines", getIntent().getParcelableArrayListExtra("machines"));
                startActivityForResult(intent, 123);
                break;
            case R.id.btnViewDetails:
                JobListTech.Jobs jobs1 = (JobListTech.Jobs) view.getTag();

                Intent intent2 = new Intent(this, JobDetailsActivity.class);
                intent2.putExtra("jobid", jobs1.JobId);
                startActivity(intent2);
                break;
            case R.id.btnChangeStatus:
                JobListTech.Jobs jobs = (JobListTech.Jobs) view.getTag();

                Intent intent1 = new Intent(this, UpdateJobActivity.class);
                intent1.putExtra("jobid", jobs.JobId);
                startActivity(intent1);

//                AlertDialog.Builder builder = new AlertDialog.Builder(this);
//                builder.setTitle("Choose Status");
//
//                builder.setSingleChoiceItems(getResources().getStringArray(R.array.job_status), 0, new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialogInterface, int i) {
//                        changestatus = status[i];
//                    }
//                });
//                builder.setPositiveButton("Change", (dialogInterface, i) -> {
//                    API api = RestAdapter.getInstance().getRetrofit().create(API.class);
//                    Call<ResponseBody> call = api.updateJosInfo("UpdateJobStatus", jobs.JobId, changestatus);
//                    call.enqueue(new Callback<ResponseBody>() {
//                        @Override
//                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
//                            getJobs(AppPreferences.getStringValue(AdminJobActivity.this, PreferenceKeys.keyEmpId));
//                        }
//
//                        @Override
//                        public void onFailure(Call<ResponseBody> call, Throwable t) {
//
//                        }
//                    });
//                });
//                builder.create().show();


                break;
            default:
                break;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK){
            if (requestCode == 123){
                Bundle extras = getIntent().getExtras();
                if (extras != null) {
                    if (extras.containsKey("machine_id")){
                        getJobs(extras.getString("machine_id"));
                    }
                }
            }
        }
    }


    @Override
    public void statusChanged() {
        getJobs(AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId));
    }
}
