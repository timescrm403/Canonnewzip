package com.canonnew.ui.joblist;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Build;
import android.os.Handler;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.ChooseDesignationActivity;
import com.canonnew.Map.Api;
import com.canonnew.Map.Client;
import com.canonnew.Map.LocationUpdate;
import com.canonnew.Map.ShowModel;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.ui.joblist.techsales.TechSalesActivity;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;


public class TechnicianAttendanceActivity extends AppCompatActivity implements LocationUpdate.OnLocationUpdatedListener {
    private TextView clockin, clockout;
    private TextView greeting;
    private TextView time, skip;
    private Retrofit mClient;
    final Handler handler = new Handler();
    Timer timer = new Timer();
    Geocoder geocoder;
    List<Address> addresses;
   // String i;
    private API mAPI;
    Api mApi;
    Retrofit mclient;
    String currenttime;
    //int count=0;
    private String id, status, latitude, longitude, date = "";
    GPSTracker gps;
    private static final int MY_PERMISSIONS_REQUEST_LOCATION = 2;
    private LocationUpdate locationUpdate;
    protected static final String TAG = "MainActivity";
    String curr;
    String hi,datestring1,address,hi2,hi3,hi4;
    String lat2,lon2;

    public static final long UPDATE_INTERVAL_IN_MILLISECONDS = 100000;

    public static final long FASTEST_UPDATE_INTERVAL_IN_MILLISECONDS =
            UPDATE_INTERVAL_IN_MILLISECONDS / 2 ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_technician_attendance);
        locationUpdate = LocationUpdate.getInstance(this);
        locationUpdate.onCreate(savedInstanceState);

        locationUpdate.setLocationUpdateIntervalInMilliseconds(UPDATE_INTERVAL_IN_MILLISECONDS);
        locationUpdate.setLocationFastestUpdateIntervalInMilliseconds(FASTEST_UPDATE_INTERVAL_IN_MILLISECONDS);


        time = (TextView) findViewById(R.id.time);
        Thread t=new Thread(){
            @Override
            public void run() {
                super.run();
                try {
                    while (!isInterrupted()){
                        Thread.sleep(1000);
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {

                                long Date=System.currentTimeMillis();
                                SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy hh:mm:ss a");
                                date=sdf.format(Date);
                                time.setText(date);
                                 curr=time.getText().toString();
                             //  String  tot=  date;
                               // currenttime=date;
                               // Toast.makeText(getApplicationContext(),curr,Toast.LENGTH_SHORT).show();
                            }
                        });
                    }

                }catch (InterruptedException e){

                }
            }
        };

        t.start();
       // Toast.makeText(getApplicationContext(),date,Toast.LENGTH_SHORT).show();
        TimerTask doTask = new TimerTask() {
            @Override
            public void run() {
                handler.post(new Runnable() {
                    @SuppressWarnings("unchecked")
                    public void run() {
                        try {
                            if (checkLocationPermission()) {
                                gps = new GPSTracker(TechnicianAttendanceActivity.this);
                                if (gps.canGetLocation()) {
                                    lat2 = String.valueOf(gps.getLatitude());
                                    lon2  = String.valueOf(gps.getLongitude());

                                }
                            } else {
                                gps.showSettingsAlert();

                            }
               //             locationUpdate.startLocationUpdates();
                          //  Toast.makeText(getApplicationContext(),"hi",Toast.LENGTH_SHORT).show();

                             show1();
                        }
                        catch (Exception e) {
                          //  locationUpdate.startLocationUpdates();
                            // TODO Auto-generated catch block
                        }
                    }
                });
            }
        };
        timer.schedule(doTask, 0, 300000);
        init();


    }



    private void init() {
        clockin = (TextView) findViewById(R.id.cin);
        clockout = (TextView) findViewById(R.id.cout);
        greeting = (TextView) findViewById(R.id.txt);

        skip = (TextView) findViewById(R.id.skip);
        mClient = RestAdapter.getInstance().getRetrofit();
        mAPI = mClient.create(API.class);

        greeting.setText("Good Morning " + AppPreferences.getStringValue(this, PreferenceKeys.keyIsName));
        id = AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId);
        if(currenttime=="18:30") {

        }

        getdata(id);





        if (checkLocationPermission()) {
            gps = new GPSTracker(TechnicianAttendanceActivity.this);
            if (gps.canGetLocation()) {
                latitude = String.valueOf(gps.getLatitude());
                longitude = String.valueOf(gps.getLongitude());
                //n is for new line
                //Toast.makeText(getApplicationContext(), "Your Location is - \nLat: " + latitude + "\nLong: " + longitude, Toast.LENGTH_LONG).show();
            }
        } else {
            //something else
            //  Toast.makeText(TechnicianAttendanceActivity.this, "Permission Denied", Toast.LENGTH_LONG).show();
        }

        clockin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    status = "cin";
                    //locationUpdate.startLocationUpdates();
                    Update();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        clockout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    status = "cout";
                    locationUpdate.stopLocationUpdates();
                    alert();
                    timer.cancel();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });


        skip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (AppPreferences.getBooleanValue(TechnicianAttendanceActivity.this, PreferenceKeys.keyisSales)){
                    Intent intent = new Intent(TechnicianAttendanceActivity.this, TechSalesActivity.class);
                    startActivity(intent);
                    finish();
                }
                else {
                    Intent intent = new Intent(TechnicianAttendanceActivity.this, TechnicianJobHomeActivity.class);
                    startActivity(intent);
                    finish();

                }

            }
        });

    }

    private void getdata(String id) {

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            mAPI.getAttendanceStatus("GetTechAttStatus",id,id).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                    if (response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        try {
                            //JSONArray jsonArray = new JSONArray(responseMessage);
                            JSONObject jsonObject = new JSONObject(responseMessage);
                            //JSONObject techObj = jsonArray.getJSONObject(0);
                            if (jsonObject.has("Status")) {
                                String result = jsonObject.getString("Status");
                                if (result.equals("cin")) {
                                    hideLoading();
                                    AppPreferences.setBooleanValue(TechnicianAttendanceActivity.this, PreferenceKeys.keyIsAttendance, true);
                                    clockout.setVisibility(View.VISIBLE);
                                    clockin.setVisibility(View.INVISIBLE);
                                    greeting.setText("Your Intime has registered sucessfully ");
                                    time.setVisibility(View.INVISIBLE);
                                    skip.setVisibility(View.VISIBLE);

                                } else {
                                    hideLoading();
                                    clockout.setVisibility(View.INVISIBLE);
                                    skip.setVisibility(View.VISIBLE);
                                    clockin.setVisibility(View.VISIBLE);
                                    greeting.setText("Good Morning " + AppPreferences.getStringValue(TechnicianAttendanceActivity.this, PreferenceKeys.keyIsName));
                                    time.setVisibility(View.VISIBLE);
                                }


                            }
                        } catch (JSONException e) {
                            hideLoading();
                            Toast.makeText(TechnicianAttendanceActivity.this, "Please Try again", Toast.LENGTH_LONG).show();
                            e.printStackTrace();
                        }
                    } else {
                        hideLoading();
                        Toast.makeText(TechnicianAttendanceActivity.this, "Please try again", Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(TechnicianAttendanceActivity.this, "Try again.");

                }
            });

        } else {
            Helper.showAlert(this, "Internet is not connected");
        }

    }

    private void logout() {
        Intent intent = new Intent(this, ChooseDesignationActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        AppPreferences.clearPreferences(this);
        startActivity(intent);
    }

    private void Clockin() {
    }

    private void Clockout() {
        AppPreferences.setBooleanValue(TechnicianAttendanceActivity.this, PreferenceKeys.keyIsAttendance, false);
        //Toast.makeText(getApplicationContext(),"Out",Toast.LENGTH_SHORT).show();
        time.setText(date);
        greeting.setText("Good Morning " + AppPreferences.getStringValue(this, PreferenceKeys.keyIsName));
        clockin.setText("IN");
    }

    private void Update() {

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            Date today = new Date();
            SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss a");
            String dateToStr = format.format(today);
            //Toast.makeText(getApplicationContext(),curr,Toast.LENGTH_SHORT).show();
            mAPI.updateLocation("UpdateGEOLocation", AppPreferences.getStringValue(TechnicianAttendanceActivity.this, PreferenceKeys.keyEmpId), status, dateToStr, latitude, longitude,AppPreferences.getStringValue(TechnicianAttendanceActivity.this, PreferenceKeys.keyEmpId)).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    hideLoading();
                    if (response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        try {
                            //JSONArray jsonArray = new JSONArray(responseMessage);
                            JSONObject jsonObject = new JSONObject(responseMessage);
                            //JSONObject techObj = jsonArray.getJSONObject(0);
                            if (jsonObject.has("Info")) {
                                String result = jsonObject.getString("Info");
                                if (result.equals("true")) {
                                    hideLoading();

                                    if (status.equals("cin")) {
                                        AppPreferences.setBooleanValue(TechnicianAttendanceActivity.this, PreferenceKeys.keyIsAttendance, true);
                                        clockout.setVisibility(View.VISIBLE);
                                        clockin.setVisibility(View.INVISIBLE);
                                        greeting.setText("Your Intime has registered sucessfully ");
                                        time.setVisibility(View.INVISIBLE);
                                        skip.setVisibility(View.VISIBLE);
                                    } else {
                                        logout();
                                    }


                                } else {
                                    hideLoading();
                                    Toast.makeText(TechnicianAttendanceActivity.this, "Please Try again", Toast.LENGTH_LONG).show();

                                }


                            }
                        } catch (JSONException e) {
                            hideLoading();
                            Toast.makeText(TechnicianAttendanceActivity.this, "Please Try again", Toast.LENGTH_LONG).show();
                            e.printStackTrace();
                        }
                    } else {
                        hideLoading();
                        Toast.makeText(TechnicianAttendanceActivity.this, "Please try again", Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(TechnicianAttendanceActivity.this, "Could not Update Location. Try again.");

                }
            });

        } else {
            Helper.showAlert(this, "Internet is not connected");
        }

    }
    private void Update1() {

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            Date today = new Date();
            SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss a");
            String dateToStr = format.format(today);
            //Toast.makeText(getApplicationContext(),curr,Toast.LENGTH_SHORT).show();
            mAPI.updateLocation("UpdateGEOLocation", AppPreferences.getStringValue(TechnicianAttendanceActivity.this, PreferenceKeys.keyEmpId), status, dateToStr, latitude, longitude,AppPreferences.getStringValue(TechnicianAttendanceActivity.this, PreferenceKeys.keyEmpId)).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    hideLoading();
                    if (response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        try {
                            //JSONArray jsonArray = new JSONArray(responseMessage);
                            JSONObject jsonObject = new JSONObject(responseMessage);
                            //JSONObject techObj = jsonArray.getJSONObject(0);
                            if (jsonObject.has("Info")) {
                                String result = jsonObject.getString("Info");
                                if (result.equals("true")) {
                                    hideLoading();

                                    if (status.equals("cin")) {
                                        AppPreferences.setBooleanValue(TechnicianAttendanceActivity.this, PreferenceKeys.keyIsAttendance, true);
                                        clockout.setVisibility(View.VISIBLE);
                                        clockin.setVisibility(View.INVISIBLE);
                                        greeting.setText("Your Intime has registered sucessfully ");
                                        time.setVisibility(View.INVISIBLE);
                                        skip.setVisibility(View.VISIBLE);
                                    } else {
                                        logout();
                                    }


                                } else {
                                    hideLoading();
                                    Toast.makeText(TechnicianAttendanceActivity.this, "Please Try again", Toast.LENGTH_LONG).show();

                                }


                            }
                        } catch (JSONException e) {
                            hideLoading();
                            Toast.makeText(TechnicianAttendanceActivity.this, "Please Try again", Toast.LENGTH_LONG).show();
                            e.printStackTrace();
                        }
                    } else {
                        hideLoading();
                        Toast.makeText(TechnicianAttendanceActivity.this, "Please try again", Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(TechnicianAttendanceActivity.this, "Could not Update Location. Try again.");

                }
            });

        } else {
            Helper.showAlert(this, "Internet is not connected");
        }

    }
    private void alert() {
        new AlertDialog.Builder(TechnicianAttendanceActivity.this)
                //.setTitle("Delete entry")
                .setMessage("Are you sure you want to exit and clockout")

                // Specifying a listener allows you to take an action before dismissing the dialog.
                // The dialog is automatically dismissed when a dialog button is clicked.
                .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        // Continue with delete operation
                        Update1();
                        //  logout();
                    }
                })

                // A null listener allows the button to dismiss the dialog and take no further action.
                .setNegativeButton(android.R.string.no, null)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();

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
                                ActivityCompat.requestPermissions(TechnicianAttendanceActivity.this,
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

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String permissions[], int[] grantResults) {
        switch (requestCode) {
            case MY_PERMISSIONS_REQUEST_LOCATION: {
                // If request is cancelled, the result arrays are empty.
                if (grantResults.length > 0
                        && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                    // permission was granted, yay! Do the
                    // location-related task you need to do.
                    gps = new GPSTracker(TechnicianAttendanceActivity.this);
                    if (gps.canGetLocation()) {
                        latitude = String.valueOf(gps.getLatitude());
                        longitude = String.valueOf(gps.getLongitude());
                        //n is for new line
                        //Toast.makeText(getApplicationContext(), "Your Location is - \nLat: " + latitude + "\nLong: " + longitude, Toast.LENGTH_LONG).show();
                    }

                } else {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        if (shouldShowRequestPermissionRationale(ACCESS_FINE_LOCATION)) {
                            showMessageOKCancel("You need to allow access the permission",
                                    new DialogInterface.OnClickListener() {
                                        @Override
                                        public void onClick(DialogInterface dialog, int which) {
                                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                                                requestPermissions(new String[]{ACCESS_FINE_LOCATION},
                                                        MY_PERMISSIONS_REQUEST_LOCATION);
                                            }
                                        }
                                    });
                            return;
                        }
                    }

                }
            }


        }


    }

    private void showMessageOKCancel(String message, DialogInterface.OnClickListener okListener) {
        new AlertDialog.Builder(TechnicianAttendanceActivity.this)
                .setMessage(message)
                .setCancelable(false)
                .setPositiveButton("OK", okListener)
                .create()
                .show();
    }

   /* @Override
    public void onRequestPermissionsResult(int requestCode,@NonNull String[] permissions,@NonNull int[] grantResults) {
        locationUpdate.onRequestPermissionsResult(requestCode, permissions, grantResults);
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }
*/
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        locationUpdate.onActivityResult(requestCode, resultCode, data);
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onDestroy() {
        locationUpdate.onDestroy();
        super.onDestroy();
    }

    @Override
    public void onLocationUpdated(Location mCurrentLocation,String mLastUpdateTime,String add) {
        Log.v(TAG, "onLocationUpdated is called");
        updateLocationUI(mCurrentLocation.getLatitude(), mCurrentLocation.getLongitude(), mLastUpdateTime,add);
        address=add;
    }


    /**
     * Sets the value of the UI fields for the location latitude, longitude and last update time.
     */
    private void updateLocationUI(double latitude, double longitude, String time,String address) {
        Log.v(TAG, "latitude = " + latitude + " , longitude = " + longitude + " , time = " + time);
        // mLatitudeTextView.setText(getString(R.string.latitude_label, latitude));
        // mLongitudeTextView.setText(getString(R.string.longitude_label, longitude));
        // mLastUpdateTimeTextView.setText(getString(R.string.last_update_time_label, time));
        // hi=mLatitudeTextView.getText().toString() +","+mLongitudeTextView.getText().toString();
        hi=(latitude+","+longitude).toString();
        //hi1="13.0827,80.2707";
        //hi2="13.0694,80.1948";
        //hi3="12.9249,80.1000";
        //hi4="12.9801,80.2184";
        datestring1=time;
        hi2=address;
        //log();
       // update1();
       // show1();
    }
    public void show1(){
        Date today = new Date();
        SimpleDateFormat format = new SimpleDateFormat("hh:mm:ss a");
        String dateToStr1 = format.format(today);
      // Toast.makeText(getApplicationContext(),dateToStr1,Toast.LENGTH_SHORT).show();
        geocoder = new Geocoder(this, Locale.getDefault());

        try {
            addresses = geocoder.getFromLocation(Double.parseDouble(lat2), Double.parseDouble(lon2), 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
        } catch (IOException e) {
            e.printStackTrace();
        }

        String address = addresses.get(0).getAddressLine(0); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
        String city = addresses.get(0).getLocality();
        String state = addresses.get(0).getAdminArea();
        String country = addresses.get(0).getCountryName();
        String postalCode = addresses.get(0).getPostalCode();
        String knownName = addresses.get(0).getFeatureName();
       String latlan =(lat2+","+lon2).toString();
       // Toast.makeText(getApplicationContext(),address,Toast.LENGTH_SHORT).show();
       // String hii="1034";
     //   Toast.makeText(TechnicianAttendanceActivity.this, "Permission Denied", Toast.LENGTH_LONG).show();
        String userIdString =  AppPreferences.getStringValue(TechnicianAttendanceActivity.this, PreferenceKeys.keyEmpId);
        mclient = Client.getClient();
        mApi = mclient.create( com.canonnew.Map.Api.class );
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        mApi.hello( "UpdateTimeLine",latlan,userIdString,dateToStr1,address,id ).enqueue( new Callback<ShowModel>(){
            @Override
            public void onResponse(Call<ShowModel> call,Response<ShowModel> response) {

            }

            @Override
            public void onFailure(Call<ShowModel> call,Throwable t) {
                Toast.makeText( getApplicationContext(),Html.fromHtml( "<font color='#e3f2fd' ><b>" + "Could not able to Login. Try again! " + "</b></font>" ),Toast.LENGTH_LONG ).show();
            }
        } );

    }




}