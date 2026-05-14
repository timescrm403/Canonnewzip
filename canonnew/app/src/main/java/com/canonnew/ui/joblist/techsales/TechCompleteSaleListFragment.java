package com.canonnew.ui.joblist.techsales;

import android.content.Intent;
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
import android.widget.Filter;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.Map.TechSales.TechSalesViewActivity;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.AdminSalesInfo;
import com.canonnew.ui.admin.joblist.AdminOpenFragment;
import com.canonnew.ui.joblist.techsales.techsalesadapter.TechCompleteSaleListAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class TechCompleteSaleListFragment extends Fragment implements  View.OnClickListener,SwipeRefreshLayout.OnRefreshListener{
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines,totaljob;
    private TechCompleteSaleListAdapter adapter;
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
        View rootView =  inflater.inflate(R.layout.activity_admin_sales1, container, false);

        mSwipeRefreshLayout = (SwipeRefreshLayout) rootView.findViewById(R.id.swipe_container);
        mSwipeRefreshLayout.setOnRefreshListener(this);
        mSwipeRefreshLayout.setColorSchemeResources(R.color.colorPrimaryDark,
                android.R.color.holo_green_dark,
                android.R.color.holo_orange_dark,
                android.R.color.holo_blue_dark);


        return rootView;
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

    private void getJobs(String Empid) {
        if (Helper.isConnected(getActivity())) {
            showLoadingDialog(getActivity());
            API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
            //  Call<AdminJobData> call = api.getAllJobs("GetAllJobs");
            String id= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyEmpId);

            Call<AdminSalesInfo> call = api.getTechCompleteAppointments("GetCompletedAppTech",Empid,id);
            call.toString();
            call.enqueue(new Callback<AdminSalesInfo>() {
                @Override
                public void onResponse(Call<AdminSalesInfo> call, Response<AdminSalesInfo> response) {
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
        adapter = new TechCompleteSaleListAdapter(getActivity(), jobs, this);
        // adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);

    }



    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnViewDetails:
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
                AdminSalesInfo.Jobs jobData = (AdminSalesInfo.Jobs) v.getTag();
               // String hi=jobData.getEmpId();



                Intent intent=new Intent(getActivity(), TechSalesViewActivity.class);
                intent.putExtra("jobid", jobData.getAppointmentId());
                // Toast.makeText(getActivity(), ""+jobData.getAppointmentId(), Toast.LENGTH_SHORT).show();


                startActivity(intent);

                break;
            case R.id.btnChangeStatus:
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
              AdminSalesInfo.Jobs jobData1 = (AdminSalesInfo.Jobs) v.getTag();
               /*  Intent intent=new Intent(getActivity(),TechSaleServiceReport.class);
                intent.putExtra("cusDetails", jobData.customerInfo);
                intent.putExtra("description",jobData.customerInfo);
                intent.putExtra("appointmentid",jobData.appointmentId);

                startActivity(intent);*/
                AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
                builder.setTitle("Close Lead");
                builder.setNegativeButton("No",((dialog1, which) -> {
                    dialog1.dismiss();
                }));
                builder.setMessage("Do you want to close the Lead?");
                builder.setPositiveButton("Yes", (dialogInterface, i) -> {
                   // showLoadingDialog(getActivity());
                    API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                    String id= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyEmpId);

                    Call<ResponseBody> callAssign = api.closeJob1("CloseAppoinment", jobData1.getAppointmentId(),id);
                    callAssign.enqueue(new Callback<ResponseBody>() {
                        @Override
                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                            getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
                            hideLoading();
                            Toast.makeText(getActivity(), "Lead closed successfully", Toast.LENGTH_LONG).show();
                        }

                        @Override
                        public void onFailure(Call<ResponseBody> call, Throwable t) {
                            hideLoading();
                            Toast.makeText(getActivity(), "Could not close the job now, kindly try after come time.", Toast.LENGTH_LONG).show();
                        }
                    });
                });

                builder.create().show();
                break;
            default:
                break;



        }

    }

    @Override
    public void onRefresh() {
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));

    }
}


