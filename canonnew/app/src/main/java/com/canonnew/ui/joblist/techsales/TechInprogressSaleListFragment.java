package com.canonnew.ui.joblist.techsales;

import android.Manifest;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.SearchView;

import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.Map.TechSales.TechSalesExpenseActivity;
import com.canonnew.Map.TechniciansalesBusExpense;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.AdminSalesInfo;
import com.canonnew.model.JobListTech;
import com.canonnew.ui.admin.joblist.AdminOpenFragment;
import com.canonnew.ui.joblist.FieldServiceReport;
import com.canonnew.ui.joblist.GPSTracker;
import com.canonnew.ui.joblist.techsales.techsalesadapter.TechInprogressSaleListAdapter;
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

public class TechInprogressSaleListFragment extends Fragment implements  View.OnClickListener,SwipeRefreshLayout.OnRefreshListener{
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines,totaljob;
    private TechInprogressSaleListAdapter adapter;
    private int[] status;
    SearchView Csv;
    private ArrayList<AdminSalesInfo.Jobs> jobs;
    AdminOpenFragment.DataSavedListener dataSavedListener;
    boolean isRefresh = false;
    String[] technianName;
    String[] technicianId;
    String techId;
    GPSTracker gps;
    private boolean isViewShown = false;
    String phone="",phone1="";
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
        gps = new GPSTracker(getContext());
        //String id1="1087";
        getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
        String id=AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId);
        //Toast.makeText(getActivity(), id, Toast.LENGTH_SHORT).show();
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
            //Call<AdminJobData> call = api.getAllJobs("GetAllJobs");
            String id= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyEmpId);

            Call<AdminSalesInfo> call = api.getTechInprogAppointments("GetInProgressAppTech",Empid,id);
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
        adapter = new TechInprogressSaleListAdapter(getActivity(), jobs, this);
        // adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);

    }



    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnChangeStatus:
                gps = new GPSTracker(getContext());
                if(checkLocationPermission())  {
                    if (gps.canGetLocation()) {
                        onImageClickListener1=(OnImageClickListener) getActivity();
                        onImageClickListener1.onNextActivity(true);
                        AdminSalesInfo.Jobs jobData = (AdminSalesInfo.Jobs) v.getTag();
                        Intent intent=new Intent(getActivity(),TechSaleServiceReport.class);
                        intent.putExtra("cusDetails", jobData.customerInfo);
                        intent.putExtra("description",jobData.description);
                        intent.putExtra("appointmentid",jobData.appointmentId);
                        startActivityForResult(intent,123);
                    } else {

                        showSettingsAlert();
                    }
                }

                break;
            case R.id.travelallowance:
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
               // Toast.makeText(getActivity(), "Allocated jobs fetched successfully", Toast.LENGTH_SHORT).show();
                AdminSalesInfo.Jobs jobData1 = (AdminSalesInfo.Jobs) v.getTag();
                Intent intent1=new Intent(getActivity(), TechSalesExpenseActivity.class);
                intent1.putExtra("cusDetails", jobData1.appointmentId);
                startActivity(intent1);
                break;


            case R.id.busexpense:
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
                AdminSalesInfo.Jobs jobData11 = (AdminSalesInfo.Jobs) v.getTag();
                Intent intent21= new Intent(getActivity(), TechniciansalesBusExpense.class);
                intent21.putExtra("cusDetails", jobData11.appointmentId);

                // intent1.putExtra("jobid", jobs.MachineDetails);
                startActivityForResult(intent21, 123);


                break;
            case R.id.mobile1:
                // Toast.makeText(getContext(), "hi", Toast.LENGTH_SHORT).show();
                AdminSalesInfo.Jobs jobs12 = (AdminSalesInfo.Jobs) v.getTag();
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

                AdminSalesInfo.Jobs jobs13 = (AdminSalesInfo.Jobs) v.getTag();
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
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK){
            if (requestCode == 123){
                getJobs(AppPreferences.getStringValue(getActivity(), PreferenceKeys.keyEmpId));
            }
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

