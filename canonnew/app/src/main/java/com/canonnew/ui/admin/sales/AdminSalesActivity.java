package com.canonnew.ui.admin.sales;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;

import com.canonnew.LocationUpdatesService;
import com.canonnew.MainActivity;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.ui.admin.joblist.AdminJobHomeActivity;
import com.canonnew.ui.joblist.GPSTracker;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatActivity;

import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.ChooseDesignationActivity;
import com.canonnew.Map.SalesDashList;
import com.canonnew.Map.SalesDashboard;
import com.canonnew.Map.SuperAdminSales;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.ui.admin.AdminSalesSelectCreateJobActivity;
import com.canonnew.ui.joblist.adapter.JobFragmentAdapter;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;
import static com.canonnew.ui.joblist.MapsActivity.MY_PERMISSIONS_REQUEST_LOCATION;

public class AdminSalesActivity extends AppCompatActivity implements View.OnClickListener, OnImageClickListener {

    private TextView logout,CallLater,NotInterest,Dashboard,Map,tdashboard;
    private ImageView doback,dofront;
    LinearLayout Normal,Getbuttons;
    private TextView techname;
    private ViewPager viewpager;
    private JobFragmentAdapter adapter;
    private TabLayout tabs;
    private FloatingActionButton fabAdd;
    Geocoder geocoder;
    List<Address> addresses;
    GPSTracker gps;
    double latitude1,longitude2=0.00;
    String latitude,longitude;
    boolean nextactivity=false;
    private static final String TAG = AdminJobHomeActivity.class.getSimpleName();
    // Used in checking for runtime permissions.
    private static final int REQUEST_PERMISSIONS_REQUEST_CODE = 34;

    // The BroadcastReceiver used to listen from broadcasts from the service.
    private AdminSalesActivity.MyReceiver myReceiver;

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
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_sales);
        myReceiver=new MyReceiver();
        viewpager = findViewById(R.id.viewpager);
        techname = findViewById(R.id.techname);
       // nextactivity=getIntent().getExtras().getBoolean("next");
        if(AppPreferences.getStringValue(getApplicationContext(),PreferenceKeys.keyisDesgination).trim().equalsIgnoreCase("")){
            techname.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName).toString());

        }else {
            techname.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName).toString()+"-"+AppPreferences.getStringValue(this, PreferenceKeys.keyisDesgination).toString());

        }
        fabAdd = findViewById(R.id.fabAdd);
        tabs = findViewById(R.id.tabs);
        fabAdd.setOnClickListener(this);
        fabAdd.setVisibility(View.VISIBLE);
        setPagerAdapter();
        init();
    }

    private void init() {
        tdashboard = findViewById(R.id.tdashboard);
        tdashboard.setOnClickListener(this);
        logout = findViewById(R.id.logout);
        logout.setOnClickListener(this);
        doback = findViewById(R.id.doback);
        doback.setOnClickListener(this);
        dofront = findViewById(R.id.dofront);
        dofront.setOnClickListener(this);
        Normal = findViewById(R.id.normal);
        Normal.setOnClickListener(this);
        Getbuttons = findViewById(R.id.getbuttons);
        Getbuttons.setOnClickListener(this);
        CallLater = findViewById(R.id.calllater);
        CallLater.setOnClickListener(this);
        NotInterest = findViewById(R.id.notinterest);
        NotInterest.setOnClickListener(this);
        Dashboard = findViewById(R.id.dashboard);
        Dashboard.setOnClickListener(this);
        Map= findViewById(R.id.map);
        Map.setOnClickListener(this);
    }

    private void setPagerAdapter() {
        adapter = new JobFragmentAdapter(getSupportFragmentManager());
        adapter.addFragment(new AdminOpenAppointmentFragment(), "Open Leads");
        adapter.addFragment(new AdminAllocateAppointmentFragment(), "Allocated Leads");
        adapter.addFragment(new AdminInprogressAppointmentFragment(), "InProgress Leads");
        adapter.addFragment(new AdminAppointmentEstimateFragment(), "Repair Letter Leads");
        adapter.addFragment(new AdminCompleteAppointmentFragment(), "Completed Leads");
        //int limit = (adapter.getCount() > 1 ? adapter.getCount() - 1 : 1);
       // viewpager.setOffscreenPageLimit(limit);
        viewpager.setOffscreenPageLimit(0);
        viewpager.setAdapter(adapter);
        tabs.setupWithViewPager(viewpager);
    }

    private RefreshClickListener listener;

    public void setOnRefreshlClickListener(RefreshClickListener listener){
        this.listener = listener;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.logout:
                gps = new GPSTracker(AdminSalesActivity.this);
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

            case R.id.fabAdd:
                nextactivity=true;
                Intent intent4 = new Intent(AdminSalesActivity.this, AdminSalesSelectCreateJobActivity.class);
                startActivityForResult(intent4,012);
                break;

            case R.id.calllater:
                nextactivity=true;
                Intent intent1=new Intent(AdminSalesActivity.this, CallLaterActivity.class);
                startActivity(intent1);
                break;
            case R.id.notinterest:
                nextactivity=true;
                Intent intent2=new Intent(AdminSalesActivity.this,NotInterestActivity.class);
                startActivity(intent2);
                break;

            case R.id.map:
                nextactivity=true;
                Intent intent5=new Intent(AdminSalesActivity.this, SuperAdminSales.class);
                startActivity(intent5);

                break;

            case R.id.dashboard:
                nextactivity=true;
                Intent intent3=new Intent(AdminSalesActivity.this, SalesDashboard.class);
                startActivity(intent3);
                break;
            case R.id.tdashboard:
                nextactivity=true;
                Intent intent10=new Intent(AdminSalesActivity.this, SalesDashList.class);
                startActivity(intent10);
                break;
            default: break;
        }

    }
    public void showSettingsAlert(){

        android.app.AlertDialog.Builder alertDialog = new android.app.AlertDialog.Builder(AdminSalesActivity.this);
        // Setting Dialog Title
        alertDialog.setTitle("GPS is settings");
        // Setting Dialog Message
        alertDialog.setMessage("GPS is not enabled. Do you want to go to settings menu?");
        // On pressing Settings button
        alertDialog.setPositiveButton("Settings", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog,int which) {
                nextactivity=true;
                Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                AdminSalesActivity.this.startActivity(intent);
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
    public void onBackPressed() {
        nextactivity=true;
        setResult(Activity.RESULT_CANCELED);
        finish();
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

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            switch (requestCode) {
                case 012:
                    finish();
                    startActivity(getIntent());
                    break;
                default:
                    break;
            }
        }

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
            ActivityCompat.requestPermissions(AdminSalesActivity.this,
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
                                ActivityCompat.requestPermissions(AdminSalesActivity.this,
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

        gps = new GPSTracker(AdminSalesActivity.this);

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
                        Toast.makeText(AdminSalesActivity.this, "Please try again", Toast.LENGTH_LONG).show();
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
