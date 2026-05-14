package com.canonnew.ui.joblist;

import android.Manifest;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.SearchView;

import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Filter;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.MainActivity;
import com.canonnew.Map.TechnicianBusAllowance;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.JobListTech;
import com.canonnew.ui.joblist.adapter.JobTechListAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static com.canonnew.ui.joblist.MapsActivity.MY_PERMISSIONS_REQUEST_LOCATION;


public class TechnicianJobListCompletedFragment extends Fragment implements View.OnClickListener,
        JobTechListAdapter.StatusChangeListner,SwipeRefreshLayout.OnRefreshListener{
    SwipeRefreshLayout mSwipeRefreshLayout;
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines,totaljob;
    private JobTechListAdapter adapter;
    private int[] status;
    OnImageClickListener onImageClickListener1;
    GPSTracker gps;
    SearchView Csv;
    ArrayList<JobListTech.Jobs> jobs;

    String phone="",phone1="";
    int i;
  //  boolean isRefresh = false;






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
        gps = new GPSTracker(getContext());
      /*  mSwipeRefreshLayout.post(new Runnable() {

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
        //((TechnicianJobHomeActivity)getActivity()).setOnRefreshlClickListener(this);
    }

    private void init(View view) {
        Csv = (SearchView) view.findViewById(R.id.tcSearch);
        recyclerView = view.findViewById(R.id.recyclerView);
        progressBar = view.findViewById(R.id.progress);
        lblNoMachines = view.findViewById(R.id.lblNoJobs);
        status = getResources().getIntArray(R.array.status);
        totaljob = view.findViewById(R.id.totaljob);


        /*LinearLayoutManager manager = new LinearLayoutManager(getActivity());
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
       // Toast.makeText(getContext(), machineId, Toast.LENGTH_SHORT).show();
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
                        i=jobList.InProgressJobs.size();
                        totaljob.setText(String.valueOf(i));
                        jobs = new ArrayList<>();

                        try {
                            if (jobList.InProgressJobs != null) {
                                for (int i=0; i<jobList.InProgressJobs.size();i++){
                                    JobListTech.Jobs job = jobList.InProgressJobs.get(i);
                                    job.job_type = 2;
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
        } else {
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

    private AlertDialog dialog;
    int changestatus = 0;

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnChangeStatus:

                gps = new GPSTracker(getContext());
                if(checkLocationPermission())  {
                    if (gps.canGetLocation()) {

                        onImageClickListener1=(OnImageClickListener) getActivity();
                        onImageClickListener1.onNextActivity(true);
                        JobListTech.Jobs jobs = (JobListTech.Jobs) view.getTag();

                        Intent intent1 = new Intent(getActivity(), FieldServiceReport.class);
                        intent1.putExtra("jobid", jobs.JobId);
                        intent1.putExtra("cusDetails", jobs.CustomerDetail);
                        intent1.putExtra("description", jobs.Complaint);
                        intent1.putExtra("rl", "no");
                        startActivityForResult(intent1, 123);
                    } else {

                        showSettingsAlert();
                    }
                }



                break;
            case R.id.travelallowance:
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
                JobListTech.Jobs jobs1 = (JobListTech.Jobs) view.getTag();

                Intent intent2= new Intent(getActivity(), TechnicianTravelAllowance.class);

                intent2.putExtra("jobid", jobs1.JobId);
                intent2.putExtra("cusDetails", jobs1.CustomerDetail);
                intent2.putExtra("description", jobs1.Complaint);
                // intent1.putExtra("jobid", jobs.MachineDetails);
                startActivityForResult(intent2, 123);


                break;
            case R.id.busexpense:
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
                JobListTech.Jobs jobs11 = (JobListTech.Jobs) view.getTag();
                Intent intent21= new Intent(getActivity(), TechnicianBusAllowance.class);
                intent21.putExtra("cusDetails", jobs11.JobId);

                // intent1.putExtra("jobid", jobs.MachineDetails);
                startActivityForResult(intent21, 123);


                break;
            case R.id.mobile1:
                // Toast.makeText(getContext(), "hi", Toast.LENGTH_SHORT).show();
                JobListTech.Jobs jobs12 = (JobListTech.Jobs) view.getTag();
                String mobile=jobs12.mobile1.toString();
                // Toast.makeText(getContext(), mobile, Toast.LENGTH_SHORT).show();
                try {
                    if (mobile.equals("")||mobile==null){
                        phone="";
                    }else{
                        phone=mobile;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                if(isPermissionGranted()){
                    // call_action(jobs2.ContractDetails);
                    call_action(phone);

                }

                break;


            case R.id.mobile2:
              // Toast.makeText(getContext(), "hi1", Toast.LENGTH_SHORT).show();

                JobListTech.Jobs jobs13 = (JobListTech.Jobs) view.getTag();
                String mobile1=jobs13.mobile2.toString();
                try {
                    if (mobile1.equals("")||mobile1==null){
                        phone1="";
                    }else{

                        phone1=mobile1;

                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                if(isPermissionGranted()){
                    // call_action(jobs2.ContractDetails);
                    call_action(phone1);

                }

                break;
            default:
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
    public void statusChanged() {
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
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

   /* @Override
    public void onRefreshClicked() {
        isRefresh = true;
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
    }*/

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

    public  boolean isPermissionGranted() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.CALL_PHONE)
                    == PackageManager.PERMISSION_GRANTED) {
               // Log.v("TAG","Permission is granted";
                return true;
            } else {

              //  Log.v("TAG","Permission is revoked";
                ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.CALL_PHONE}, 1);
                return false;
            }
        }
        else { //permission is automatically granted on sdk<23 upon installation
           // Log.v("TAG","Permission is granted";
            return true;
        }
    }
    public void call_action(String contractDetails){

        Intent callIntent = new Intent(Intent.ACTION_CALL);
        callIntent.setData(Uri.parse("tel:" + contractDetails));
        startActivity(callIntent);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String permissions[], int[] grantResults) {
        switch (requestCode) {

            case 1: {

                if (grantResults.length > 0
                        && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    Toast.makeText(getActivity(), "Permission granted", Toast.LENGTH_SHORT).show();
                    call_action(phone);
                } else {
                    Toast.makeText(getActivity(), "Permission denied", Toast.LENGTH_SHORT).show();
                }
                return;
            }
            case 2: {

                if (grantResults.length > 0
                        && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    Toast.makeText(getActivity(), "Permission granted", Toast.LENGTH_SHORT).show();
                    call_action(phone1);
                } else {
                    Toast.makeText(getActivity(), "Permission denied", Toast.LENGTH_SHORT).show();
                }
                return;
            }

            // other 'case' lines to check for other
            // permissions this app might request
        }
    }


}
