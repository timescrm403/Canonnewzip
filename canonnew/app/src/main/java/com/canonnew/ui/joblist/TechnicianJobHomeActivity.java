package com.canonnew.ui.joblist;

import android.Manifest;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.preference.PreferenceManager;
import android.provider.Settings;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.canonnew.MainActivity;
import com.canonnew.Map.AvailablestockActivity;
import com.canonnew.New.RepairLetterFragment;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.ui.SplashActivity;
import com.canonnew.ui.joblist.techsales.TechSalesActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tabs.TabLayout;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.viewpager.widget.ViewPager;

import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.BuildConfig;
import com.canonnew.ChooseDesignationActivity;
import com.canonnew.LocationUpdatesService;
import com.canonnew.R;
import com.canonnew.Utils;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.ui.BaseAppcompatActivty;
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


public class TechnicianJobHomeActivity extends BaseAppcompatActivty implements View.OnClickListener, SharedPreferences.OnSharedPreferenceChangeListener, OnImageClickListener {
    private TextView logout, Expense, travelexp,availablestock;
    private ImageView doback, dofront;
    LinearLayout Normal, Getbuttons;
    private ViewPager viewpager;
    private JobFragmentAdapter adapter;
    private ArrayList<Fragment> listFragments = new ArrayList<>();
    private TabLayout tabs;
    private FloatingActionButton fabAdd;
    private TextView techname;
    Animation move, move1;
    String latitude, longitude;
    private Retrofit mClient;
    private API mAPI;
    boolean nextactivity = false;
    Retrofit mClient1;
    Geocoder geocoder;
    List<Address> addresses;

    GPSTracker gps;
    double latitude1, longitude2 = 0.00;


    private static final String TAG = TechnicianJobHomeActivity.class.getSimpleName();


    // Used in checking for runtime permissions.
    private static final int REQUEST_PERMISSIONS_REQUEST_CODE = 34;

    // The BroadcastReceiver used to listen from broadcasts from the service.
    private MyReceiver myReceiver;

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

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_technician_job_list);
        myReceiver = new TechnicianJobHomeActivity.MyReceiver();


        techname = findViewById(R.id.techname);
        if (AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisDesgination).trim().equalsIgnoreCase("")) {
            techname.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName).toString());

        } else {
            techname.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName).toString() + "-" + AppPreferences.getStringValue(this, PreferenceKeys.keyisDesgination).toString());

        }        //getSupportActionBar().setTitle("TimesPartnerServices-TECHNICIAN");

        // getSupportActionBar().setSubtitle(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName));
        // getSupportActionBar().hide();
        move = AnimationUtils.loadAnimation(this, R.anim.backmove);
        move1 = AnimationUtils.loadAnimation(this, R.anim.move);
        fabAdd = findViewById(R.id.fabAdd);
        // fabAdd.setOnClickListener(this);
        fabAdd.setVisibility(View.GONE);
        viewpager = findViewById(R.id.viewpager);
        tabs = findViewById(R.id.tabs);
        setPagerAdapter();
        init();

    }

    private void init() {
        logout = findViewById(R.id.logout);
        logout.setOnClickListener(this);
        Expense = findViewById(R.id.expense);
        Expense.setOnClickListener(this);
        travelexp = findViewById(R.id.travelexpense);
        travelexp.setOnClickListener(this);
        doback = findViewById(R.id.doback);
        doback.setOnClickListener(this);
        dofront = findViewById(R.id.dofront);
        dofront.setOnClickListener(this);
        Normal = findViewById(R.id.normal);
        Normal.setOnClickListener(this);
        Getbuttons = findViewById(R.id.getbuttons);
        Getbuttons.setOnClickListener(this);
        availablestock = findViewById(R.id.availablestock);
        availablestock.setOnClickListener(this);

    }

    private void setPagerAdapter() {
        adapter = new JobFragmentAdapter(getSupportFragmentManager());
        adapter.addFragment(new TechnicianJobListInProgressFragment(), "Allocated");
        adapter.addFragment(new TechnicianJobListCompletedFragment(), "In Progress");
        adapter.addFragment(new RepairLetterFragment(), "Repair Letter");
        adapter.addFragment(new TechnicianJobListClosedFragment(), "Completed");
        viewpager.setAdapter(adapter);
        tabs.setupWithViewPager(viewpager);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.logout_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.menuLogout:
                mService.removeLocationUpdates();
                Intent intent = new Intent(TechnicianJobHomeActivity.this, ChooseDesignationActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                AppPreferences.clearPreferences(TechnicianJobHomeActivity.this);
                startActivity(intent);
                break;
            case R.id.menuRefresh:
                if (listener != null) {
                    listener.onRefreshClicked();
                }
                break;
            default:
                break;
        }
        return super.onOptionsItemSelected(item);
    }

    private RefreshClickListener listener;

    public void setOnRefreshlClickListener(RefreshClickListener listener) {
        this.listener = listener;
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.logout:

                gps = new GPSTracker(TechnicianJobHomeActivity.this);
                if (checkLocationPermission()) {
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
            case R.id.expense:
                nextactivity = true;
                Intent intent1 = new Intent(TechnicianJobHomeActivity.this, TechnicianExpensesActivity.class);
                startActivity(intent1);
                break;

            case R.id.availablestock:
                nextactivity = true;
                Intent intent11 = new Intent(TechnicianJobHomeActivity.this, AvailablestockActivity.class);
                intent11.putExtra("empid",AppPreferences.getStringValue(this,PreferenceKeys.keyEmpId) );
                startActivity(intent11);
                break;
            case R.id.travelexpense:
                nextactivity = true;
                Intent intent2 = new Intent(TechnicianJobHomeActivity.this, TechnicianTravelAllowance1.class);
                startActivity(intent2);
                break;
            default:
                break;
        }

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
        nextactivity = onnextactivity;
    }

    public interface RefreshClickListener {
        void onRefreshClicked();
    }

    public void showProgress() {
        showLoadingDialog(this);
    }

    public void hideProgress() {
        hideLoading();
    }

    public void onBackPressed() {
        showAlert();
    }

    private void showAlert() {
        DialogInterface.OnClickListener dialogClickListener = new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                switch (which) {
                    case DialogInterface.BUTTON_POSITIVE:
                        Intent startMain = new Intent(Intent.ACTION_MAIN);
                        startMain.addCategory(Intent.CATEGORY_HOME);
                        startMain.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(startMain);
                        break;
                    case DialogInterface.BUTTON_NEGATIVE:
                        //No button clicked
                        break;
                }
            }
        };
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(TechnicianJobHomeActivity.this);
        builder.setMessage("Do you want to exit application?").setPositiveButton("Yes", dialogClickListener).setIcon(R.drawable.canon1logo).setTitle("Corporate Business Solution")
                .setNegativeButton("No", dialogClickListener).show();
    }
    public void showSettingsAlert(){

        android.app.AlertDialog.Builder alertDialog = new android.app.AlertDialog.Builder(TechnicianJobHomeActivity.this);
        // Setting Dialog Title
        alertDialog.setTitle("GPS is settings");
        // Setting Dialog Message
        alertDialog.setMessage(R.string.text_location_permission);
        // On pressing Settings button
        alertDialog.setPositiveButton("Settings", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog,int which) {
                nextactivity=true;
                Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                TechnicianJobHomeActivity.this.startActivity(intent);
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
    protected void onStart() {
        super.onStart();
        PreferenceManager.getDefaultSharedPreferences(this)
                .registerOnSharedPreferenceChangeListener(this);

        if (!checkPermissions()) {
            requestPermissions();
        } else {
            try {
                mService.requestLocationUpdates();

            } catch (Exception e) {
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
        nextactivity = false;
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

        if (!nextactivity) {
            finish();
        }

        PreferenceManager.getDefaultSharedPreferences(this)
                .unregisterOnSharedPreferenceChangeListener(this);
        super.onStop();
    }

    /**
     * Returns the current state of the permissions needed.
     */
    private boolean checkPermissions() {
        return PackageManager.PERMISSION_GRANTED == ActivityCompat.checkSelfPermission(this,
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
            ActivityCompat.requestPermissions(TechnicianJobHomeActivity.this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_PERMISSIONS_REQUEST_CODE);
        }
    }


    /**
     * Callback received when a permissions request has been completed.
     */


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
                setButtonsState(false);
                Snackbar.make(
                        findViewById(R.id.activity_main),
                        R.string.permission_denied_explanation,
                        Snackbar.LENGTH_INDEFINITE)
                        .setAction(R.string.settings, new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                // Build intent that displays the App settings screen.
                                Intent intent = new Intent();
                                intent.setAction(
                                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                                Uri uri = Uri.fromParts("package",
                                        BuildConfig.APPLICATION_ID, null);
                                intent.setData(uri);
                                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                startActivity(intent);
                            }
                        })
                        .show();
            }
        }
    }

    /**
     * Receiver for broadcasts sent by {@link LocationUpdatesService}.
     */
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
                new AlertDialog.Builder(this)
                        .setTitle(R.string.title_location_permission)
                        .setMessage(R.string.text_location_permission)
                        .setPositiveButton("ok", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                //Prompt the user once explanation has been shown
                                ActivityCompat.requestPermissions(TechnicianJobHomeActivity.this,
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

        gps = new GPSTracker(TechnicianJobHomeActivity.this);

        if (gps.canGetLocation()) {
            latitude = String.valueOf(gps.getLatitude());
            longitude = String.valueOf(gps.getLongitude());
            // \n is for new line
            //  Toast.makeText(getApplicationContext(), "Your Location is - \nLat: " + latitude + "\nLong: " + longitude, Toast.LENGTH_LONG).show();
            Log.e("hi", String.valueOf(latitude));
            Log.e("hi1", String.valueOf(longitude));
        }
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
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

              }


       else {

        /*if(address.equalsIgnoreCase("")){

        }*/

            mAPI.updateLocation("UpdateGEOLocation", id, latitude, longitude, status, address, id).enqueue(new Callback<ResponseBody>() {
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
                                    String currentTime = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());
                                    String currentdate = new SimpleDateFormat("dd/MM/yyyy ", Locale.getDefault()).format(new Date());
                                    if (currentTime.compareTo(currentdate + "18:30") >= 0) {
                                        if (!AppPreferences.getBooleanValue(getApplicationContext(), PreferenceKeys.keyisEvening)) {
                                            Intent intent = new Intent(getApplicationContext(), ChooseDesignationActivity.class);
                                            // intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                            mService.removeLocationUpdates();
                                            AppPreferences.clearPreferences(getApplicationContext());
                                            startActivity(intent);
                                            finish();
                                            AppPreferences.setBooleanValue(getApplicationContext(), PreferenceKeys.keyisEvening, true);

                                        } else {
                                            Intent intent = new Intent(getApplicationContext(), ChooseDesignationActivity.class);
                                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                            mService.removeLocationUpdates();
                                            AppPreferences.clearPreferences(getApplicationContext());
                                            startActivity(intent);
                                            finish();
                                            AppPreferences.setBooleanValue(getApplicationContext(), PreferenceKeys.keyisEvening, true);

                                        }

                                    } else {
                                        Intent intent = new Intent(getApplicationContext(), ChooseDesignationActivity.class);
                                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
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
                        Toast.makeText(TechnicianJobHomeActivity.this, "Please try again", Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    // Helper.showAlert(TechnicianJobHomeActivity.this, "Could not Update Location. Try again.");

                }
            });
        }
          }
          else {
              hideLoading();
              Toast.makeText(getApplicationContext(), "Internet is not connected", Toast.LENGTH_SHORT).show();

          }
    }


    @Override
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String s) {
        // Update the buttons state depending on whether location updates are being requested.
        if (s.equals(Utils.KEY_REQUESTING_LOCATION_UPDATES)) {
            setButtonsState(sharedPreferences.getBoolean(Utils.KEY_REQUESTING_LOCATION_UPDATES,
                    false));
        }
    }

    private void setButtonsState(boolean requestingLocationUpdates) {
        if (requestingLocationUpdates) {

        } else {

        }
    }
}
    /*Intent startMain = new Intent(Intent.ACTION_MAIN);
       startMain.addCategory(Intent.CATEGORY_HOME);
        startMain.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(startMain);*/