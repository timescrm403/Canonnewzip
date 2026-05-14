package com.canonnew.ui.admin.joblist;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.canonnew.BuildConfig;
import com.canonnew.LocationUpdatesService;
import com.canonnew.MainActivity;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.ui.joblist.GPSTracker;
import com.canonnew.ui.joblist.TechnicianJobHomeActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tabs.TabLayout;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AlertDialog;

import android.preference.PreferenceManager;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.ChooseDesignationActivity;
import com.canonnew.Map.AdminAddCustomer;
import com.canonnew.Map.AdminDashboardTechList;
import com.canonnew.Map.ServiceDashboard;
import com.canonnew.Map.SuperAdminService;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.CustomerData;
import com.canonnew.model.MachineList;
import com.canonnew.ui.BaseAppcompatActivty;
import com.canonnew.ui.RegistrationActivity;
import com.canonnew.ui.admin.AdmSelectClientCreateJobActivity;
import com.canonnew.ui.admin.AdminCreateJobActivity;
import com.canonnew.ui.admin.SuperAdminHomeActivity;
import com.canonnew.ui.joblist.ExpenseActivity;
import com.canonnew.ui.joblist.adapter.JobFragmentAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static com.canonnew.ui.joblist.MapsActivity.MY_PERMISSIONS_REQUEST_LOCATION;

/**
 * Created by satheeshkumar on 18/01/18.
 * Copyright Indyzen Inc, 2018
 */

public class AdminJobHomeActivity extends BaseAppcompatActivty implements View.OnClickListener, OnImageClickListener {

    private TextView logout,Expense,Map,Inspect,Dashboard,welcome,addcustomer,tdashboard,availablestock;
    private ImageView doback,dofront;
    LinearLayout Normal,Getbuttons;
    private TextView techname;
    private ViewPager viewpager;
    private JobFragmentAdapter adapter;
    private TabLayout tabs;
    private FloatingActionButton fabAdd;
    String[] customerName;
    CustomerData customers;
    String ClientId;
    public FragmentManager fm;
    public PlayersFragment p;
    boolean nextactivity=false;
    Geocoder geocoder;
    List<Address> addresses;

    GPSTracker gps;
    double latitude1,longitude2=0.00;
    String latitude,longitude;
    private static final String TAG = AdminJobHomeActivity.class.getSimpleName();


    // Used in checking for runtime permissions.
    private static final int REQUEST_PERMISSIONS_REQUEST_CODE = 34;

    // The BroadcastReceiver used to listen from broadcasts from the service.
    private AdminJobHomeActivity.MyReceiver myReceiver;

    // A reference to the service used to get location updates.
    private LocationUpdatesService mService = null;

    // Tracks the bound state of the service.
    private boolean mBound = false;

    private final ServiceConnection mServiceConnection = new ServiceConnection() {

        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            LocationUpdatesService.LocalBinder binder = (LocationUpdatesService.LocalBinder) service;
            mService = binder.getService();
            mBound = true;
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            mService = null;
            mBound = false;
        }
    };

    @SuppressLint("RestrictedApi")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_job_list);
        myReceiver = new MyReceiver();
       //getSupportActionBar().setTitle("TimesPartnerServices-ADMIN");
       //getSupportActionBar().setSubtitle(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName));
        viewpager = findViewById(R.id.viewpager);
        techname = findViewById(R.id.techname);
        if(AppPreferences.getStringValue(getApplicationContext(),PreferenceKeys.keyisDesgination).trim().equalsIgnoreCase("")){
            techname.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName).toString());

        }else {
            techname.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName).toString()+"-"+AppPreferences.getStringValue(this, PreferenceKeys.keyisDesgination).toString());

        }
        fabAdd = findViewById(R.id.fabAdd);
        tabs = findViewById(R.id.tabs);
        welcome = findViewById(R.id.welcome);
       // nextactivity=getIntent().getExtras().getBoolean("next");
        fabAdd.setOnClickListener(this);
        fabAdd.setVisibility(View.VISIBLE);
        Dashboard = findViewById(R.id.dashboard1);
        Dashboard.setOnClickListener(this);
        tdashboard = findViewById(R.id.tdashboard);
        tdashboard.setOnClickListener(this);
        availablestock = findViewById(R.id.availablestock);
        availablestock.setOnClickListener(this);
        setPagerAdapter();
        init();
    }

    private void init() {
        addcustomer = findViewById(R.id.addcustomer);
        addcustomer.setOnClickListener(this);
        logout = findViewById(R.id.logout);
        logout.setOnClickListener(this);
        Expense = findViewById(R.id.expense);
        Expense.setOnClickListener(this);
        Map = findViewById(R.id.map);
        Map.setOnClickListener(this);
        Inspect = findViewById(R.id.inspect);
        Inspect.setOnClickListener(this);
        doback = findViewById(R.id.doback);
        doback.setOnClickListener(this);
        dofront = findViewById(R.id.dofront);
        dofront.setOnClickListener(this);
        Normal = findViewById(R.id.normal);
        Normal.setOnClickListener(this);
        Getbuttons = findViewById(R.id.getbuttons);
        Getbuttons.setOnClickListener(this);
    String hi=    welcome.getText().toString();
        //                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     Toast.makeText(getApplicationContext(), hi, Toast.LENGTH_LONG).show();

    }

    private void setPagerAdapter(){

        adapter = new JobFragmentAdapter(getSupportFragmentManager());
        adapter.addFragment(new AdminRequestFragment(), "Request List");
        adapter.addFragment(new AdminOpenFragment(), "open");
        adapter.addFragment(new AdminJobActivity(), "Allocate");
        adapter.addFragment(new AdminJobInProgressFragment(), "InProgress");
        adapter.addFragment(new AdminJobEstimateFragment(), "Repair Letter");
        adapter.addFragment(new AdminClosedJobFragment(), "Completed");
        //int limit = (adapter.getCount() > 1 ? adapter.getCount() - 1 : 1);
        //viewpager.setOffscreenPageLimit(limit);
        viewpager.setAdapter(adapter);
        tabs.setupWithViewPager(viewpager);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()){
            case R.id.menuLogout:
              //  Toast.makeText(getApplicationContext(), "Logout", Toast.LENGTH_LONG).show();
               Intent intent = new Intent(this, RegistrationActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
               AppPreferences.clearPreferences(this);
                startActivity(intent);
                break;
            case R.id.menuRefresh:
                if (listener != null) {
                    listener.onRefreshClicked();
                }
                break;
            case R.id.menuviewemap:
               // AdminEmployeeViewActvity.class
                Intent intent1 = new Intent(this, SuperAdminService.class);
                startActivity(intent1);
                break;

            case R.id.menuExpense:
               // Toast.makeText(getApplicationContext(), "Expense", Toast.LENGTH_LONG).show();
                Intent intent2 = new Intent(this, ExpenseActivity.class);
                startActivity(intent2);
                break;

            case R.id.menuViewTechnician:
                //Toast.makeText(getApplicationContext(), "View Technician", Toast.LENGTH_LONG).show();
                Intent intent3 = new Intent(this, SuperAdminHomeActivity.class);
                startActivity(intent3);
                break;

            default:
                break;

        }
        return super.onOptionsItemSelected(item);
    }

    private RefreshClickListener listener;

    public void setOnRefreshlClickListener(RefreshClickListener listener){
        this.listener = listener;
    }
    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.logout:
                gps = new GPSTracker(AdminJobHomeActivity.this);
                if(checkLocationPermission()) {
                    if (gps.canGetLocation()) {
                        latitude1 = gps.getLatitude();
                        longitude2 = gps.getLongitude();
                        Update();


                        // \n is for new line
                        //  Toast.makeText(getApplicationContext(), "Your Location is - \nLat: " + latitude + "\nLong: " + longitude, Toast.LENGTH_LONG).show();
                        // Log.e("hi", String.valueOf(latitude));
                        //  Log.e("hi1", String.valueOf(longitude));
                    } else {

                        showSettingsAlert();
                    }
                }
                /*Intent intent = new Intent(this, ChooseDesignationActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                AppPreferences.clearPreferences(this);
                startActivity(intent);*/
                break;
            case R.id.doback:
                Normal.setVisibility(View.GONE);
                Getbuttons.setVisibility(View.VISIBLE);
                // Getbuttons.setAnimation(move1);
                break;
            case R.id.dofront:
                Getbuttons.setVisibility(View.GONE);
                Normal.setVisibility(View.VISIBLE);
                break;
            case R.id.expense:
                nextactivity=true;
                Intent intent1=new Intent(AdminJobHomeActivity.this,ExpenseActivity.class);
                startActivity(intent1);
                break;
            case R.id.map:
                nextactivity=true;
                Intent intent2 = new Intent(this, SuperAdminService.class);
                intent2.putExtra("Value","Map");
                startActivity(intent2);
                break;
            case R.id.availablestock:
                nextactivity=true;
                Intent intent12 = new Intent(this, SuperAdminService.class);
                intent12.putExtra("Value","Stock");
                startActivity(intent12);
                break;
            case R.id.dashboard1:
                nextactivity=true;
                Intent intent6 = new Intent(this, ServiceDashboard.class);

                startActivity(intent6);
                break;
            case R.id.tdashboard:
                nextactivity=true;
                Intent intent10 = new Intent(this, AdminDashboardTechList.class);

                startActivity(intent10);
                break;
            case R.id.inspect:
                nextactivity=true;
                Intent intent3 = new Intent(this, SuperAdminHomeActivity.class);
                startActivity(intent3);
                break;
            case R.id.addcustomer:
                nextactivity=true;
                Intent intent7 = new Intent(this, AdminAddCustomer.class);
                startActivity(intent7);
                break;
            case R.id.fabAdd:
                nextactivity=true;
                Intent intent4 = new Intent(AdminJobHomeActivity.this, AdmSelectClientCreateJobActivity.class);
                startActivityForResult(intent4,123);
               // startActivity(intent4);
                break;
            default: break;
        }

    }

    //String[] customerName;
    String[] customerId;
    String selectedCustomerID;

    String[] machineName;
    String[] machineId;
    String selectedMachineID;

    public void showSettingsAlert(){

        android.app.AlertDialog.Builder alertDialog = new android.app.AlertDialog.Builder(AdminJobHomeActivity.this);
        // Setting Dialog Title
        alertDialog.setTitle("GPS is settings");
        // Setting Dialog Message
        alertDialog.setMessage("GPS is not enabled. Do you want to go to settings menu?");
        // On pressing Settings button
        alertDialog.setPositiveButton("Settings", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog,int which) {
                nextactivity=true;
                Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                AdminJobHomeActivity.this.startActivity(intent);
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

    private void getMachines(String customerId){
        showLoadingDialog(this);
        API api = RestAdapter.getInstance().getRetrofit().create(API.class);
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        Call<MachineList> call = api.getMachines("GetCustomerMachineList", customerId,id);
        call.enqueue(new Callback<MachineList>() {
            @Override
            public void onResponse(Call<MachineList> call, Response<MachineList> response) {
                if (response.body() != null) {
                    MachineList machines = response.body();
                    try {
                        if (machines.MachineInfo!= null && machines.MachineInfo.size()>0){
                            machineName = new String[machines.MachineInfo.size()];
                            machineId = new String[machines.MachineInfo.size()];

                            for (int i=0; i<machines.MachineInfo.size(); i++){
                                machineName[i] = machines.MachineInfo.get(i).MachineInfo;
                                machineId[i] = machines.MachineInfo.get(i).MachineId;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    AlertDialog.Builder builder = new AlertDialog.Builder(AdminJobHomeActivity.this,  R.style.AppTheme_Dialog_Dark);
                    builder.setTitle("Choose Machines");
                    builder.setSingleChoiceItems(machineName, 0, null)
                            .setPositiveButton("Create Job", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int whichButton) {
                                    dialog.dismiss();
                                    int selectedPosition = ((AlertDialog)dialog).getListView().getCheckedItemPosition();
                                    String MachineID = machines.MachineInfo.get(selectedPosition).MachineId;
                                    // Do something useful withe the position of the selected radio button
                                    Intent intent = new Intent(AdminJobHomeActivity.this, AdminCreateJobActivity.class);
                                    intent.putParcelableArrayListExtra("machines", (ArrayList<? extends Parcelable>) machines.MachineInfo);
                                    intent.putExtra("customerID", customerId);
                                    intent.putExtra("MachineID", MachineID);
                                    startActivity(intent);
                                    dialog.cancel();
                                }
                            });
                    builder.setNegativeButton("Cancel",new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int whichButton) {
                            dialog.cancel();
                        }
                    }).show();



                 /*   builder.setSingleChoiceItems(machineName, 0, (dialogInterface, i) -> selectedMachineID = machineId[i]);
                    builder.setPositiveButton("Create Job", (dialogInterface, i) -> {

                        Intent intent = new Intent(AdminJobHomeActivity.this, AdminCreateJobActivity.class);
                        intent.putParcelableArrayListExtra("machines", (ArrayList<? extends Parcelable>) machines.MachineInfo);
                        intent.putExtra("customerID", customerId);
                        startActivity(intent);

                        dialogInterface.cancel();
                    });*/


                }
                hideLoading();
            }

            @Override
            public void onFailure(Call<MachineList> call, Throwable t) {
                hideLoading();
                Toast.makeText(AdminJobHomeActivity.this, "Could not able to fetch machine list, please try after some time.", Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onImageClick(String imageData, String imageCode) {

    }

    @Override
    public void onSumClick(int totalPrice) {

    }

    @Override
    public void onSumDoubleClick(double totalprice) {

    }

    @Override
    public void onNextActivity(boolean onnextactivity) {
           nextactivity=onnextactivity;
    }

    public interface RefreshClickListener {
        void onRefreshClicked();
    }

    public void showProgress(){
        showLoadingDialog(this);
    }

    public void hideProgress(){
        hideLoading();
    }

    @SuppressLint("ValidFragment")
    public class PlayersFragment extends DialogFragment {

        Button btn;
        ListView lv;
        SearchView sv;
        ArrayAdapter<String> adapter;
        String[] players={"Lionel Messi","Christiano Ronaldo","Neymar","Gareth Bale"};


        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            // TODO Auto-generated method stub
            View rootView=inflater.inflate(R.layout.clientlistview, null);

            //SET TITLE DIALOG TITLE
            getDialog().setTitle("Best Players In The World");

            //BUTTON,LISTVIEW,SEARCHVIEW INITIALIZATIONS
            lv=(ListView) rootView.findViewById(R.id.listView1);
            sv=(SearchView) rootView.findViewById(R.id.searchView1);
            btn=(Button) rootView.findViewById(R.id.dismiss);

            //CREATE AND SET ADAPTER TO LISTVIEW
            adapter=new ArrayAdapter<String>(getActivity(), android.R.layout.simple_list_item_1,customerName);
            lv.setAdapter(adapter);

            lv.setOnItemClickListener(new AdapterView.OnItemClickListener()
            {
                @Override
                public void onItemClick(AdapterView<?> adapter, View v, int position,
                                        long arg3)
                {
                    String value = (String)adapter.getItemAtPosition(position);
                   // dismiss();
                    alert(value);

                    // assuming string and if you want to get the value on click of list item
                    // do what you intend to do on click of listview row
                   // Toast.makeText(getApplicationContext(),"Our word : "+value,Toast.LENGTH_SHORT).show();
                }
            });

            //SEARCH
            sv.setQueryHint("Select Client..");
            sv.setOnQueryTextListener(new SearchView.OnQueryTextListener() {

                @Override
                public boolean onQueryTextSubmit(String txt) {
                    // TODO Auto-generated method stub
                   // Toast.makeText(getApplicationContext(),"Our word : "+txt,Toast.LENGTH_SHORT).show();
                    return false;
                }

                @Override
                public boolean onQueryTextChange(String txt) {
                    // TODO Auto-generated method stub

                    adapter.getFilter().filter(txt);
                   // String name= adapter.getFilter().toString();
                   // Toast.makeText(getApplicationContext(),"Our word : "+name,Toast.LENGTH_SHORT).show();
                    return false;
                }
            });



            //BUTTON
            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View arg0) {
                    // TODO Auto-generated method stub
                    dismiss();
                }
            });
            return rootView;
        }

    }

    private void alert(String value) {
        android.app.AlertDialog.Builder builder;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            builder = new android.app.AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert);
        } else {
            builder = new android.app.AlertDialog.Builder(this);
        }
        builder.setTitle("Do you want to create new job for "+value)
                .setPositiveButton(android.R.string.yes, (dialog, which) -> {
                    // continue with delete
                    //uploaddata();
                    p.dismiss();
                    passdata(value);


                })
                .setNegativeButton(android.R.string.no, (dialog, which) -> {
                    // do nothing
                })
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }

    private void passdata(String value) {
            for (int i = 0; i < customers.CustomerInfo.size();i++) {
                if ( customers.CustomerInfo.get(i).CustomerName.equals(value)) {
                    // Toast.makeText(this, ""+clientLists.get(0).getMachineDetails().get(i).getQuotationId(), Toast.LENGTH_LONG).show();
                    ClientId = customers.CustomerInfo.get(i).CustomerId;
                }

            }
        getMachines(ClientId);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            switch (requestCode) {
                case 123:
                    finish();
                    startActivity(getIntent());

                    break;
                default:
                    break;
            }
        }

    }
    public void onBackPressed() {
        nextactivity=true;
        setResult(Activity.RESULT_CANCELED);
        finish();
    }
    @Override
    protected void onStart() {
        super.onStart();


        if (!checkPermissions()) {
            requestPermissions();
        } else {
            try {
                mService.requestLocationUpdates();

            }
            catch(Exception e) {
                //  Block of code to handle errors
            }

        }





        // Bind to the service. If the service is in foreground mode, this signals to the service
        // that since this activity is in the foreground, the service can exit foreground mode.
        bindService(new Intent(this, LocationUpdatesService.class), mServiceConnection,
                Context.BIND_AUTO_CREATE);
    }

    @Override
    protected void onResume() {
        nextactivity=false;
        gps = new GPSTracker(this);
       // Toast.makeText(getApplicationContext(),"jjj",Toast.LENGTH_SHORT).show();
        super.onResume();
        LocalBroadcastManager.getInstance(this).registerReceiver(myReceiver,
                new IntentFilter(LocationUpdatesService.ACTION_BROADCAST));
    }

    @Override
    protected void onPause() {
        LocalBroadcastManager.getInstance(this).unregisterReceiver(myReceiver);
        super.onPause();
    }

    @Override
    protected void onStop() {
        if (mBound) {
            // Unbind from the service. This signals to the service that this activity is no longer
            // in the foreground, and the service can respond by promoting itself to a foreground
            // service.
            unbindService(mServiceConnection);
            mBound = false;
        }
       if(!nextactivity){
           setResult(Activity.RESULT_OK);
           finish();
       }


        super.onStop();
    }

    private boolean checkPermissions() {
        return  PackageManager.PERMISSION_GRANTED == ActivityCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION);
    }

    private void requestPermissions() {
        boolean shouldProvideRationale =
                ActivityCompat.shouldShowRequestPermissionRationale(this,
                        Manifest.permission.ACCESS_FINE_LOCATION);

        // Provide an additional rationale to the user. This would happen if the user denied the
        // request previously, but didn't check the "Don't ask again" checkbox.
        if (shouldProvideRationale) {
            Log.i(TAG, "Displaying permission rationale to provide additional context.");
           /*  Snackbar.make(
                    findViewById(R.id.activity_main),
                    R.string.permission_rationale,
                   Snackbar.LENGTH_INDEFINITE)
                    .setAction(R.string.ok, new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            // Request permission
                            ActivityCompat.requestPermissions(TechnicianJobHomeActivity.this,
                                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                                    REQUEST_PERMISSIONS_REQUEST_CODE);
                        }
                    })
                    .show();*/
        } else {
            Log.i(TAG, "Requesting permission");
            // Request permission. It's possible this can be auto answered if device policy
            // sets the permission in a given state or the user denied the permission
            // previously and checked "Never ask again".
            ActivityCompat.requestPermissions(AdminJobHomeActivity.this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_PERMISSIONS_REQUEST_CODE);
        }
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        Log.i(TAG, "onRequestPermissionResult");
        if (requestCode == REQUEST_PERMISSIONS_REQUEST_CODE) {
            if (grantResults.length <= 0) {
                // If user interaction was interrupted, the permission request is cancelled and you
                // receive empty arrays.
                Log.i(TAG, "User interaction was cancelled.");
            } else if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission was granted.
                mService.requestLocationUpdates();
            } else {
                // Permission denied.

            }
        }
    }

    private class MyReceiver extends BroadcastReceiver {
        @Override
        public void onReceive(Context context, Intent intent) {
            Location location = intent.getParcelableExtra(LocationUpdatesService.EXTRA_LOCATION);
            if (location != null) {
                /*Toast.makeText(com.watermart.MainActivity.this, Utils.getLocationText(location),
                        Toast.LENGTH_SHORT).show();*/
                // Update(String.valueOf(Utils.getLocationText(location)));
            }
        }
    }

    public boolean checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this,
                ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                    ACCESS_FINE_LOCATION)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.
                new android.app.AlertDialog.Builder(this)
                        .setTitle(R.string.title_location_permission)
                        .setMessage(R.string.text_location_permission)
                        .setPositiveButton("ok", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                //Prompt the user once explanation has been shown
                                ActivityCompat.requestPermissions(AdminJobHomeActivity.this,
                                        new String[]{ACCESS_FINE_LOCATION},
                                        MY_PERMISSIONS_REQUEST_LOCATION);
                            }
                        })
                        .create()
                        .show();
            } else {
                // No explanation needed, we can request the permission.
                ActivityCompat.requestPermissions(this,
                        new String[]{ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);
            }
            return false;
        } else {
            return true;
        }
    }

    private void Update() {
        GPSTracker gps;

        gps = new GPSTracker(AdminJobHomeActivity.this);

        if (gps.canGetLocation()) {
            latitude = String.valueOf(gps.getLatitude());
            longitude = String.valueOf(gps.getLongitude());
            // \n is for new line
            //  Toast.makeText(getApplicationContext(), "Your Location is - \nLat: " + latitude + "\nLong: " + longitude, Toast.LENGTH_LONG).show();
            Log.e("hi", String.valueOf(latitude));
            Log.e("hi1", String.valueOf(longitude));
        }
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
        String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

        // Toast.makeText(getApplicationContext(), id, Toast.LENGTH_SHORT).show();
        Retrofit mClient;
        API mAPI;

        mClient = RestAdapter.getInstance().getRetrofit();
        mAPI = mClient.create(API.class);
          if (Helper.isConnected(this)) {
        showLoadingDialog(this);

              String status = "cout";
              String  address="";
              geocoder = new Geocoder(this, Locale.getDefault());


              try {
                  addresses = geocoder.getFromLocation(Double.parseDouble(latitude), Double.parseDouble(longitude), 1);
                  if(addresses.size()<=0){
                      address="";
                  }else{
                      // addresses.get(0).getAddressLine()
                      address = addresses.get(0).getAddressLine(0);// Here 1 represent max location result to returned, by documents it recommended 1 to 5

                  }// Here 1 represent max location result to returned, by documents it recommended 1 to 5
              } catch (IOException e) {
                  address="";
                  e.printStackTrace();
              }

              //address="";
              if (address.equalsIgnoreCase("") || address.equalsIgnoreCase(null)) {
                  hideLoading();
                  geocoder = new Geocoder(this, Locale.getDefault());
                  Toast.makeText(getApplicationContext(), "Address Didn't Recieved", Toast.LENGTH_SHORT).show();

              }else {

        /*if(address.equalsIgnoreCase("")){

        }*/

            mAPI.updateLocationbranch("UpdateGEOLocation", id, latitude, longitude, status, address,id,branchid).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {


                    if (response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        try {
                            //JSONArray jsonArray = new JSONArray(responseMessage);
                            JSONObject jsonObject = new JSONObject(responseMessage);
                            //JSONObject techObj = jsonArray.getJSONObject(0);
                            if (jsonObject.has("Info")) {
                                String result = jsonObject.getString("Info");
                                if (result.equals("true")) {
                                    // Toast.makeText(TechnicianJobHomeActivity.this, status, Toast.LENGTH_LONG).show();
                                    hideLoading();
                                    String  currentTime = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());
                                    String currentdate = new SimpleDateFormat("dd/MM/yyyy ", Locale.getDefault()).format(new Date());
                                    if(currentTime.compareTo(currentdate+"18:30")>=0) {
                                        if(!AppPreferences.getBooleanValue(getApplicationContext(),PreferenceKeys.keyisEvening)){
                                            Intent intent = new Intent(getApplicationContext(), ChooseDesignationActivity.class);
                                            // intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                            mService.removeLocationUpdates();
                                            AppPreferences.clearPreferences(getApplicationContext());
                                            startActivity(intent);
                                            finish();
                                            AppPreferences.setBooleanValue(getApplicationContext(),PreferenceKeys.keyisEvening,true);

                                        }else{
                                            Intent intent = new Intent(getApplicationContext(), ChooseDesignationActivity.class);
                                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                            mService.removeLocationUpdates();
                                            AppPreferences.clearPreferences(getApplicationContext());
                                            startActivity(intent);
                                            finish();
                                            AppPreferences.setBooleanValue(getApplicationContext(),PreferenceKeys.keyisEvening,true);

                                        }

                                    }else{
                                        Intent intent = new Intent(getApplicationContext(), ChooseDesignationActivity.class);
                                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                        mService.removeLocationUpdates();
                                        AppPreferences.clearPreferences(getApplicationContext());
                                        startActivity(intent);
                                        finish();
                                    }

                                } else {
                                    hideLoading();
                                    Toast.makeText(getApplicationContext(), "Please Try again", Toast.LENGTH_LONG).show();

                                }


                            }
                        } catch (JSONException e) {
                            hideLoading();
                            e.printStackTrace();
                        }
                    } else {
                        hideLoading();
                        Toast.makeText(AdminJobHomeActivity.this, "Please try again", Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    // Helper.showAlert(TechnicianJobHomeActivity.this, "Could not Update Location. Try again.");

                }
            });
        }}
          else {
              hideLoading();
              Toast.makeText(getApplicationContext(), "Internet is not connected", Toast.LENGTH_SHORT).show();

          }
    }


}
