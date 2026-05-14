package com.canonnew.New;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.JobListTech;
import com.canonnew.ui.joblist.FieldServiceReport;
import com.canonnew.ui.joblist.GPSTracker;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;
import static com.canonnew.ui.joblist.MapsActivity.MY_PERMISSIONS_REQUEST_LOCATION;

public class RepairLetterFragment extends Fragment implements View.OnClickListener,SwipeRefreshLayout.OnRefreshListener{

    SwipeRefreshLayout mSwipeRefreshLayout;
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines,totaljob;
    private RepairLetterAdapter adapter;
    private int[] status;
    String phone="",phone1="";
    SearchView Csv;
    ArrayList<JobListTech.Jobs> jobs;
    GPSTracker gps;
    OnImageClickListener onImageClickListener1;

    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_technician_job, container, false);
        recyclerView = view.findViewById(R.id.recyclerView);
        totaljob = view.findViewById(R.id.totaljob);
        Csv = (SearchView) view.findViewById(R.id.tcSearch);
        Csv.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String query) {
                // int j= Csv.getQuery().length();
                //Toast.makeText(getContext(), String.valueOf(j), Toast.LENGTH_SHORT).show();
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
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));

        mSwipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(R.id.swipe_container);
        mSwipeRefreshLayout.setOnRefreshListener(this);
        mSwipeRefreshLayout.setColorSchemeResources(R.color.colorPrimaryDark,
                android.R.color.holo_green_dark,
                android.R.color.holo_orange_dark,
                android.R.color.holo_blue_dark);
        return view;
    }

    private void getJobs(String machineId) {
        // Showing refresh animation before making http call
        if (Helper.isConnected(getActivity())) {
            showLoadingDialog(getActivity());
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyEmpId);

            //Toast.makeText(getContext(), machineId, Toast.LENGTH_LONG).show();

            Call<JobListTech> call = api.getTechnicianJobs("GetTechnicianJobInfo", machineId,id);
            call.enqueue(new Callback<JobListTech>() {
                @Override
                public void onResponse(Call<JobListTech> call, Response<JobListTech> response) {
                    if (response != null) {
                        JobListTech jobList = response.body();
                        int j=jobList.EstimateJobs.size();
                        totaljob.setText(String.valueOf(j));
                        jobs = new ArrayList<>();

                        try {
                            if (jobList.EstimateJobs != null) {
                                for (int i=0; i<jobList.EstimateJobs.size();i++){
                                    JobListTech.Jobs job = jobList.EstimateJobs.get(i);
                                    //job.job_type = 2;
                                    jobs.add(job);
                                }
                                show();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                       /* if (isRefresh){
                            isRefresh = false;
                        }*/
                        // Stopping swipe refresh
                        mSwipeRefreshLayout.setRefreshing(false);
                        //adapter.refreshItem(jobs);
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
        } else {
            Helper.showAlert(getActivity(), "Internet is not connected");
        }
    }

    private void show() {
        LinearLayoutManager manager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new RepairLetterAdapter(getActivity(), jobs, this);
        //adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.update:
               // Toast.makeText(getContext(), "hi", Toast.LENGTH_SHORT).show();
                gps = new GPSTracker(getContext());
                if(checkLocationPermission())  {
                    if (gps.canGetLocation()) {

                        onImageClickListener1=(OnImageClickListener) getActivity();
                        onImageClickListener1.onNextActivity(true);
                        JobListTech.Jobs jobs = (JobListTech.Jobs) v.getTag();

                        Intent intent1 = new Intent(getActivity(), FieldServiceReport.class);
                        intent1.putExtra("jobid", jobs.JobId);
                        intent1.putExtra("cusDetails", jobs.CustomerDetail);
                        intent1.putExtra("description", jobs.Complaint);
                        intent1.putExtra("rl", "yes");
                        startActivityForResult(intent1, 123);
                    } else {

                        showSettingsAlert();
                    }
                }
                break;
        }

    }
    public void showSettingsAlert(){

        android.app.AlertDialog.Builder alertDialog = new android.app.AlertDialog.Builder(getActivity());
        // Setting Dialog Title
        alertDialog.setTitle("GPS is settings");
        // Setting Dialog Message
        alertDialog.setMessage("GPS is not enabled. Do you want to go to settings menu?");
        // On pressing Settings button
        alertDialog.setPositiveButton("Settings", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog,int which) {
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
                Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                getActivity().startActivity(intent);
            }
        });
        // on pressing cancel button
        alertDialog.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        // Showing Alert Message
        alertDialog.show();

    }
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

    public boolean checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(getContext(),
                ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(getActivity(),
                    ACCESS_FINE_LOCATION)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.
                new android.app.AlertDialog.Builder(getContext())
                        .setTitle(R.string.title_location_permission)
                        .setMessage(R.string.text_location_permission)
                        .setPositiveButton("ok", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                //Prompt the user once explanation has been shown
                                ActivityCompat.requestPermissions(getActivity(),
                                        new String[]{ACCESS_FINE_LOCATION},
                                        MY_PERMISSIONS_REQUEST_LOCATION);
                            }
                        })
                        .create()
                        .show();
            } else {
                // No explanation needed, we can request the permission.
                ActivityCompat.requestPermissions(getActivity(),
                        new String[]{ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public void onRefresh() {
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
    }
}
