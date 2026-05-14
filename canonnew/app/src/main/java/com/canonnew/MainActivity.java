package com.canonnew;
/**
 * Copyright 2017 Google Inc. All Rights Reserved.
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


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

import com.canonnew.Map.AdminbranchActivity;
import com.canonnew.ui.admin.AdminStartActivity;
import com.google.android.material.snackbar.Snackbar;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.ui.joblist.GPSTracker;
import com.canonnew.ui.joblist.TechnicianJobHomeActivity;
import com.canonnew.ui.joblist.techsales.TechSalesActivity;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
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

/**
 * The only activity in this sample.
 * <p>
 * Note: Users have three options in "Q" regarding location:
 * <ul>
 *     <li>Allow all the time</li>
 *     <li>Allow while app is in use, i.e., while app is in foreground</li>
 *     <li>Not allow location at all</li>
 * </ul>
 * Because this app creates a foreground service (tied to a Notification) when the user navigates
 * away from the app, it only needs location "while in use." That is, there is no need to ask for
 * location all the time (which requires additional permissions in the manifest).
 * <p>
 * "Q" also now requires developers to specify foreground service type in the manifest (in this
 * case, "location").
 * <p>
 * Note: For Foreground Services, "P" requires additional permission in manifest. Please check
 * project manifest for more information.
 * <p>
 * Note: for apps running in the background on "O" devices (regardless of the targetSdkVersion),
 * location may be computed less frequently than requested when the app is not in the foreground.
 * Apps that use a foreground service -  which involves displaying a non-dismissable
 * notification -  can bypass the background location limits and request location updates as before.
 * <p>
 * This sample uses a long-running bound and started service for location updates. The service is
 * aware of foreground status of this activity, which is the only bound client in
 * this sample. After requesting location updates, when the activity ceases to be in the foreground,
 * the service promotes itself to a foreground service and continues receiving location updates.
 * When the activity comes back to the foreground, the foreground service stops, and the
 * notification associated with that foreground service is removed.
 * <p>
 * While the foreground service notification is displayed, the user has the option to launch the
 * activity from the notification. The user can also remove location updates directly from the
 * notification. This dismisses the notification and stops the service.
 */
public class MainActivity extends AppCompatActivity implements
        SharedPreferences.OnSharedPreferenceChangeListener {
    private static final String TAG = MainActivity.class.getSimpleName();

    // Used in checking for runtime permissions.
    private static final int REQUEST_PERMISSIONS_REQUEST_CODE = 34;
    GPSTracker gps;
    boolean nextactivity=false;
    // The BroadcastReceiver used to listen from broadcasts from the service.
    private MainActivity.MyReceiver myReceiver;

    // A reference to the service used to get location updates.
    private LocationUpdatesService mService = null;

    // Tracks the bound state of the service.
    private boolean mBound = false;

    // UI elements.
    private TextView mRequestLocationUpdatesButton, welcome, name, designation;
    private Retrofit mClient;
    private API mAPI;
    String latitude, longitude;

    Geocoder geocoder;
    List<Address> addresses;


    // Monitors the state of the connection to the service.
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
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        myReceiver = new MainActivity.MyReceiver();
        setContentView(R.layout.activity_main);
        welcome = findViewById(R.id.welcome);
        name = findViewById(R.id.name);
        designation = findViewById(R.id.designation);
        name.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName).toString());
        designation.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyisDesgination).toString());
        // Check that the user hasn't revoked permissions by going to Settings.
        if (Utils.requestingLocationUpdates(this)) {
            if (!checkPermissions()) {
                requestPermissions();
            }
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        PreferenceManager.getDefaultSharedPreferences(this)
                .registerOnSharedPreferenceChangeListener(this);

        mRequestLocationUpdatesButton = (TextView) findViewById(R.id.request_location_updates_button);


        mRequestLocationUpdatesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            /*    if (!checkPermissions()) {
                    requestPermissions();
                } else {
                    try {
                        if (AppPreferences.getBooleanValue(MainActivity.this, PreferenceKeys.keyisSales)) {

                            Update();

                        } else {
                            Update1();


                        }
                    } catch (Exception e) {
                        //  Block of code to handle errors
                    }

                }*/

                gps = new GPSTracker(MainActivity.this);
                if(checkLocationPermission())  {
                    if (gps.canGetLocation()) {

                        try {
                            if (AppPreferences.getBooleanValue(MainActivity.this, PreferenceKeys.keyisSales)) {

                                Update();

                            } else {
                                Update1();


                            }
                        } catch (Exception e) {
                            //  Block of code to handle errors
                        }
                    } else {
                        showSettingsAlert();
                    }
                }
            }
        });


        // Bind to the service. If the service is in foreground mode, this signals to the service
        // that since this activity is in the foreground, the service can exit foreground mode.
        bindService(new Intent(this, LocationUpdatesService.class), mServiceConnection,
                Context.BIND_AUTO_CREATE);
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
                                ActivityCompat.requestPermissions(MainActivity.this,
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
    public void showSettingsAlert(){

        android.app.AlertDialog.Builder alertDialog = new android.app.AlertDialog.Builder(MainActivity.this);
        // Setting Dialog Title
        alertDialog.setTitle("GPS is settings");
        // Setting Dialog Message
        alertDialog.setMessage("GPS is not enabled. Do you want to go to settings menu?");
        // On pressing Settings button
        alertDialog.setPositiveButton("Settings", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog,int which) {
                nextactivity=true;
                Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                MainActivity.this.startActivity(intent);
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
    protected void onResume() {
        super.onResume();
        nextactivity=false;
        gps = new GPSTracker(MainActivity.this);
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
        // Toast.makeText(getApplicationContext(),"jhj",Toast.LENGTH_SHORT).show();

        if(!nextactivity){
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
            Snackbar.make(
                    findViewById(R.id.activity_main),
                    R.string.permission_rationale,
                    Snackbar.LENGTH_INDEFINITE)
                    .setAction(R.string.ok, new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            // Request permission
                            ActivityCompat.requestPermissions(MainActivity.this,
                                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                                    REQUEST_PERMISSIONS_REQUEST_CODE);
                        }
                    })
                    .show();
        } else {
            Log.i(TAG, "Requesting permission");
            // Request permission. It's possible this can be auto answered if device policy
            // sets the permission in a given state or the user denied the permission
            // previously and checked "Never ask again".
            ActivityCompat.requestPermissions(MainActivity.this,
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

    private void Update() {
        //  Toast.makeText(getApplicationContext(), "hi", Toast.LENGTH_SHORT).show();
        GPSTracker gps;

        gps = new GPSTracker(MainActivity.this);

        if (gps.canGetLocation()) {
            latitude = String.valueOf(gps.getLatitude());
            longitude = String.valueOf(gps.getLongitude());
            // \n is for new line
            //  Toast.makeText(getApplicationContext(), "Your Location is - \nLat: " + latitude + "\nLong: " + longitude, Toast.LENGTH_LONG).show();
            Log.e("hi", String.valueOf(latitude));
            Log.e("hi1", String.valueOf(longitude));
        }
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
        Retrofit mClient;
        API mAPI;

        mClient = RestAdapter.getInstance().getRetrofit();
        mAPI = mClient.create(API.class);
        if (Helper.isConnected(this)) {
            showLoadingDialog(this);

            String status = "cin";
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

            } else {
                mAPI.updateLocation("UpdateGEOLocation", id, latitude, longitude, status, address, id).enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        // Toast.makeText(TechnicianJobHomeActivity.this, id+" Denied", Toast.LENGTH_LONG).show();
                        // Toast.makeText(MainActivity.this, status, Toast.LENGTH_LONG).show();

                        if (response.body() != null) {
                            // Toast.makeText(MainActivity.this, address, Toast.LENGTH_LONG).show();
                            String responseMessage = Helper.fromStream(response.body().byteStream());
                            try {
                                //JSONArray jsonArray = new JSONArray(responseMessage);
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                //JSONObject techObj = jsonArray.getJSONObject(0);
                                if (jsonObject.has("Info")) {
                                    String result = jsonObject.getString("Info");
                                    if (result.equals("true")) {
                                        hideLoading();
                                        mService.requestLocationUpdates();
                                        AppPreferences.setBooleanValue(getApplicationContext(), PreferenceKeys.keylocationon, true);
                                        Intent intent = new Intent(MainActivity.this, TechSalesActivity.class);
                                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                        startActivity(intent);
                                        finish();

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
                            Toast.makeText(MainActivity.this, "Please try again", Toast.LENGTH_LONG).show();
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
        //Toast.makeText(getApplicationContext(), status, Toast.LENGTH_SHORT).show();
        else {
            hideLoading();
            Toast.makeText(getApplicationContext(), "Internet is not connected", Toast.LENGTH_SHORT).show();

        }


    }

    private void Update1() {
        //Toast.makeText(getApplicationContext(), "hi", Toast.LENGTH_SHORT).show();
        GPSTracker gps;

        gps = new GPSTracker(MainActivity.this);

        if (gps.canGetLocation()) {
            latitude = String.valueOf(gps.getLatitude());
            longitude = String.valueOf(gps.getLongitude());
            // \n is for new line
            //  Toast.makeText(getApplicationContext(), "Your Location is - \nLat: " + latitude + "\nLong: " + longitude, Toast.LENGTH_LONG).show();
            Log.e("hi", String.valueOf(latitude));
            Log.e("hi1", String.valueOf(longitude));
        }
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
        Retrofit mClient;
        API mAPI;

        mClient = RestAdapter.getInstance().getRetrofit();
        mAPI = mClient.create(API.class);
        if (Helper.isConnected(this)) {
            showLoadingDialog(this);

            String status = "cin";
            String address="";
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
                Toast.makeText(getApplicationContext(), "Address Didn't Recieved", Toast.LENGTH_SHORT).show();
                // AppPreferences.clearPreferences(this);

            } else {
                mAPI.updateLocation("UpdateGEOLocation", id, latitude, longitude, status, address, id).enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        // Toast.makeText(TechnicianJobHomeActivity.this, id+" Denied", Toast.LENGTH_LONG).show();
                        // Toast.makeText(MainActivity.this, status, Toast.LENGTH_LONG).show();

                        if (response.body() != null) {
                            // Toast.makeText(MainActivity.this, address, Toast.LENGTH_LONG).show();
                            String responseMessage = Helper.fromStream(response.body().byteStream());
                            try {
                                //JSONArray jsonArray = new JSONArray(responseMessage);
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                //JSONObject techObj = jsonArray.getJSONObject(0);
                                if (jsonObject.has("Info")) {
                                    String result = jsonObject.getString("Info");
                                    if (result.equals("true")) {
                                        hideLoading();
                                        mService.requestLocationUpdates();
                                        AppPreferences.setBooleanValue(getApplicationContext(), PreferenceKeys.keylocationon, true);
                                        if (AppPreferences.getBooleanValue(getApplicationContext(), PreferenceKeys.keyIsAdmin)) {
                                            Intent intent = new Intent(MainActivity.this, AdminStartActivity.class);
                                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                            startActivity(intent);
                                            finish();
                                        } else if (AppPreferences.getBooleanValue(getApplicationContext(), PreferenceKeys.keyIsSuperAdmin)) {
                                            Intent intent = new Intent(MainActivity.this, AdminbranchActivity.class);
                                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                            startActivity(intent);
                                            finish();
                                        } else {
                                            Intent intent = new Intent(MainActivity.this, TechnicianJobHomeActivity.class);
                                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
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
                            Toast.makeText(MainActivity.this, "Please try again", Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        hideLoading();
                        // Helper.showAlert(TechnicianJobHomeActivity.this, "Could not Update Location. Try again.");

                    }
                });
            }
        } else {
            hideLoading();
            Toast.makeText(getApplicationContext(), "Internet is not connected", Toast.LENGTH_SHORT).show();

        }
        //Toast.makeText(getApplicationContext(), status, Toast.LENGTH_SHORT).show();


    }


}
