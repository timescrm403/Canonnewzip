package com.canonnew.ui.admin.joblist;

import android.Manifest;
import android.app.DownloadManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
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

import com.canonnew.BuildConfig;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.AdminCompletedJobData;
import com.canonnew.ui.admin.adapter.completed.JobAdminCompletedListAdapter;
import com.canonnew.ui.createjob.CreateJobActivity;
import com.canonnew.ui.jobdetails.JobDetailsActivity;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Madhavan on 1/10/2018.
 */

public class AdminClosedJobFragment extends Fragment implements  View.OnClickListener, JobAdminCompletedListAdapter.StatusChangeListner,AdminJobHomeActivity.RefreshClickListener,SwipeRefreshLayout.OnRefreshListener{

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines,totaljob;
    private JobAdminCompletedListAdapter adapter;
    SearchView Csv;
    private int[] status;
    private ArrayList<AdminCompletedJobData.CompletedJobs> jobs;
    boolean isRefresh = false;
    private boolean isViewShown = false;
    SwipeRefreshLayout mSwipeRefreshLayout;
    String name1="";
    NotificationChannel mChannel;
    OnImageClickListener onImageClickListener1;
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
        ((AdminJobHomeActivity)getActivity()).setOnRefreshlClickListener(this);
    }

    private void init(View view) {
        recyclerView = view.findViewById(R.id.recyclerView);
        progressBar = view.findViewById(R.id.progress);
        lblNoMachines = view.findViewById(R.id.lblNoJobs);
        Csv = (SearchView) view.findViewById(R.id.tcSearch);
        Csv.setQueryHint("Search by Report Number,Customer Details..");
        status = getResources().getIntArray(R.array.status);
        totaljob = view.findViewById(R.id.totaljob);
        branchid= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyisFirstbranchid);

       /* LinearLayoutManager manager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new JobAdminCompletedListAdapter(getActivity(), null, this);
        adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);*/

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
            String id= AppPreferences.getStringValue( getActivity(),PreferenceKeys.keyIsAdmin1);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);

            Call<AdminCompletedJobData> call = api.getCompletedbranchJobs("GetAllCompletedJobs",id,id,branchid);
            call.enqueue(new Callback<AdminCompletedJobData>() {
                @Override
                public void onResponse(Call<AdminCompletedJobData> call, Response<AdminCompletedJobData> response) {
                    try {
                        if (response != null) {
                            AdminCompletedJobData jobList = response.body();
                            int i=jobList.CompletedJobs.size();
                            totaljob.setText(String.valueOf(i));
                             jobs = new ArrayList<>();
                            if (jobList.CompletedJobs != null){
    //                            AdminCompletedJobData.CompletedJobs openJobs = new AdminCompletedJobData.CompletedJobs();
    //                            openJobs.header = "Completed Jobs";
    //                            jobs.add(openJobs);
                                jobs.addAll(jobList.CompletedJobs);
                                show();
                            }
                            if (isRefresh){
                                isRefresh = false;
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
                public void onFailure(Call<AdminCompletedJobData> call, Throwable t) {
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
        adapter = new JobAdminCompletedListAdapter(getActivity(), jobs, this);
        adapter.setStatusChangeListner(this);
        recyclerView.setAdapter(adapter);
    }

    private  AlertDialog dialog;
    int changestatus = 0;
    String[] technianName;
    String[] technicianId;
    String techId;
    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onClick(View view) {
        switch (view.getId()){
            /*case R.id.btnAddJob:
                Intent intent = new Intent(getActivity(), CreateJobActivity.class);
                intent.putParcelableArrayListExtra("machines", getActivity().getIntent().getParcelableArrayListExtra("machines"));
                startActivityForResult(intent, 123);
                break;*/
            case R.id.btnViewDetails:
                onImageClickListener1=(OnImageClickListener) getActivity();
                onImageClickListener1.onNextActivity(true);
                AdminCompletedJobData.CompletedJobs jobData1 = (AdminCompletedJobData.CompletedJobs) view.getTag();
                Intent intent2 = new Intent(getActivity(), JobDetailsActivity.class);
                intent2.putExtra("jobid", jobData1.JobId);
                startActivity(intent2);
                break;
            case R.id.btnChangeStatus:
//                JobListTech.Jobs jobs = (JobListTech.Jobs) view.getTag();
//
//                Intent intent1 = new Intent(this, UpdateJobActivity.class);
//                intent1.putExtra("jobid", jobs.JobId);
//                startActivity(intent1);

                AdminCompletedJobData.CompletedJobs jobData = (AdminCompletedJobData.CompletedJobs) view.getTag();

                AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
                builder.setTitle("Close Job");

                builder.setMessage("Do you want to close the Job?");
                builder.setPositiveButton("Yes", (dialogInterface, i) -> {
                    showLoadingDialog(getActivity());
                    API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                    String id= AppPreferences.getStringValue(getContext(), PreferenceKeys.keyEmpId);

                    Call<ResponseBody> callAssign = api.closebranchJob("UpdateJobStatusNew", jobData.JobId, "99",id,branchid);
                    callAssign.enqueue(new Callback<ResponseBody>() {
                        @Override
                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                            getJobs();
                            hideLoading();
                            Toast.makeText(getActivity(), "Job closed successfully", Toast.LENGTH_LONG).show();
                        }

                        @Override
                        public void onFailure(Call<ResponseBody> call, Throwable t) {
                            hideLoading();
                            Toast.makeText(getActivity(), "Could not close the job now, kindly try after come time.", Toast.LENGTH_LONG).show();
                        }
                    });
                });
                builder.setNegativeButton("No",((dialog1, which) -> {
                    dialog1.dismiss();
                }));
                builder.create().show();
                break;

            case R.id.downloadfsr:
                isStoragePermissionGranted();
                AdminCompletedJobData.CompletedJobs jobData3 = (AdminCompletedJobData.CompletedJobs) view.getTag();
                if(isStoragePermissionGranted()){
                    download1(view,jobData3.JobId,jobData3.CustomerDetail);
                }
                break;
            default:
                break;
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    public void download1(View view, String appid,String customerdetail) {
        // Toast.makeText(getContext(),appid,Toast.LENGTH_LONG).show();
        int random = (int)(Math.random() * 50 + 1);
        long date2 = System.currentTimeMillis();
        String customername[]=customerdetail.split(",");
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy_MM_dd_HH:mm:ss");
        // name1="Geevi FSR"+sdf1.format(date2)+".pdf";
        name1=customername[0]+appid+"_"+sdf1.format(date2)+".pdf";

        Uri uri= Uri.parse("https://timescrm.com/CorporateBusinessSolution/Services.aspx?MethodName=DownloadReport&jobid="+appid);
        // Create request for android download manager
        DownloadManager downloadManager = (DownloadManager)getContext().getSystemService(Context.DOWNLOAD_SERVICE);
        DownloadManager.Request request = new DownloadManager.Request(uri);

        request.setTitle(name1);

        //Setting description of request
        request.setDescription("Android Data download using DownloadManager.");

        request.allowScanningByMediaScanner();
        //  request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
        request.setDestinationInExternalPublicDir( Environment.DIRECTORY_DOWNLOADS,name1);
        request.setMimeType("application/pdf");
        //Enqueue download and save into referenceId
        downloadManager.enqueue(request);
        Toast.makeText(getContext(),"Download Started",Toast.LENGTH_SHORT).show();
        IntentFilter filter = new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE);

        getContext().registerReceiver(downloadReceiver1, filter);

    }

    private BroadcastReceiver downloadReceiver1 = new BroadcastReceiver() {

        @RequiresApi(api = Build.VERSION_CODES.M)
        @Override
        public void onReceive(Context context, Intent intent) {
            String split[]=name1.split("#");

            if (DownloadManager.ACTION_DOWNLOAD_COMPLETE.equals(intent.getAction())) {
                Toast.makeText(getContext(),"downloaded",Toast.LENGTH_SHORT).show();
                notification(name1,0);
                alert(name1);
                getContext().unregisterReceiver(downloadReceiver1);
            }

        }
    };
    private void alert(String value) {
        AlertDialog alertDialog = new AlertDialog.Builder(getContext()).create();
        alertDialog.setTitle("");
        alertDialog.setMessage("Do you want to open "+value);
        alertDialog.setButton(AlertDialog.BUTTON_NEGATIVE, "No",
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
        alertDialog.setButton(AlertDialog.BUTTON_POSITIVE, "Yes",
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        openfile(value);
                    }
                });
        alertDialog.show();
    }
    public  void openfile(String name){
        // File d = new File(Environment.getExternalStorageDirectory().getAbsolutePath()+name1);
        File d = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);  // -> filename = maven.pdf
        //  File d=new File(getContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), name);
        File pdfFile  = new File(d, name);
        // Toast.makeText(getContext(),name,Toast.LENGTH_SHORT).show();

        // Uri path = Uri.fromFile(pdfFile);
        Uri path = FileProvider.getUriForFile(getContext(), BuildConfig.APPLICATION_ID + ".fileprovider", pdfFile);
        Intent pdfIntent = new Intent(Intent.ACTION_VIEW);
        pdfIntent.setDataAndType(path, "application/pdf");
        pdfIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        pdfIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

        try {
            startActivity(pdfIntent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(getActivity(), "No Application available to view PDF", Toast.LENGTH_SHORT).show();
        }
      /* if(pdfFile.exists()) {
           this.startActivity(intent);
        }else{
           Toast.makeText(getContext(),"Not available",Toast.LENGTH_SHORT).show();
       }*/

    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    public void notification(String name6, int id){
        int notifyID = 1;
        String CHANNEL_ID = "my_channel_01";// The id of the channel.
        CharSequence name = "Hello";// The user-visible name of the channel.
        int importance = NotificationManager.IMPORTANCE_HIGH;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            mChannel = new NotificationChannel(CHANNEL_ID, name, importance);
        }
        Intent intent1 = new Intent();
        intent1.setAction(Intent.ACTION_VIEW);
        File d = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);  // -> filename = maven.pdf
        File file = new File(d, name6);
        Uri path = FileProvider.getUriForFile(getContext(), BuildConfig.APPLICATION_ID + ".fileprovider", file);

        // File file = new File("copierpdf1"; // set your audio path
        intent1.setDataAndType(path, "application/pdf");
        Intent i = new Intent(DownloadManager.ACTION_VIEW_DOWNLOADS);
        // startActivity;

        PendingIntent pIntent = PendingIntent.getActivity(getContext(), id, i, 0);

        android.app.Notification noti = new NotificationCompat.Builder(getContext())
                .setContentTitle("Download completed")
                        .setContentText(name6)
                        .setSmallIcon(R.drawable.ic_action_add)
                        .setChannelId(CHANNEL_ID)
                        .setContentIntent(pIntent).build();


        noti.flags |= Notification.FLAG_AUTO_CANCEL;

        NotificationManager notificationManager = (NotificationManager) getContext().getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            notificationManager.createNotificationChannel(mChannel);
        }
        notificationManager.notify(id, noti);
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

    @Override
    public void onRefresh() {
        getJobs();

    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    public  boolean isStoragePermissionGranted() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (getContext().checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED) {
                //Log.v(TAG,"Permission is granted";
                return true;
            } else {

                // Log.v(TAG,"Permission is revoked";
                ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
                return false;
            }
        }
        else { //permission is automatically granted on sdk<23 upon installation
            //  Log.v(TAG,"Permission is granted";
            return true;
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if(grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
            Toast.makeText(getContext(), "Permission Granted", Toast.LENGTH_SHORT).show();
            //  Log.v(TAG,"Permission: "+permissions[0]+ "was "+grantResults[0]);
            //resume tasks needing this permission
        }
    }
}
