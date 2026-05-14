package com.canonnew.ui.admin.joblist;

import android.app.AlertDialog;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.HelpRequestList;
import com.canonnew.ui.admin.adapter.JobAdminRequestAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class AdminRequestFragment extends Fragment implements  View.OnClickListener,JobAdminRequestAdapter.StatusChangeListner,AdminJobHomeActivity.RefreshClickListener,SwipeRefreshLayout.OnRefreshListener {

    private RecyclerView recyclerView;
    private ArrayList<HelpRequestList.Detail> helpList;
    private JobAdminRequestAdapter adapter;
    boolean isRefresh = false;
    private boolean isViewShown = false;
    SwipeRefreshLayout mSwipeRefreshLayout;
    String branchid="";

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_request_help, container, false);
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
        recyclerView = view.findViewById(R.id.recyclerView);
        mSwipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(R.id.swipe_container);
        mSwipeRefreshLayout.setOnRefreshListener(this);
        mSwipeRefreshLayout.setColorSchemeResources(R.color.colorPrimaryDark,
                android.R.color.holo_green_dark,
                android.R.color.holo_orange_dark,
                android.R.color.holo_blue_dark);
        ((AdminJobHomeActivity)getActivity()).setOnRefreshlClickListener(this);
         branchid= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyisFirstbranchid);

        getJobs();

    }

    private void getJobs() {

        try {
            if (Helper.isConnected(getActivity())) {
                showLoadingDialog(getActivity());
                API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                //  Call<AdminJobData> call = api.getAllJobs("GetAllJobs");
                String id= AppPreferences.getStringValue( getActivity(),PreferenceKeys.keyIsAdmin1 );
               // Toast.makeText(getContext(), id, Toast.LENGTH_SHORT).show();

                Call<HelpRequestList> call = api.getrequestbranchList("GetClientsHelp",id,id,branchid);
                call.enqueue(new Callback<HelpRequestList>() {
                    @Override
                    public void onResponse(Call<HelpRequestList> call, Response<HelpRequestList> response) {

                        try {
                            if (response != null) {
                                hideLoading();
                                HelpRequestList jobList = response.body();
                                helpList = new ArrayList<>();

                                helpList.addAll(jobList.getDetails());

                                show();
                                if (isRefresh){
                                    isRefresh = false;
                                    //                            Toast.makeText(getActivity(), "Allocated jobs fetched successfully", Toast.LENGTH_SHORT).show();
                                }
                                mSwipeRefreshLayout.setRefreshing(false);
                                adapter.refreshItem(helpList);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        hideLoading();
                    }


                    @Override
                    public void onFailure(Call<HelpRequestList> call, Throwable t) {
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void show() {

        LinearLayoutManager manager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new JobAdminRequestAdapter(getActivity(), helpList,this);
        //adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.closereq:
//
                try {
                    HelpRequestList.Detail jobreq = (HelpRequestList.Detail) v.getTag();

                    AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
                    builder.setTitle("Close Request");

                    builder.setMessage("Do you want to close the Request?");
                    builder.setPositiveButton("Close", (dialogInterface, i) -> {

                        showLoadingDialog(getActivity());
                        API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                        String id= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyEmpId);

                        Call<ResponseBody> callAssign = api.closebranchRequest("DeleteClientsHelp", jobreq.id,id,branchid);
                        callAssign.enqueue(new Callback<ResponseBody>() {
                            @Override
                            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                                try {
                                    hideLoading();
                                    Toast.makeText(getActivity(), "Request Closed successfully", Toast.LENGTH_LONG).show();
                                    getJobs();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }

                            @Override
                            public void onFailure(Call<ResponseBody> call, Throwable t) {
                                hideLoading();
                                Toast.makeText(getActivity(), "Could not close the job now, kindly try after come time.", Toast.LENGTH_LONG).show();
                            }
                        });
                    });
                    builder.create().show();
                    hideLoading();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                break;
        }
    }

    @Override
    public void onRefreshClicked() {
        isRefresh = true;
        getJobs();
    }

    @Override
    public void statusChanged() {

    }

    @Override
    public void onRefresh() {
        getJobs();
    }
}
