package com.canonnew.ui.joblist;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.JobList;
import com.canonnew.ui.BaseAppcompatActivty;
import com.canonnew.ui.RegistrationActivity;
import com.canonnew.ui.createjob.CreateJobActivity;
import com.canonnew.ui.jobdetails.JobDetailsActivity;
import com.canonnew.ui.joblist.adapter.JobListAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;



public class JoblistActivity extends BaseAppcompatActivty implements View.OnClickListener{

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines;
    private FloatingActionButton btnAddJob;
    private JobListAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_machine_list);
      //  getSupportActionBar().setTitle("TimesPartnerServices-CLIENT");
        getSupportActionBar().setSubtitle(AppPreferences.getStringValue(this, PreferenceKeys.keyIsClientName));
        init();
    }

    private void init() {
        btnAddJob = findViewById(R.id.btnAddJob);
        btnAddJob.setOnClickListener(this);
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progress);
        lblNoMachines = findViewById(R.id.lblNoMachines);

        LinearLayoutManager manager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new JobListAdapter(this, null,this);
        recyclerView.setAdapter(adapter);


        fetchJobs();

    }

    String machineId;

    private void fetchJobs(){
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            if (extras.containsKey("machine_id")){
                machineId = extras.getString("machine_id");
                getJobs(extras.getString("machine_id"));
            }
        }
    }

    private void getJobs(String machineId) {
        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<JobList> call = api.getJobs("GetJobs", machineId,id);
            call.enqueue(new Callback<JobList>() {
                @Override
                public void onResponse(Call<JobList> call, Response<JobList> response) {
                    try {
                        if (response != null) {
                            JobList jobList = response.body();
                            adapter.refreshItem(jobList.JobInfo);
                        }
                        hideLoading();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(Call<JobList> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(JoblistActivity.this, "There are No Jobs Listed for this machine");
                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.btnAddJob:
                Intent intent = new Intent(this, CreateJobActivity.class);
                intent.putParcelableArrayListExtra("machines", getIntent().getParcelableArrayListExtra("machines"));
                intent.putExtra("machine_id", machineId);
                startActivityForResult(intent, 123);
                overridePendingTransition(R.anim.goup,R.anim.godown);
                break;

            case R.id.btnViewDetails:
               // JobListTech.Jobs jobs1 = (JobListTech.Jobs) view.getTag();

                JobList.JobInfo jobs = (JobList.JobInfo) view.getTag();

                Intent intent2 = new Intent(getApplicationContext(), JobDetailsActivity.class);
                intent2.putExtra("jobid", jobs.JobId);
                startActivity(intent2);
                overridePendingTransition(R.anim.goup,R.anim.godown);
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
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.logout_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()){
            case R.id.menuLogout:
                Intent intent = new Intent(this, RegistrationActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                AppPreferences.clearPreferences(this);
                startActivity(intent);
                break;
            case R.id.menuRefresh:
                fetchJobs();
                break;
            default:
                break;
        }
        return super.onOptionsItemSelected(item);
    }
}
