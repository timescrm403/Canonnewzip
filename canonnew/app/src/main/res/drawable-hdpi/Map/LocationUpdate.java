package com.maduraiairsystems.Map;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import android.util.Log;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.maduraiairsystems.R;

import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

//import androidx.annotation.NonNull;
//import androidx.core.app.ActivityCompat;

public class LocationUpdate {

    private static final String TAG = "LocationUpdate";


    private static final int REQUEST_CHECK_SETTINGS = 1;
    private static final int REQUEST_LOCATION_PERMISSION = 2;
    private static final long UPDATE_INTERVAL_IN_MILLISECONDS = 600000;
    private static final long FASTEST_UPDATE_INTERVAL_IN_MILLISECONDS =
            UPDATE_INTERVAL_IN_MILLISECONDS / 2;
    private boolean forceUserToCheckOk = true;

    private GoogleApiClient mGoogleApiClient;
    private LocationRequest mLocationRequest;
    private LocationSettingsRequest mLocationSettingsRequest;

    private long locationUpdateIntervalInMilliseconds = UPDATE_INTERVAL_IN_MILLISECONDS;
    private long locationFastestUpdateIntervalInMilliseconds = FASTEST_UPDATE_INTERVAL_IN_MILLISECONDS;

    private Activity activity;

    private static com.maduraiairsystems.Map.LocationUpdate INSTANCE;

    public interface OnLocationUpdatedListener {
        void onLocationUpdated(Location mCurrentLocation, String mLastUpdateTime, String add);
    }

    private OnLocationUpdatedListener listener;

    private LocationUpdate(Activity activity) {
        this.activity = activity;
        if (!(activity instanceof OnLocationUpdatedListener)) {
            throw new RuntimeException("Must implement OnLocationUpdatedListener");
        } else {
            listener = ((OnLocationUpdatedListener) activity);
        }
    }

    public static synchronized com.maduraiairsystems.Map.LocationUpdate getInstance(Activity activity) {
        if (INSTANCE == null) {
            INSTANCE = new com.maduraiairsystems.Map.LocationUpdate(activity);
        }
        return INSTANCE;
    }

    //setup listeners
    private GoogleApiClient.ConnectionCallbacks connectionCallbacks = new GoogleApiClient.ConnectionCallbacks() {
        /**
         * Runs when a GoogleApiClient object successfully connects.
         */
        @Override
        public void onConnected(Bundle connectionHint) {
            Log.d(TAG, "Connected to GoogleApiClient");

            // If the initial location was never previously requested, we use
            // FusedLocationApi.getLastLocation() to get it. If it was previously requested, we store
            // its value in the Bundle and check for it in onCreate(). We
            // do not request it again unless the user specifically requests location updates by pressing
            // the Start Updates button.
            //
            // Because we cache the value of the initial location in the Bundle, it means that if the
            // user launches the activityInstance,
            // moves to a new location, and then changes the device orientation, the original location
            // is displayed as the activityInstance is re-created.

            if (ActivityCompat.checkSelfPermission(activity, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(activity, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                return;
            }
            checkLocationSettings();
        }

        @Override
        public void onConnectionSuspended(int cause) {
            Log.d(TAG, "Connection suspended");
        }
    };

    private GoogleApiClient.OnConnectionFailedListener connectionFailedListener = new GoogleApiClient.OnConnectionFailedListener() {
        @Override
        public void onConnectionFailed(ConnectionResult result) {
            // Refer to the javadoc for ConnectionResult to see what error codes might be returned in
            // onConnectionFailed.
            Log.d(TAG, "Connection failed: ConnectionResult.getErrorCode() = " + result.getErrorCode());
        }
    };

    private LocationListener locationListener = new LocationListener() {
        @Override
        public void onLocationChanged(Location location) {
            String mLastUpdateTime = DateFormat.getTimeInstance().format(new Date());

            String address = null;
            try {
                Geocoder geocoder = new Geocoder( activity.getBaseContext(), Locale.getDefault() );
                List<Address> addresses = geocoder.getFromLocation( location.getLatitude(),location.getLongitude(),1) ;
                address = (addresses.get( 0 ).getAddressLine( 0 ));
            } catch (IOException e) {
                e.printStackTrace();
            }
            listener.onLocationUpdated(location, mLastUpdateTime,address);
        }
    };

    private ResultCallback<LocationSettingsResult> resultCallback = new ResultCallback<LocationSettingsResult>() {
        @Override
        public void onResult(LocationSettingsResult locationSettingsResult) {
            final Status status = locationSettingsResult.getStatus();
            switch (status.getStatusCode()) {
                case LocationSettingsStatusCodes.SUCCESS:
                    Log.d(TAG, "All location settings are satisfied.");

                        startLocationUpdates();

                    break;
                case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:
                    Log.d(TAG, "Location settings are not satisfied. Show the user a dialog to" +
                            "upgrade location settings ");

                    try {
                        // Show the dialog by calling startResolutionForResult(), and check the result
                        // in onActivityResult().
                        status.startResolutionForResult(activity, REQUEST_CHECK_SETTINGS);
                    } catch (IntentSender.SendIntentException e) {
                        Log.d(TAG, "PendingIntent unable to execute request.");
                    }
                    break;
                case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:
                    Log.d(TAG, "Location settings are inadequate, and cannot be fixed here. Dialog " +
                            "not created.");
                    break;
            }
        }
    };

    public void onCreate(Bundle savedInstanceState) {
        buildGoogleApiClient();
        createLocationRequest();
        buildLocationSettingsRequest();

        if (mGoogleApiClient != null && mGoogleApiClient.isConnected()) {
            checkLocationSettings();
            return;
        }

        connectGoogleApiClient();
    }

    /**
     * Set Location Update Interval time
     *
     * @param locationUpdateIntervalInMilliseconds default is 1000 ms
     */
    public void setLocationUpdateIntervalInMilliseconds(long locationUpdateIntervalInMilliseconds) {
        this.locationUpdateIntervalInMilliseconds = locationUpdateIntervalInMilliseconds;
        if (mLocationRequest != null) {
            mLocationRequest.setInterval(locationUpdateIntervalInMilliseconds);
        }
    }

    /**
     * Set Fastest Location Update Interval time
     *
     * @param locationFastestUpdateIntervalInMilliseconds default is 5000 ms
     */
    public void setLocationFastestUpdateIntervalInMilliseconds(long locationFastestUpdateIntervalInMilliseconds) {
        this.locationFastestUpdateIntervalInMilliseconds = locationFastestUpdateIntervalInMilliseconds;
        if (mLocationRequest != null) {
            mLocationRequest.setInterval(locationFastestUpdateIntervalInMilliseconds);
        }
    }

    public void setForceUserToCheckOk(boolean forceUserToCheckOk) {
        this.forceUserToCheckOk = forceUserToCheckOk;
    }

    public void onRequestPermissionsResult(final int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        Log.d(TAG, "on request permission result");
        if (requestCode == REQUEST_LOCATION_PERMISSION) {
            for (int i = 0, len = permissions.length; i < len; i++) {
                String permission = permissions[i];
                if (grantResults[i] == PackageManager.PERMISSION_DENIED) {
                    // user rejected the permission
                    boolean showRationale = ActivityCompat.shouldShowRequestPermissionRationale(activity, permission);
                    if (!showRationale) {
                        // user also CHECKED "never ask again"
                        // you can either enable some fall back,
                        // disable features of your app
                        // or open another dialog explaining
                        // again the permission and directing to
                        // the app setting
                        new AlertDialog.Builder(activity)
                                .setMessage("Location permission is required by app to function. Please go to setting and allow location permission")
                                .setPositiveButton(R.string.goto_settings, new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialogInterface, int i) {
                                        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                                        Uri uri = Uri.fromParts("package", activity.getPackageName(), null);
                                        intent.setData(uri);
                                        activity.startActivityForResult(intent, REQUEST_LOCATION_PERMISSION);
                                    }
                                })
                                .setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialogInterface, int i) {
                                        connectGoogleApiClient();
                                    }
                                })
                                .create()
                                .show();
                        return;
                    } else if (Manifest.permission.ACCESS_FINE_LOCATION.equals(permission)
                            || Manifest.permission.ACCESS_COARSE_LOCATION.equals(permission)) {
                        // user did NOT check "never ask again"
                        // this is a good place to explain the user
                        // why you need the permission and ask if he wants
                        // to accept it (the rationale)
                        connectGoogleApiClient();
                        return;
                    }
                }
            }
            connectGoogleApiClient();
        }
    }

    private synchronized void buildGoogleApiClient() {
        Log.d(TAG, "Building GoogleApiClient");
        mGoogleApiClient = new GoogleApiClient.Builder(activity)
                .addConnectionCallbacks(connectionCallbacks)
                .addOnConnectionFailedListener(connectionFailedListener)
                .addApi(LocationServices.API)
                .build();
    }

    /**
     * Sets up the location request. Android has two location request settings:
     * {@code ACCESS_COARSE_LOCATION} and {@code ACCESS_FINE_LOCATION}. These settings control
     * the accuracy of the current location. This sample uses ACCESS_FINE_LOCATION, as defined in
     * the AndroidManifest.xml.
     * <p/>
     * When the ACCESS_FINE_LOCATION setting is specified, combined with a fast update
     * interval (5 seconds), the Fused Location Provider API returns location updates that are
     * accurate to within a few feet.
     * <p/>
     * These settings are appropriate for mapping applications that show real-time location
     * updates.
     */
    private void createLocationRequest() {
        mLocationRequest = LocationRequest.create();

        // Sets the desired interval for active location updates. This interval is
        // inexact. You may not receive updates at all if no location sources are available, or
        // you may receive them slower than requested. You may also receive updates faster than
        // requested if other applications are requesting location at a faster interval.
        mLocationRequest.setInterval(locationUpdateIntervalInMilliseconds);

        // Sets the fastest rate for active location updates. This interval is exact, and your
        // application will never receive updates faster than this value.
        mLocationRequest.setFastestInterval(locationFastestUpdateIntervalInMilliseconds);

        mLocationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
    }

    /**
     * Uses a {@link LocationSettingsRequest.Builder} to build
     * a {@link LocationSettingsRequest} that is used for checking
     * if a device has the needed location settings.
     */
    private void buildLocationSettingsRequest() {
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder();
        builder.addLocationRequest(mLocationRequest);
        mLocationSettingsRequest = builder.build();
    }

    /**
     * Check if the device's location settings are adequate for the app's needs using the
     * {@link com.google.android.gms.location.SettingsApi#checkLocationSettings(GoogleApiClient,
     * LocationSettingsRequest)} method, with the results provided through a {@code PendingResult}.
     */
    private void checkLocationSettings() {
        PendingResult<LocationSettingsResult> result =
                LocationServices.SettingsApi.checkLocationSettings(
                        mGoogleApiClient,
                        mLocationSettingsRequest
                );

        result.setResultCallback(resultCallback);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        switch (requestCode) {
            // Check for the integer request code originally supplied to startResolutionForResult().
            case REQUEST_CHECK_SETTINGS:
                switch (resultCode) {
                    case Activity.RESULT_OK:
                        Log.d(TAG, "User agreed to make required location settings changes.");
                        startLocationUpdates();
                        break;
                    case Activity.RESULT_CANCELED:
                        Log.d(TAG, "User chose not to make required location settings changes. force user to check off = " + forceUserToCheckOk);
                        //forced user to check ok
                        if (forceUserToCheckOk) {
                            checkLocationSettings();
                        }
                        break;
                }
                break;
            case REQUEST_LOCATION_PERMISSION:
                connectGoogleApiClient();
                break;
        }
    }

    /**
     * Requests location updates from the FusedLocationApi.
     */
    public void   startLocationUpdates() {
        if (ActivityCompat.checkSelfPermission(activity, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(activity, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(activity, new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, REQUEST_LOCATION_PERMISSION);
            return;
        }
        if (mGoogleApiClient == null || !mGoogleApiClient.isConnected() || mLocationRequest == null) {
            return;
        }else {
            LocationServices.FusedLocationApi.requestLocationUpdates(
                    mGoogleApiClient,
                    mLocationRequest,
                    locationListener
            ).setResultCallback(new ResultCallback<Status>() {
                @Override
                public void onResult(Status status) {
                    // mRequestingLocationUpdates = true;
                    //setButtonsEnabledState();
                }
            });
        }


    }

    /**
     * Removes location updates from the FusedLocationApi.
     */
    public void stopLocationUpdates() {
        // It is a good practice to remove location requests when the activityInstance is in a paused or
        // stopped state. Doing so helps battery performance and is especially
        // recommended in applications that request frequent location updates.
        if (mGoogleApiClient == null || !mGoogleApiClient.isConnected()) {
            return;
        }else{
            LocationServices.FusedLocationApi.removeLocationUpdates(
                    mGoogleApiClient,
                    locationListener
            ).setResultCallback(status -> {
                //   mRequestingLocationUpdates = false;
                // setButtonsEnabledState();
            });
        }

    }

    public void onDestroy() {
        stopLocationUpdates();
        disconnectGoogleApiClient();
    }

    private void connectGoogleApiClient() {
        if (ActivityCompat.checkSelfPermission(activity, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(activity, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(activity, new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, REQUEST_LOCATION_PERMISSION);
            return;
        }
        if (mGoogleApiClient != null) {
            mGoogleApiClient.connect();
        }
    }

    private void disconnectGoogleApiClient() {
        if (mGoogleApiClient != null && mGoogleApiClient.isConnected()) {
            mGoogleApiClient.disconnect();
        }
    }
}