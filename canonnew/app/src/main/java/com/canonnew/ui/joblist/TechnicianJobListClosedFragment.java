package com.canonnew.ui.joblist;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.SearchView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Filter;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.JobListTech;
import com.canonnew.ui.jobdetails.JobDetailsActivity;
import com.canonnew.ui.joblist.adapter.JoblistCompltedadapter;
import com.canonnew.ui.joblist.updatejob.UpdateJobActivity;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;



/*public class TechnicianJobListClosedFragment extends Fragment implements View.OnClickListener,
        JoblistCompltedadapter.StatusChangeListner, TechnicianJobHomeActivity.RefreshClickListener {*/
public class TechnicianJobListClosedFragment extends Fragment implements View.OnClickListener,
        JoblistCompltedadapter.StatusChangeListner,SwipeRefreshLayout.OnRefreshListener{
    SwipeRefreshLayout mSwipeRefreshLayout;
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines,totaljob;
    private JoblistCompltedadapter adapter;
    private int[] status;
    SearchView Csv;
    int i;
    ArrayList<JobListTech.Jobs> jobs;
    OnImageClickListener onImageClickListener1;
 //   boolean isRefresh = false;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
        View rootView =  inflater.inflate(R.layout.fragment_technician_job, container, false);

        mSwipeRefreshLayout = (SwipeRefreshLayout) rootView.findViewById(R.id.swipe_container);
        mSwipeRefreshLayout.setOnRefreshListener(this);
        mSwipeRefreshLayout.setColorSchemeResources(R.color.colorPrimaryDark,
                android.R.color.holo_green_dark,
                android.R.color.holo_orange_dark,
                android.R.color.holo_blue_dark);

       /* mSwipeRefreshLayout.post(new Runnable() {

            @Override
            public void run() {

                mSwipeRefreshLayout.setRefreshing(true);

                // Fetching data from server
                getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
            }
        });*/

        return rootView;
    }
   /* @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            // Refresh your fragment here
            getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
        }
    }*/

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        init(view);
        AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId);
      //  ((TechnicianJobHomeActivity)getActivity()).setOnRefreshlClickListener(this);
    }




    private void init(View view) {
        Csv = (SearchView) view.findViewById(R.id.tcSearch);
        totaljob = view.findViewById(R.id.totaljob);
        recyclerView = view.findViewById(R.id.recyclerView);
        progressBar = view.findViewById(R.id.progress);
        lblNoMachines = view.findViewById(R.id.lblNoJobs);

        status = getResources().getIntArray(R.array.status);

        /*LinearLayoutManager manager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new JoblistCompltedadapter(getActivity(), null, this);
        adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);*/

        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
        Csv.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String query) {
                //FILTER AS YOU TYPE
                try {
                    adapter.getFilter().filter(query);
                    adapter.getFilter().filter(query, new Filter.FilterListener() {
                        public void onFilterComplete(int count) {
                            totaljob.setText(String.valueOf(count));
                            //Toast.makeText(getContext(), String.valueOf(count), Toast.LENGTH_SHORT).show();
                        }
                    });

                } catch (Exception e) {
                    e.printStackTrace();
                }
                return false;
            }
        });
    }


    private void getJobs(String machineId) {

        if (Helper.isConnected(getActivity())) {
            showLoadingDialog(getActivity());
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyEmpId);

            Call<JobListTech> call = api.getTechnicianJobs("GetTechnicianJobInfo", machineId,id);
            call.enqueue(new Callback<JobListTech>() {
                @Override
                public void onResponse(Call<JobListTech> call, Response<JobListTech> response) {
                    if (response != null) {
                        JobListTech jobList = response.body();
                        i=jobList.CompletedJobs.size();
                        totaljob.setText(String.valueOf(i));
                        jobs = new ArrayList<>();
//                        if (jobList.OpenJobs != null){
//                            JobListTech.Jobs openJobs = new JobListTech.Jobs();
//                            openJobs.header = "Open Jobs";
//                            jobs.add(openJobs);
//                            jobs.addAll(jobList.OpenJobs);
//                        }
//                        if (jobList.AllocatedJobs != null){
//                            JobListTech.Jobs job = new JobListTech.Jobs();
//                            job.header = "Allocated Jobs";
//                            jobs.add(job);
//                            jobs.addAll(jobList.AllocatedJobs);
//                        }
//                        if (jobList.InProgressJobs != null){
//                            JobListTech.Jobs job = new JobListTech.Jobs();
//                            job.header = "In-Progress Jobs";
//                            jobs.add(job);
//                            jobs.addAll(jobList.InProgressJobs);
//                        }
                        try {
                            if (jobList.CompletedJobs != null) {
    //                            JobListTech.Jobs job = new JobListTech.Jobs();
    //                            job.header = "Completed Jobs";
    //                            jobs.add(job);
    //                            jobs.addAll(jobList.CompletedJobs);
                                for (int i = 0; i < jobList.CompletedJobs.size(); i++) {
                                    JobListTech.Jobs job = jobList.CompletedJobs.get(i);
                                    job.job_type = 3;
                                    jobs.add(job);
                                }
                                show();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                     /*   if (isRefresh) {
                            isRefresh = false;
//                            Toast.makeText(getActivity(), "Closed jobs fetched successfully", Toast.LENGTH_SHORT).show();
                        }*/
                        mSwipeRefreshLayout.setRefreshing(false);
                        adapter.refreshItem(jobs);
                    }
                    hideLoading();

                }

                @Override
                public void onFailure(Call<JobListTech> call, Throwable t) {
                    mSwipeRefreshLayout.setRefreshing(false);
                    hideLoading();
                    Helper.showAlert(getActivity(), "Could not able to fetch job list");
                }
            });
        } else {
            Helper.showAlert(getActivity(), "Internet is not connected");
        }
    }
    private void show() {
        LinearLayoutManager manager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new JoblistCompltedadapter(getActivity(), jobs, this);
        adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);

    }

   // private AlertDialog dialog;
   // int changestatus = 0;

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnChangeStatus:
//                JobListTech.Jobs jobs = (JobListTech.Jobs) view.getTag();
//
//                AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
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
//                            getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
//                        }
//
//                        @Override
//                        public void onFailure(Call<ResponseBody> call, Throwable t) {
//
//                        }
//                    });
//                });
//                builder.create().show();
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
                JobListTech.Jobs jobs = (JobListTech.Jobs) view.getTag();

                Intent intent1 = new Intent(getActivity(), UpdateJobActivity.class);
                intent1.putExtra("jobid", jobs.JobId);
                startActivity(intent1);


                break;
            case R.id.btnViewDetails:
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
                JobListTech.Jobs jobs1 = (JobListTech.Jobs) view.getTag();

                Intent intent2 = new Intent(getActivity(), JobDetailsActivity.class);
                intent2.putExtra("jobid", jobs1.JobId);
                startActivity(intent2);
                break;
            default:
                break;
        }
    }


    @Override
    public void statusChanged() {
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
    }

    /*@Override
    public void onRefreshClicked() {
        isRefresh = true;
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
    }*/

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            switch (requestCode) {
                case 123:
                    getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
                    break;
                default:
                    break;
            }
        }

    }



    private ProgressDialog progressDialog;

    private void showLoadingDialog(Context context) {
        progressDialog = new ProgressDialog(context);
        progressDialog.show();
        if (progressDialog.getWindow() != null) {
            progressDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }
        progressDialog.setContentView(R.layout.custom_loading);
        progressDialog.setIndeterminate(true);
        progressDialog.setCancelable(false);
        WindowManager.LayoutParams lp = progressDialog.getWindow().getAttributes();
        Window window = progressDialog.getWindow();
        lp.copyFrom(window.getAttributes());
        lp.width = WindowManager.LayoutParams.MATCH_PARENT;
        lp.height = WindowManager.LayoutParams.MATCH_PARENT;
        window.setAttributes(lp);
        progressDialog.getWindow().setBackgroundDrawable(context.getResources().
                getDrawable(R.drawable.gradient_for_progress_bar_bg));
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.show();
    }

    private void hideLoading() {
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override
    public void onRefresh() {
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));

    }
}
