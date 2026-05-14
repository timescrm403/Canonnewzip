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
import androidx.appcompat.app.AlertDialog;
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
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.JobListTech;
import com.canonnew.ui.joblist.adapter.JobTechListAdapter;
import com.canonnew.ui.joblist.updatejob.UpdateJobActivity;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;



public class TechnicianJobListInProgressFragment extends Fragment implements  View.OnClickListener,
        JobTechListAdapter.StatusChangeListner, SwipeRefreshLayout.OnRefreshListener{
    SwipeRefreshLayout mSwipeRefreshLayout;
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines,totaljob;
    private JobTechListAdapter adapter;
    private int[] status;
    SearchView Csv;
    ArrayList<JobListTech.Jobs> jobs;
    int i;
//    boolean isRefresh = false;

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

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        init(view);
       // ((TechnicianJobHomeActivity)getActivity()).setOnRefreshlClickListener(this);
    }

    private void init(View view) {
        Csv = (SearchView) view.findViewById(R.id.tcSearch);
        totaljob = view.findViewById(R.id.totaljob);
        recyclerView = view.findViewById(R.id.recyclerView);
        progressBar = view.findViewById(R.id.progress);
        lblNoMachines = view.findViewById(R.id.lblNoJobs);

        status = getResources().getIntArray(R.array.status);

      /*  LinearLayoutManager manager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new JobTechListAdapter(getActivity(), null, this);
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
        // Showing refresh animation before making http call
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
                        i=jobList.AllocatedJobs.size();
                        totaljob.setText(String.valueOf(i));
                        jobs = new ArrayList<>();


                        try {
                            if (jobList.AllocatedJobs != null){

                                for (int i=0; i<jobList.AllocatedJobs.size();i++){
                                    JobListTech.Jobs job = jobList.AllocatedJobs.get(i);
                                    job.job_type = 1;
                                    jobs.add(job);
                                }
                                show();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                        // Stopping swipe refresh
                        mSwipeRefreshLayout.setRefreshing(false);
                        adapter.refreshItem(jobs);
                    }
                   hideLoading();
                }

                @Override
                public void onFailure(Call<JobListTech> call, Throwable t) {
                   hideLoading();
                    mSwipeRefreshLayout.setRefreshing(false);
                    Helper.showAlert(getActivity(), "Could not able to fetch job list");
                }
            });
        }else{
            Helper.showAlert(getActivity(), "Internet is not connected");
        }
    }
    public void show(){
        LinearLayoutManager manager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new JobTechListAdapter(getActivity(), jobs, this);
        adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);
    }
    private  AlertDialog dialog;
    int changestatus = 0;
    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.btnChangeStatus:

                JobListTech.Jobs jobs = (JobListTech.Jobs) view.getTag();

                Intent intent1 = new Intent(getActivity(), UpdateJobActivity.class);
                intent1.putExtra("jobid", jobs.JobId);
                startActivityForResult(intent1, 123);



                break;
            default:
                break;
        }
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK){
            if (requestCode == 123){
                getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
            }
        }
    }

    @Override
    public void statusChanged() {
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
    }

   /* @Override
    public void onRefreshClicked() {
        isRefresh = true;
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
    }
*/
    private ProgressDialog progressDialog;

    private   void showLoadingDialog(Context context) {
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

    private  void hideLoading(){
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
    @Override
    public void onRefresh() {
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));

    }
}
