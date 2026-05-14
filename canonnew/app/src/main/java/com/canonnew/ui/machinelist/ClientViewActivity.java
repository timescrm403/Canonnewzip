package com.canonnew.ui.machinelist;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.ChooseDesignationActivity;
import com.canonnew.Map.Api;
import com.canonnew.Map.Client;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.JobList;
import com.canonnew.model.Jobstatuscheck;
import com.canonnew.model.MachineList;
import com.canonnew.model.NoOfMachines;
import com.canonnew.ui.RegistrationActivity;
import com.canonnew.ui.createjob.CreateJobActivity;
import com.canonnew.ui.jobdetails.JobDetailsActivity;
import com.canonnew.ui.joblist.adapter.JobListAdapter;
import com.canonnew.ui.machinelist.adapter.CustomerListAdapter;
import com.canonnew.ui.machinelist.adapter.MachineListAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;
import com.facebook.shimmer.ShimmerFrameLayout;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class ClientViewActivity extends AppCompatActivity implements View.OnClickListener {

    private RecyclerView recyclerView,recyclerView1,recyclerView2;
    private CustomerListAdapter customerListAdapter;
    private NoOfMachines noOfMachines;
    private TextView lblNoMachines,createJob;
    public  ArrayList<NoOfMachines.CustomerInfo> customerList1=new ArrayList<NoOfMachines.CustomerInfo>();
    private RegistrationActivity registrationActivity;
    private Retrofit mClient;
    private API mAPI;
    private String nm,mob;
    private MachineListAdapter adapter;
    public  ArrayList<MachineList.MachineInfo> machineList=new ArrayList<MachineList.MachineInfo>();
    private Animation animation;
    private LinearLayoutManager manager;
    private JobListAdapter adapter1;
    private CoordinatorLayout coordinatorLayout;
    Snackbar snackbar;
    private FloatingActionButton btnAddJob;
    private ShimmerFrameLayout mShimmerViewContainer,mShimmerViewContainer1;
    private NestedScrollView scroll;
    public ArrayList< JobList.JobInfo> jobList=new ArrayList<JobList.JobInfo>();
    //JobList jobList=new JobList();

    LinearLayout layoutBottomSheet;

    BottomSheetBehavior sheetBehavior;
    private ImageView logoutButton;
    private Button bottomLogoutButton;

    String machineid;

    Retrofit mClient1;
    Api mApi;
    boolean status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client_view);

        //Bundle bundle=getIntent().getExtras();
        // nm=bundle.getString("name");
        // mob=bundle.getString("mobile");
        nm=AppPreferences.getStringValue(ClientViewActivity.this, PreferenceKeys.clientName);
        mob=AppPreferences.getStringValue(ClientViewActivity.this, PreferenceKeys.clientMobile);
        init();

    }


    private void init() {

        coordinatorLayout = (CoordinatorLayout) findViewById(R.id.coordinatorLayout);

        mClient = RestAdapter.getInstance().getRetrofit();
        mAPI = mClient.create(API.class);
        lblNoMachines = findViewById(R.id.lblNoMachines);
        createJob = findViewById(R.id.create_job);
        createJob.setOnClickListener(this);

        recyclerView = findViewById(R.id.recyclerView);
        manager = new LinearLayoutManager(this);
        manager.setOrientation(LinearLayoutManager.HORIZONTAL);
        recyclerView.setLayoutManager(manager);
        recyclerView.setNestedScrollingEnabled(false);

        recyclerView1 = findViewById(R.id.recyclerView1);
        manager = new LinearLayoutManager(this);
        manager.setOrientation(LinearLayoutManager.HORIZONTAL);
        recyclerView1.setLayoutManager(manager);
        recyclerView1.setNestedScrollingEnabled(false);
        adapter = new MachineListAdapter(this, machineList, this);
        recyclerView1.setAdapter(adapter);

        recyclerView2 = findViewById(R.id.recyclerView2);
        manager = new LinearLayoutManager(this);
        recyclerView2.setLayoutManager(manager);
        recyclerView2.setNestedScrollingEnabled(false);
        adapter1 = new JobListAdapter(this, jobList, this);
        recyclerView2.setAdapter(adapter1);

        // recyclerView.setAnimation(animation);

        // btnAddJob = findViewById(R.id.btnAddJob);
        //btnAddJob.setVisibility(View.GONE);
        //btnAddJob.setOnClickListener(this);

        mShimmerViewContainer = findViewById(R.id.shimmer_view_container);
        // mShimmerViewContainer.startShimmerAnimation();
        mShimmerViewContainer1 = findViewById(R.id.shimmer_view_container1);

        layoutBottomSheet=findViewById(R.id.bottom_sheet);

        sheetBehavior = BottomSheetBehavior.from(layoutBottomSheet);

        scroll=findViewById(R.id.scroll_view);
        logoutButton=findViewById(R.id.logout_btn);
        logoutButton.setOnClickListener(this);

        //  bottomLogoutButton

        bottomLogoutButton = (Button) layoutBottomSheet.findViewById(R.id.logout_bottom_button);
        bottomLogoutButton.setOnClickListener(this);


        sheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() {
            @Override
            public void onStateChanged(@NonNull View bottomSheet, int newState) {
                switch (newState) {
                    case BottomSheetBehavior.STATE_HIDDEN:
                        break;
                    case BottomSheetBehavior.STATE_EXPANDED: {
                        //  btnBottomSheet.setText("Close Sheet");
                    }
                    break;
                    case BottomSheetBehavior.STATE_COLLAPSED: {
                        //  btnBottomSheet.setText("Expand Sheet");
                    }
                    break;
                    case BottomSheetBehavior.STATE_DRAGGING:
                        break;
                    case BottomSheetBehavior.STATE_SETTLING:
                        break;
                }
            }

            @Override
            public void onSlide(@NonNull View bottomSheet, float slideOffset) {

            }
        });

        getList();

    }

    /*Client*/

    private void getList() {
        if (Helper.isConnected(this)) {
            try {
                showLoadingDialog(this);
                //mShimmerViewContainer.setVisibility(View.VISIBLE);
                //mShimmerViewContainer.startShimmerAnimation();
                mAPI.registerClient("InsertCustomer", nm, mob).enqueue(new Callback<NoOfMachines>() {
                    @Override
                    public void onResponse(Call<NoOfMachines> call, Response<NoOfMachines> response) {
                        try {
                            hideLoading();
                            // mShimmerViewContainer.setVisibility(View.VISIBLE);
                            // mShimmerViewContainer.stopShimmerAnimation();
                            customerList1.addAll(response.body().getCustomerInfo());
                            /*Intent intent = new Intent(ChooseCustomer.this, ChooseCustomer.class);

                        startActivity(intent);
                        finish();*/
                            setadapter();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void onFailure(Call<NoOfMachines> call, Throwable t) {
                        hideLoading();
                        //  mShimmerViewContainer.setVisibility(View.VISIBLE);
                        // mShimmerViewContainer.stopShimmerAnimation();
                        // Helper.showAlert(ClientViewActivity.this, "Data could not be fetched.Try again");
                        snackbar("Data could not be fetched.Try again");

                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }else{
            //Helper.showAlert(this, "Internet is not connected");
            snackbar("Internet is not connected");
        }
    }

    private void setadapter() {
        customerListAdapter = new CustomerListAdapter(this,customerList1,  this);
        recyclerView.setAdapter(customerListAdapter);
    }

    /*Machine List*/

    private void getMachines(String customerId) {
        try {
            if (Helper.isConnected(this)) {
                API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                machineList.clear();
                recyclerView1.setVisibility(View.GONE);
                //   showLoadingDialog(this);
                mShimmerViewContainer.setVisibility(View.VISIBLE);
                mShimmerViewContainer.startShimmerAnimation();
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

                Call<MachineList> call = api.getMachines("GetCustomerMachineList", customerId,id);
                call.enqueue(new Callback<MachineList>() {

                    @Override
                    public void onResponse(Call<MachineList> call, Response<MachineList> response) {
                        if (response != null) {
                            machineList.addAll(response.body().MachineInfo);
                            setadapter1();
                            recyclerView1.setVisibility(View.VISIBLE);
                            mShimmerViewContainer.setVisibility(View.GONE);
                            mShimmerViewContainer.stopShimmerAnimation();

                        }
                        recyclerView1.setVisibility(View.VISIBLE);
                        mShimmerViewContainer.setVisibility(View.GONE);
                        mShimmerViewContainer.stopShimmerAnimation();

                        // hideLoading();
                    }



                    @Override
                    public void onFailure(Call<MachineList> call, Throwable t) {
                        // hideLoading();
                        mShimmerViewContainer.setVisibility(View.GONE);
                        mShimmerViewContainer.stopShimmerAnimation();
                        //Helper.showAlert(ClientViewActivity.this, "Could not able to fetch machine list");
                        snackbar("Could not able to fetch machine list");
                    }
                });
            }else{
                //  Helper.showAlert(this, "Internet is not connected");
                snackbar("Internet is not connected");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setadapter1() {

        adapter.notifyDataSetChanged();

        scroll.post(new Runnable() {
            @Override
            public void run() {
                scroll.fullScroll(View.FOCUS_DOWN);
            }
        });

    }

    /*Job Details*/

    private void getJobs(String machineId) {

        if (Helper.isConnected(this)) {
            // showLoadingDialog(this);
            jobList.clear();
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            Call<JobList> call = api.getJobs("GetJobs", machineId,id);
            call.enqueue(new Callback<JobList>() {
                @Override
                public void onResponse(Call<JobList> call, Response<JobList> response) {
                    try {
                        if (response != null) {
                            jobList.addAll(response.body().JobInfo);
                            //adapter.refreshItem(jobList.JobInfo);
                            setadapter2();
                            mShimmerViewContainer1.setVisibility(View.GONE);
                            mShimmerViewContainer1.stopShimmerAnimation();
                            createJob.setVisibility(View.VISIBLE);

                        }
                        mShimmerViewContainer1.setVisibility(View.GONE);
                        mShimmerViewContainer1.stopShimmerAnimation();
                        createJob.setVisibility(View.VISIBLE);
                        //  hideLoading();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(Call<JobList> call, Throwable t) {
                    //  hideLoading();
                    createJob.setVisibility(View.VISIBLE);
                    mShimmerViewContainer1.setVisibility(View.GONE);
                    mShimmerViewContainer1.stopShimmerAnimation();
                    scroll.post(new Runnable() {
                        @Override
                        public void run() {
                            scroll.smoothScrollTo(5, -1000);
                            // scroll.smoothScrollBy(5, 500);
                            // scroll.fullScroll(View.FOCUSABLE);
                        }
                    });
                    // Helper.showAlert(ClientViewActivity.this, "There are No Jobs Listed for this machine");
                    snackbar("There are No Jobs Listed for this machine");
                }
            });
        }else{
            //Helper.showAlert(this, "Internet is not connected");
            snackbar("Internet is not connected");
        }
    }

    private void setadapter2( ) {
        adapter1.notifyDataSetChanged();

    }

    public void onBackPressed() {
        showAlert();
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.cardView12:
                clearAdapter();
                if (customerList1 != null) {
                    NoOfMachines.CustomerInfo machineInfo = (NoOfMachines.CustomerInfo) view.getTag();
                    String customerid=machineInfo.getCustomerId();
                    String customernm=machineInfo.getCustomerName();
                    // AppPreferences.setStringValue(ClientViewActivity.this, PreferenceKeys.keyCustomerId, customerid);
                    // AppPreferences.setStringValue(ClientViewActivity.this, PreferenceKeys.keyIsClientName, customernm);
                    getMachines(customerid);
                }
                break;

            case R.id.cardView1:
                mShimmerViewContainer1.setVisibility(View.VISIBLE);
                mShimmerViewContainer1.startShimmerAnimation();

                scroll.post(new Runnable() {
                    @Override
                    public void run() {
                        scroll.smoothScrollTo(5, 1000);
                        // scroll.smoothScrollBy(5, 500);
                        // scroll.fullScroll(View.FOCUSABLE);
                    }
                });

                if (machineList != null) {
                    MachineList.MachineInfo machineInfo = (MachineList.MachineInfo) view.getTag();
                    machineid=machineInfo.MachineId;
                    getJobs(machineid);
                }
                break;


            case R.id.create_job:
                //snackbar();
               /* Intent intent1 = new Intent(this, CreateJobActivity.class);
                //intent.putParcelableArrayListExtra("machines", getIntent().getParcelableArrayListExtra("machines"));
                intent1.putExtra("machine_id", machineid);
                startActivityForResult(intent1, 123);
                //overridePendingTransition(R.anim.goup,R.anim.godown);*/
                check();
                break;

            case R.id.logout_btn:

                if (sheetBehavior.getState() != BottomSheetBehavior.STATE_EXPANDED) {
                    sheetBehavior.setState(BottomSheetBehavior.STATE_EXPANDED);
                    //  btnBottomSheet.setText("Close sheet");
                } else {
                    sheetBehavior.setState(BottomSheetBehavior.STATE_COLLAPSED);
                    // btnBottomSheet.setText("Expand sheet");
                }
                break;

            case R.id.logout_bottom_button:
                // Toast.makeText(getApplicationContext(),"Hii ",Toast.LENGTH_LONG).show();
                Intent intent = new Intent(this, ChooseDesignationActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                AppPreferences.clearPreferences(this);
                startActivity(intent);
                break;
            case R.id.btnViewDetails:
                // JobListTech.Jobs jobs1 = (JobListTech.Jobs) view.getTag();
                JobList.JobInfo jobs = (JobList.JobInfo) view.getTag();

                Intent intent2 = new Intent(getApplicationContext(), JobDetailsActivity.class);
                intent2.putExtra("jobid", jobs.JobId);
                startActivity(intent2);
                overridePendingTransition(R.anim.goup,R.anim.godown);
                break;


            default:
                break;
        }
    }

    private void check() {
        //Toast.makeText(getApplicationContext(), machineid, Toast.LENGTH_SHORT).show();

        if (Helper.isConnected(this)) {
            mClient1= Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mApi.check1("GetJobStatus", machineid,id ).enqueue( new Callback<Jobstatuscheck>(){
                @Override
                public void onResponse(Call<Jobstatuscheck> call, Response<Jobstatuscheck> response) {
                    //Toast.makeText(getApplicationContext(), machineid, Toast.LENGTH_SHORT).show();
                    // check1 = response.body().getInfo().toString();
                    status=response.body().getInfo();
                    if(status==false) {
                        Intent intent1 = new Intent(getApplicationContext(), CreateJobActivity.class);
                        intent1.putExtra("machine_id", machineid);
                        startActivityForResult(intent1, 123);
                    }else if(status==true){
                        Toast.makeText(ClientViewActivity.this, "Job Inprocess", Toast.LENGTH_LONG).show();
                    }
                    else {
                        // Toast.makeText(ClientViewActivity.this, "Job Inprocess", Toast.LENGTH_LONG).show();
                    }

                }
                @Override
                public void onFailure(Call<Jobstatuscheck> call, Throwable t) {
                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void clearAdapter(){
        machineList.clear();
        adapter.notifyDataSetChanged();
        jobList.clear();
        adapter1.notifyDataSetChanged();
        createJob.setVisibility(View.GONE);

    }

    private void showAlert() {
        DialogInterface.OnClickListener dialogClickListener = new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                switch (which) {
                    case DialogInterface.BUTTON_POSITIVE:
                        //Yes button clicked
                        //openHomeFrag();
                        finish();
                        break;
                    case DialogInterface.BUTTON_NEGATIVE:
                        //No button clicked
                        break;
                }
            }
        };
        AlertDialog.Builder builder = new AlertDialog.Builder(ClientViewActivity.this);
        builder.setMessage("Do you want to exit application?").setPositiveButton("Yes", dialogClickListener).setIcon(R.drawable.canon1logo).setTitle("Corporate Business Solution")
                .setNegativeButton("No", dialogClickListener).show();
    }

    private void snackbar(String message){

        snackbar = Snackbar.make(coordinatorLayout, ""+message, Snackbar.LENGTH_LONG);
        View sbView = snackbar.getView();
        sbView.setBackgroundColor(ContextCompat.getColor(getApplicationContext(), R.color.white));
        TextView tv = (TextView) sbView.findViewById(com.google.android.material.R.id.snackbar_text);
        tv.setTextColor(Color.RED);

        snackbar.show();

    }

    /*View view = findViewById(R.id.main_layout_id);
                String message = "Snackbar message";
                int duration = Snackbar.LENGTH_SHORT;

                showSnackbar(view, message, duration);*/

    public void showSnackbar(View view, String message, int duration) {
        // Create snackbar
        snackbar = Snackbar.make(view, message, duration);

        // Set an action on it, and a handler
        snackbar.setAction("DISMISS", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                snackbar.dismiss();
            }
        });

        snackbar.show();
    }

    @Override
    public void onResume() {
        super.onResume();
        //mShimmerViewContainer.startShimmerAnimation();
    }

    @Override
    public void onPause() {
        mShimmerViewContainer.stopShimmerAnimation();
        super.onPause();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 123) {
            try {
                if (resultCode == Activity.RESULT_OK){

                    getJobs(machineid);
                    //
                    //  Toast.makeText(getApplicationContext(),machineid,Toast.LENGTH_LONG).show();
                }
                if (resultCode == Activity.RESULT_CANCELED) {
                    Toast.makeText(ClientViewActivity.this, "cancelled", Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }
}