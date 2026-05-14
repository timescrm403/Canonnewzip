package com.canonnew.Map.TechSales;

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
import com.canonnew.model.TechSalesEstimateModel;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;

public class TechSalesEstimatedLeads extends Fragment implements  View.OnClickListener, SwipeRefreshLayout.OnRefreshListener {
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines,totaljob;
    private TechSalesEstimateAdapter adapter;
    private int[] status;
    SearchView Csv;
    private ArrayList<TechSalesEstimateModel.QuoteAppoinment> jobs;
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

        recyclerView = rootView.findViewById(R.id.recyclerView);
        progressBar = rootView.findViewById(R.id.progress);
        lblNoMachines = rootView.findViewById(R.id.lblNoJobs);
        Csv = (SearchView) rootView.findViewById(R.id.tcSearch);
       // status = getResources().getIntArray(R.array.status);

        totaljob = rootView.findViewById(R.id.totaljob);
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


        return rootView;
    }

    private void getJobs(String Empid) {
       // Toast.makeText(getContext(), "hi", Toast.LENGTH_SHORT).show();
        if (Helper.isConnected(getActivity())) {
            //showLoadingDialog(getActivity());
            API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
            //  Call<AdminJobData> call = api.getAllJobs("GetAllJobs");
            String id= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyEmpId);

            Call<TechSalesEstimateModel> call = api.getTechAllocateAppointments1("GetQuoteAppoinmentsTech",Empid,id);
            call.toString();
            call.enqueue(new Callback<TechSalesEstimateModel>() {
                @Override
                public void onResponse(Call<TechSalesEstimateModel> call, Response<TechSalesEstimateModel> response) {
                    try {
                        if (response != null) {
                            hideLoading();
                            TechSalesEstimateModel jobList = response.body();
                            int i=jobList.getQuoteAppoinments().size();
                            totaljob.setText(String.valueOf(i));
                            jobs = new ArrayList<>();
                            //   if (jobList.OpenAppoinments != null){
                            //                            AdminJobData.Jobs openJobs = new AdminJobData.Jobs();
                            //                            openJobs.header = "Open Jobs";
                            //                            jobs.add(openJobs);
                            jobs.addAll(jobList.getQuoteAppoinments());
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
                public void onFailure(Call<TechSalesEstimateModel> call, Throwable t) {
                    mSwipeRefreshLayout.setRefreshing(false);
                    hideLoading();
                    if (isViewShown) {
                        //  Helper.showAlert(getActivity(), "Could not able to fetch job list");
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
        adapter = new TechSalesEstimateAdapter(getActivity(), jobs, this);
        // adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);

    }

    @Override
    public void onRefresh() {
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));

    }

    @Override
    public void onClick(View v) {

        switch (v.getId()){
            case R.id.btnChangeStatus:
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
               // Toast.makeText(getContext(), "hi", Toast.LENGTH_SHORT).show();
                TechSalesEstimateModel.QuoteAppoinment jobData = (TechSalesEstimateModel.QuoteAppoinment) v.getTag();
                // jobData.customerInfo;
                Intent intent=new Intent(getContext(), TechSalesEstimateViewActivity.class);
                intent.putExtra("jobid", jobData.getAppointmentId());
                intent.putExtra("customerInfo", jobData.getCustomerInfo());
                intent.putExtra("committedon", jobData.getCommittedon());
                intent.putExtra("attendedby", jobData.getAttendedby());
                startActivity(intent);
                break;
        }

    }
}
