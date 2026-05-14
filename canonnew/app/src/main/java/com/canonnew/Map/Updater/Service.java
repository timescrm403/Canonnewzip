package com.canonnew.Map.Updater;


import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import android.util.Log;

import com.canonnew.Map.Api;
import com.canonnew.Map.restarter.Notification;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;


public class Service extends android.app.Service {


    protected static final int NOTIFICATION_ID = 1337;
    private static String TAG = "LocService";
    private static Service mCurrentService;
    private Retrofit mClient;
    private API mAPI;
    private int counter = 0;

    // flag for GPS status
    boolean isGPSEnabled = false;
    // flag for network status
    boolean isNetworkEnabled = false;
    // flag for GPS status
    boolean canGetLocation = false;
    Geocoder geocoder;
    List<Address> addresses;
    Api mApi;
    Retrofit mclient;
    Location location; // location
    double latitude; // latitude
    double longitude; // longitude
    // The minimum distance to change Updates in meters
    private static final long MIN_DISTANCE_CHANGE_FOR_UPDATES = 1; // 10 meters
    // The minimum time between updates in milliseconds
    private static final long MIN_TIME_BW_UPDATES = 1000 * 10; // 1 minute
    // Declaring a Location Manager
    protected LocationManager mLocationManager;

    public Context context = this;

    public Service() {
        super();
    }

    private FusedLocationProviderClient fusedLocationClient;

    @SuppressWarnings({"ResourceType"})
    @Override
    public void onCreate() {
        super.onCreate();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            restartForeground();
        }
        mCurrentService = this;
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        mLocationManager = (LocationManager) getSystemService(LOCATION_SERVICE);

        mLocationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, MIN_TIME_BW_UPDATES,
                MIN_DISTANCE_CHANGE_FOR_UPDATES, mLocationListener);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        super.onStartCommand(intent, flags, startId);
        Log.d(TAG, "restarting Service !!");
        counter = 0;

        // it has been killed by Android and now it is restarted. We must make sure to have reinitialised everything
        if (intent == null) {
            ProcessMainClass bck = new ProcessMainClass();
            bck.launchService(this);
        }

        // make sure you call the startForeground on onStartCommand because otherwise
        // when we hide the notification on onScreen it will nto restart in Android 6 and 7
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            restartForeground();
        }

        startTimer();

        // return start sticky so if it is killed by android, it will be restarted with Intent null
        return START_STICKY;
    }


    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }


    /**
     * it starts the process in foreground. Normally this is done when screen goes off
     * THIS IS REQUIRED IN ANDROID 8 :
     * "The system allows apps to call Context.startForegroundService()
     * even while the app is in the background.
     * However, the app must call that service's startForeground() method within five seconds
     * after the service is created."
     */
    public void restartForeground() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            Log.i(TAG, "restarting foreground");
            try {
                Notification notification = new Notification();
                startForeground(NOTIFICATION_ID, notification.setNotification(this, "Service notification", "This is the service's notification", R.drawable.ic_sleep));
                Log.i(TAG, "restarting foreground successful");
                startTimer();

            } catch (Exception e) {
                Log.e(TAG, "Error in notification " + e.getMessage());
            }
        }
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy called");
        // restart the never ending service
        Intent broadcastIntent = new Intent(Globals.RESTART_INTENT);
        sendBroadcast(broadcastIntent);
        stoptimertask();
    }


    /**
     * this is called when the process is killed by Android
     *
     * @param rootIntent
     */

    @Override
    public void onTaskRemoved(Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        Log.i(TAG, "onTaskRemoved called");
        // restart the never ending service
        Intent broadcastIntent = new Intent(Globals.RESTART_INTENT);
        sendBroadcast(broadcastIntent);
        // do not call stoptimertask because on some phones it is called asynchronously
        // after you swipe out the app and therefore sometimes
        // it will stop the timer after it was restarted
        // stoptimertask();
    }


    /**
     * static to avoid multiple timers to be created when the service is called several times
     */
    private static Timer timer;
    private static TimerTask timerTask;
    long oldTime = 0;

    public void startTimer() {
        Log.i(TAG, "Starting timer");

        //set a new Timer - if one is already running, cancel it to avoid two running at the same time
        stoptimertask();
        timer = new Timer();

        // gps = new GPSTracker(Service.this);
        //initialize the TimerTask's job
        initializeTimerTask();

        Log.i(TAG, "Scheduling...");
        //schedule the timer, to wake up every 5 min second
        timer.schedule(timerTask, 10000, 1000 * 60 * 2); //
    }

    private final LocationListener mLocationListener = new LocationListener() {
        @Override
        public void onLocationChanged(final Location location) {
            //your code here
            Log.i("LocListner", location.getLatitude() + " " + location.getLongitude());
            latitude = location.getLatitude();
            longitude = location.getLongitude();
        }

        @Override
        public void onStatusChanged(String s, int i, Bundle bundle) {

        }

        @Override
        public void onProviderEnabled(String s) {

        }

        @Override
        public void onProviderDisabled(String s) {

        }
    };

    /**
     * it sets the timer to print the counter every x seconds
     */
    public void initializeTimerTask() {
        Log.i(TAG, "initialising TimerTask");


        timerTask = new TimerTask() {
            public void run() {
                String currentTime = String.valueOf(Calendar.getInstance().getTime());
                //gps = new GPSTracker(Service.this);

//                if (gps.canGetLocation()) {
//
//                    latitude = gps.getLatitude();
//                    longitude = gps.getLongitude();
//
//                }
                Notification notification = new Notification();
                startForeground(NOTIFICATION_ID, notification.setNotification(context, "Service notification", currentTime, R.drawable.ic_logout));
                if (ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                    // TODO: Consider calling
                    //    ActivityCompat#requestPermissions
                    // here to request the missing permissions, and then overriding
                    //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                    //                                          int[] grantResults)
                    // to handle the case where the user grants the permission. See the documentation
                    // for ActivityCompat#requestPermissions for more details.
                    return;
                }
                mLocationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, MIN_TIME_BW_UPDATES,
                        MIN_DISTANCE_CHANGE_FOR_UPDATES, mLocationListener);
                if(latitude==0.0){
                    mLocationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, MIN_TIME_BW_UPDATES,
                            MIN_DISTANCE_CHANGE_FOR_UPDATES, mLocationListener);
                }
               // show1();
                Update1();
                Log.i("in timer", "in timer ++++  " + (counter++));
            }
        };
    }

    /**
     * not needed
     */
    public void stoptimertask() {
        //stop the timer, if it's not already null
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
    }

    public static Service getmCurrentService() {
        return mCurrentService;
    }

    public static void setmCurrentService(Service mCurrentService) {
        Service.mCurrentService = mCurrentService;
    }

    private void Update1() {
        Log.i(TAG, "Update1: Init");
        String id= AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId);
        String currentTime1 = String.valueOf(Calendar.getInstance().getTime());
        String status="";
        //String time="";
        // if (Helper.isConnected(this)) {
        // showLoadingDialog(this);
        mClient = RestAdapter.getInstance().getRetrofit();
        mAPI = mClient.create(API.class);


        mAPI.updateLocation("UpdateGEOLocation", id, status,currentTime1,String.valueOf(latitude), String.valueOf( longitude),id).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                // Toast.makeText(TechnicianJobHomeActivity.this, id+"Denied", Toast.LENGTH_LONG).show();

                if (response.body() != null) {
                    String responseMessage = Helper.fromStream(response.body().byteStream());
                    try {
                        //JSONArray jsonArray = new JSONArray(responseMessage);
                        JSONObject jsonObject = new JSONObject(responseMessage);
                        //JSONObject techObj = jsonArray.getJSONObject(0);
                        if (jsonObject.has("Info")) {
                            String result = jsonObject.getString("Info");
                            if (result.equals("true")) {
                                // Toast.makeText(Service.this, "locatiom", Toast.LENGTH_LONG).show();
                                hideLoading();

                            } else {
                                hideLoading();
                                // Toast.makeText(Service.this, "Please Try again1", Toast.LENGTH_LONG).show();


                            }


                        }
                    } catch (JSONException e) {
                        hideLoading();
                        e.printStackTrace();
                    }
                } else {
                    hideLoading();
//                            Toast.makeText(Service.this, "Please try again", Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                hideLoading();
                // Helper.showAlert(TechnicianJobHomeActivity.this, "Could not Update Location. Try again.");

            }
        });

        //  } else {
        // Helper.showAlert(this, "Internet is not connected");
        Log.i(TAG, "Update1: Complete");
    }
/*
    public void show1(){


        Date today = new Date();
        SimpleDateFormat format = new SimpleDateFormat("hh:mm:ss a");
        String dateToStr1 = format.format(today);
        // Toast.makeText(getApplicationContext(),dateToStr1,Toast.LENGTH_SHORT).show();
        geocoder = new Geocoder(this, Locale.getDefault());

        try {
            addresses = geocoder.getFromLocation(latitude, longitude, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
        } catch (IOException e) {
            e.printStackTrace();
        }

        String address = addresses.get(0).getAddressLine(0); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
        String city = addresses.get(0).getLocality();
        String state = addresses.get(0).getAdminArea();
        String country = addresses.get(0).getCountryName();
        String postalCode = addresses.get(0).getPostalCode();
        String knownName = addresses.get(0).getFeatureName();
        String latlan =(String.valueOf(latitude)+","+String.valueOf(longitude)).toString();
        // Toast.makeText(getApplicationContext(),address,Toast.LENGTH_SHORT).show();
        // String hii="1034";
        //   Toast.makeText(TechnicianAttendanceActivity.this, "Permission Denied", Toast.LENGTH_LONG).show();
        String userIdString =  AppPreferences.getStringValue(Service.this, PreferenceKeys.keyEmpId);
        mclient = Client.getClient();
        mApi = mclient.create( com.canonnew.Map.Api.class );
        mApi.hello( "UpdateTimeLine",latlan,userIdString,dateToStr1,address ).enqueue( new Callback<ShowModel>(){
            @Override
            public void onResponse(Call<ShowModel> call,Response<ShowModel> response) {

            }

            @Override
            public void onFailure(Call<ShowModel> call,Throwable t) {
                Toast.makeText( getApplicationContext(), Html.fromHtml( "<font color='#e3f2fd' ><b>" + "Could not able to Login. Try again! " + "</b></font>" ),Toast.LENGTH_LONG ).show();
            }
        } );

    }
*/


}




