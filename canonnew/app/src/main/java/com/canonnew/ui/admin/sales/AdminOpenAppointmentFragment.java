package com.canonnew.ui.admin.sales;

import android.app.Activity;
import android.content.Intent;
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
import android.widget.Filter;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.AdminSalesInfo;
import com.canonnew.ui.admin.joblist.AdminOpenFragment;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;

public class AdminOpenAppointmentFragment extends Fragment implements  View.OnClickListener,SwipeRefreshLayout.OnRefreshListener{

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines,totaljob;
    private AppointmentOpenListAdapter adapter;
    private int[] status;
    SearchView Csv;
    private ArrayList<AdminSalesInfo.Jobs> jobs;
    AdminOpenFragment.DataSavedListener dataSavedListener;
    boolean isRefresh = false;
    String[] technianName;
    String[] technicianId;
    String techId;
    private boolean isViewShown = false;
    SwipeRefreshLayout mSwipeRefreshLayout;
    OnImageClickListener onImageClickListener1;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_admin_sales1, container, false);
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

    }

    private void init(View view) {
        recyclerView = view.findViewById(R.id.recyclerView);
        progressBar = view.findViewById(R.id.progress);
        lblNoMachines = view.findViewById(R.id.lblNoJobs);
        Csv = (SearchView) view.findViewById(R.id.tcSearch);
        status = getResources().getIntArray(R.array.status);

        totaljob = view.findViewById(R.id.totaljob);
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

           // showLoadingDialog(getActivity());
            API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
            //  Call<AdminJobData> call = api.getAllJobs("GetAllJobs");
            String id= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyisFirstbranchid);

            Call<AdminSalesInfo> call = api.getAllbranchOpenAppointments("GetOpenAppoinments",id,branchid);
            call.toString();
            call.enqueue(new Callback<AdminSalesInfo>() {
                @Override
                public void onResponse(Call<AdminSalesInfo> call, Response<AdminSalesInfo> response) {
                    hideLoading();
                    try {
                        if (response != null) {
                            hideLoading();
                            AdminSalesInfo jobList = response.body();
                           int i=jobList.OpenAppoinments.size();
                            totaljob.setText(String.valueOf(i));
                            jobs = new ArrayList<>();
                         //   if (jobList.OpenAppoinments != null){
                                //                            AdminJobData.Jobs openJobs = new AdminJobData.Jobs();
                                //                            openJobs.header = "Open Jobs";
                                //                            jobs.add(openJobs);
                                jobs.addAll(jobList.OpenAppoinments);
                                show();
                         //   }
                            if (isRefresh){
                                isRefresh = false;
//                            Toast.makeText(getActivity(), "Allocated jobs fetched successfully", Toast.LENGTH_SHORT).show();
                            }
                            mSwipeRefreshLayout.setRefreshing(false);
                            adapter.refreshItem(jobs);
                        }
                    } catch (Exception e) {
                        mSwipeRefreshLayout.setRefreshing(false);
                        hideLoading();
                        e.printStackTrace();
                    }
                    hideLoading();
                }
                @Override
                public void onFailure(Call<AdminSalesInfo> call, Throwable t) {
                    mSwipeRefreshLayout.setRefreshing(false);
                    hideLoading();
                    if (isViewShown) {
                       // Helper.showAlert(getActivity(), "Could not able to fetch job list");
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
        adapter = new AppointmentOpenListAdapter(getActivity(), jobs, this);
       // adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnChangeStatus:
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
                AdminSalesInfo.Jobs jobData = (AdminSalesInfo.Jobs) v.getTag();
               // jobData.customerInfo;
                Intent intent=new Intent(getContext(),AppointmentDetailsView.class);
                intent.putExtra("jobid", jobData.appointmentId);
                intent.putExtra("customerInfo", jobData.customerInfo);
                intent.putExtra("committedon", jobData.committedon);
                intent.putExtra("attendedby", jobData.attendedby);
                intent.putExtra("flag", "0");
                startActivityForResult(intent, 2121);
                break;
        }

    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK){
            if (requestCode == 2121){
                getJobs();
            }
        }
    }

    @Override
    public void onRefresh() {
        getJobs();

    }

    /*@Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.btnChangeStatus:

                AdminSalesInfo.Jobs jobData = (AdminSalesInfo.Jobs) v.getTag();
                showLoadingDialog(getActivity());
                API  api = RestAdapter.getInstance().getRetrofit1().create(API.class);
                Call<SalesEmployeList> call = api.getSalesEmployees("GetSalesEmployees");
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

                                AlertDialog.Builder builder = new AlertDialog.Builder(getActivity(),  R.style.AppTheme_Dialog_Dark);
                                builder.setTitle("Allocate To");



                                builder.setSingleChoiceItems(technianName, -1, (dialogInterface, i) -> techId = technicianId[i]);
                                builder.setPositiveButton("Allocate", (dialogInterface, i) -> {
                                    API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
                                    showLoadingDialog(getActivity());
                                    Call<ResponseBody> callAssign = api.allocateJobToTechnician("AllocateAppToTech",techId, jobData.appointmentId);
                                    callAssign.enqueue(new Callback<ResponseBody>() {
                                        @Override
                                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                            hideLoading();
                                            try {
                                                response.body();
                                                getJobs();
                                                hideLoading();
                                                Toast.makeText(getActivity(), "Job allocated successfully", Toast.LENGTH_LONG).show();
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                           *//* if (dataSavedListener != null) {
                                                dataSavedListener.onDataSaved();
                                            }*//*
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
                    public void onFailure(Call<SalesEmployeList> call, Throwable t) {
                        hideLoading();
                        Toast.makeText(getActivity(), "Could not able to fetch technician list, please try after some time.", Toast.LENGTH_LONG).show();
                    }
                });

                break;

        }

    }*/
}
