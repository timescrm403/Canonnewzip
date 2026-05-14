package com.canonnew.ui.admin.joblist;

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
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.AdminJobData;
import com.canonnew.model.JobListTech;
import com.canonnew.model.TechnicianList;
import com.canonnew.ui.admin.adapter.open.JobAdminOpenListAdapter;
import com.canonnew.ui.admin.sales.AdminSalesActivity;
import com.canonnew.ui.createjob.CreateJobActivity;
import com.canonnew.ui.jobdetails.JobDetailsActivity;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminOpenFragment extends Fragment implements  View.OnClickListener,JobAdminOpenListAdapter.StatusChangeListner,AdminJobHomeActivity.RefreshClickListener,AdminSalesActivity.RefreshClickListener,SwipeRefreshLayout.OnRefreshListener {

    SwipeRefreshLayout mSwipeRefreshLayout;
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines,totaljob;
    private JobAdminOpenListAdapter adapter;
    private int[] status;
    SearchView Csv;
    private ArrayList<AdminJobData.Jobs> jobs;
    DataSavedListener dataSavedListener;
    boolean isRefresh = false;
    private boolean isViewShown = false;
    int i;
    String branchid="";

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_admin_jobs, container, false);
    }



    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            // load data here
            //Toast.makeText(getContext(),"",Toast.LENGTH_LONG).show();
            isViewShown = true;
        }else{
            // fragment is no longer visible
            isViewShown = false;
        }
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        init(view);
        try {
            ((AdminJobHomeActivity)getActivity()).setOnRefreshlClickListener(this);
            ((AdminSalesActivity)getActivity()).setOnRefreshlClickListener((AdminSalesActivity.RefreshClickListener) this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void init(View view) {
        recyclerView = view.findViewById(R.id.recyclerView);
        progressBar = view.findViewById(R.id.progress);
        lblNoMachines = view.findViewById(R.id.lblNoJobs);
        Csv = (SearchView) view.findViewById(R.id.tcSearch);
        status = getResources().getIntArray(R.array.status);

        totaljob = view.findViewById(R.id.totaljob);

       /* LinearLayoutManager manager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new JobAdminListAdapter(getActivity(), null, this);
        adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);*/
         branchid= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyisFirstbranchid);

        getJobs();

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

        mSwipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(R.id.swipe_container);
        mSwipeRefreshLayout.setOnRefreshListener(this);
        mSwipeRefreshLayout.setColorSchemeResources(R.color.colorPrimaryDark,
                android.R.color.holo_green_dark,
                android.R.color.holo_orange_dark,
                android.R.color.holo_blue_dark);

    }

    private void getJobs() {
        if (Helper.isConnected(getActivity())) {
            showLoadingDialog(getActivity());
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue( getActivity(),PreferenceKeys.keyIsAdmin1);
            //  Call<AdminJobData> call = api.getAllJobs("GetAllJobs");
            Call<AdminJobData> call = api.getAllbranchJobs("AdminGetAllOpenJobs",id,id,branchid);
            call.enqueue(new Callback<AdminJobData>() {
                @Override
                public void onResponse(Call<AdminJobData> call, Response<AdminJobData> response) {
                    try {
                        if (response != null) {
                            AdminJobData jobList = response.body();
                            i=jobList.OpenJobs.size();
                            totaljob.setText(String.valueOf(i));
                            jobs = new ArrayList<>();
                            if (jobList.OpenJobs != null){
                                //                            AdminJobData.Jobs openJobs = new AdminJobData.Jobs();
                                //                            openJobs.header = "Open Jobs";
                                //                            jobs.add(openJobs);
                                jobs.addAll(jobList.OpenJobs);
                                show();
                            }
                            if (isRefresh){
                                isRefresh = false;
                              // Toast.makeText(getActivity(), "Allocated jobs fetched successfully", Toast.LENGTH_SHORT).show();
                            }
                            mSwipeRefreshLayout.setRefreshing(false);
                            adapter.refreshItem(jobs);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    hideLoading();
                }
                @Override
                public void onFailure(Call<AdminJobData> call, Throwable t) {
                    mSwipeRefreshLayout.setRefreshing(false);
                    hideLoading();
                    if (isViewShown) {
                        Helper.showAlert(getActivity(), "Could not able to fetch job list");
                    }
                }
            });
        }else{
            Helper.showAlert(getActivity(), "Internet is not connected");
        }
    }

    private void show() {
        LinearLayoutManager manager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new JobAdminOpenListAdapter(getActivity(), jobs, this);
        adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);

    }
    private AlertDialog dialog;
    int changestatus = 0;
    String[] technianName;
    String[] technicianId;
    String techId;

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.btnAddJob:
                Intent intent = new Intent(getActivity(), CreateJobActivity.class);
                intent.putParcelableArrayListExtra("machines", getActivity().getIntent().getParcelableArrayListExtra("machines"));
                startActivityForResult(intent, 123);
                break;
            case R.id.btnViewDetails:
                JobListTech.Jobs jobs1 = (JobListTech.Jobs) view.getTag();

                Intent intent2 = new Intent(getActivity(), JobDetailsActivity.class);
                intent2.putExtra("jobid", jobs1.JobId);
                startActivity(intent2);
                break;
            case R.id.btnChangeStatus:
              //JobListTech.Jobs jobs = (JobListTech.Jobs) view.getTag();
              // Intent intent1 = new Intent(this, UpdateJobActivity.class);
              //intent1.putExtra("jobid", jobs.JobId);
                //startActivity(intent1);

                AdminJobData.Jobs jobData = (AdminJobData.Jobs) view.getTag();
                showLoadingDialog(getActivity());
                 String id= AppPreferences.getStringValue( getActivity(),PreferenceKeys.keyIsAdmin1 );
                API  api = RestAdapter.getInstance().getRetrofit().create(API.class);
                Call<TechnicianList> call = api.getTechnicianbranchList("GetAllTechnicians",id,id,branchid);
                call.enqueue(new Callback<TechnicianList>() {
                    @Override
                    public void onResponse(Call<TechnicianList> call, Response<TechnicianList> response) {
                        if (response.body() != null) {
                            TechnicianList technicianList = response.body();
                            if (technicianList.Technicians != null) {
                                technianName = new String[technicianList.Technicians.size()];
                                technicianId = new String[technicianList.Technicians.size()];

                                for (int i=0; i<technicianList.Technicians.size(); i++){
                                    technianName[i] = technicianList.Technicians.get(i).TechName;
                                    technicianId[i] = technicianList.Technicians.get(i).TechID;
                                }

                                AlertDialog.Builder builder = new AlertDialog.Builder(getActivity(),  R.style.AppTheme_Dialog_Dark);
                                builder.setTitle("Allocate To");



                                builder.setSingleChoiceItems(technianName, -1, (dialogInterface, i) -> techId = technicianId[i]);
                                builder.setPositiveButton("Allocate", (dialogInterface, i) -> {
                                    API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                                    showLoadingDialog(getActivity());
                                    Call<ResponseBody> callAssign = api.allocateJobTobranchTechnician("AllocateJobToTechnician", jobData.JobId, techId,id,branchid);
                                    callAssign.enqueue(new Callback<ResponseBody>() {
                                        @Override
                                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                            try {
                                                getJobs();
                                                hideLoading();
                                                Toast.makeText(getActivity(), "Job allocated successfully", Toast.LENGTH_LONG).show();
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                           /* if (dataSavedListener != null) {
                                                dataSavedListener.onDataSaved();
                                            }*/
                                        }

                                        @Override
                                        public void onFailure(Call<ResponseBody> call, Throwable t) {
                                            hideLoading();
                                            Toast.makeText(getActivity(), "Could not allocate the job now, kindly try after come time.", Toast.LENGTH_LONG).show();
                                        }
                                    });
                                });
                                builder.create().show();

                            }
                        }
                        hideLoading();
                    }

                    @Override
                    public void onFailure(Call<TechnicianList> call, Throwable t) {
                        hideLoading();
                        Toast.makeText(getActivity(), "Could not able to fetch technician list, please try after some time.", Toast.LENGTH_LONG).show();
                    }
                });

                break;
            default:
                break;
        }
    }

    @Override
    public void statusChanged() {
        getJobs();
    }


    private ProgressDialog progressDialog;

    private   void showLoadingDialog(Context context) {
        if (progressDialog == null){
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
        }

        progressDialog.show();
    }

    private  void hideLoading(){
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override
    public void onRefreshClicked() {
        isRefresh = true;
        getJobs();

    }

    public void setDataSavedListener(DataSavedListener listner){
        this.dataSavedListener = listner;
    }

    @Override
    public void onRefresh() {
        getJobs();

    }

    public interface DataSavedListener {
        void onDataSaved();
    }

}

