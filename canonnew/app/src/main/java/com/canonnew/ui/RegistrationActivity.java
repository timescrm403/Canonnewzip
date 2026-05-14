package com.canonnew.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import com.canonnew.ChooseDesignationActivity;
import com.google.android.material.textfield.TextInputEditText;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Handler;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.MainActivity;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.NoOfMachines;
import com.canonnew.ui.admin.AdminStartActivity;
import com.canonnew.ui.joblist.GPSTracker;
import com.canonnew.ui.machinelist.ClientViewActivity;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.UpdateAvailability;
import com.google.android.play.core.tasks.Task;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static android.app.AlertDialog.*;
import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;
import static com.canonnew.ui.joblist.MapsActivity.MY_PERMISSIONS_REQUEST_LOCATION;

public class RegistrationActivity extends AppCompatActivity implements View.OnClickListener {

    private TextInputEditText txtName;
    private TextInputEditText txtNumber;
    private String DesignationSec = "";
    private Retrofit mClient;
    private static Context context;
    private ImageView goback;
    private API mAPI;
    private TextView RequireService, designation;
    GPSTracker gps;
    double latitude, longitude = 0.00;
    String locationtext="";

    TextView login, regis;
    LinearLayout linar;
    String designationtype = "";
    AppUpdateManager mAppUpdateManager;
    private static final int MY_REQUEST_CODE = 11;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_registration);

        /*if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.lavendar));
        }*/
        // AppUpdateChecker appUpdateChecker=new AppUpdateChecker(this);  //pass the activity in constructure
        //  appUpdateChecker.checkForUpdate(true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.gradienttext1));
        }
        Bundle bundle = getIntent().getExtras();

        try {
            DesignationSec = bundle.getString("Designation");
        } catch (Exception e) {
            e.printStackTrace();
        }
        mAppUpdateManager = AppUpdateManagerFactory.create(RegistrationActivity.this);
        // mAppUpdateManager.registerListener(installStateUpdatedListener);
        Task<AppUpdateInfo> appUpdateInfoTask = mAppUpdateManager.getAppUpdateInfo();

        appUpdateInfoTask.addOnSuccessListener(appUpdateInfo -> {
            if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
                    // For a flexible update, use AppUpdateType.FLEXIBLE
                    && appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)) {
                // Request the update.
                try {
                    mAppUpdateManager.startUpdateFlowForResult(
                            // Pass the intent that is returned by 'getAppUpdateInfo()'.
                            appUpdateInfo,
                            // Or 'AppUpdateType.FLEXIBLE' for flexible updates.
                            AppUpdateType.IMMEDIATE,
                            // The current activity making the update request.
                            this,
                            // Include a request code to later monitor this update request.
                            MY_REQUEST_CODE);
                } catch (IntentSender.SendIntentException e) {
                    e.printStackTrace();
                }
            }
        });
        init();
    }

    private void init() {
        mClient = RestAdapter.getInstance().getRetrofit();
        mAPI = mClient.create(API.class);
        findViewById(R.id.doback).setOnClickListener(this);
        txtName = findViewById(R.id.txtInputEdtName);
        txtNumber = findViewById(R.id.txtInputEdtMobile);
        designation = findViewById(R.id.designation);
        designation.setText(DesignationSec.toString());
        findViewById(R.id.btnNext).setOnClickListener(this);
        RequireService = findViewById(R.id.txt_require_service);
        RequireService.setOnClickListener(this);

        linar = findViewById(R.id.linearuser);
        login = findViewById(R.id.login);
        regis = findViewById(R.id.pas);

        check();


    }

    private void check() {

        if (DesignationSec.equals("Client")) {
            linar.setVisibility(View.GONE);
            designation.setText("Customer");
            login.setText("Login to Register Complaint");
            regis.setText("Registered Mobile Number");
            blinkTextView();
            //  regis.setTextColor(this.getResources().getColor(R.color.toolbar1));
            RequireService.setVisibility(View.VISIBLE);
            txtName.setInputType(InputType.TYPE_CLASS_PHONE);
            txtNumber.setInputType(InputType.TYPE_CLASS_PHONE | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsTechnician, false);
            AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsClient, true);
        } else if (DesignationSec.equals("Service")) {
            RequireService.setVisibility(View.GONE);
            designationtype = "Technician";
            locationtext="* To login technician, user must enable background location permission.\n" +
                    "* This app collects location data to monitor techinician travelled distance even when the app is closed or not in use.\n" +
                    "* The locations of the technician can we viewed only by admin.";
            alert();
            txtName.setInputType(InputType.TYPE_CLASS_TEXT);
            txtNumber.setInputType(InputType.TYPE_CLASS_PHONE);
            AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsTechnician, true);
            AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsClient, false);
        } else if (DesignationSec.equals("Admin")) {
            RequireService.setVisibility(View.GONE);
            designationtype = "Admin";
            locationtext="* To login Admin, user must enable background location permission.\n" +
                    "* This app collects location data to monitor admin travelled distance even when the app is closed or not in use.\n" +
                    "* The locations of the technician can we viewed only by Super Admin.";
            alert();
            txtName.setInputType(InputType.TYPE_CLASS_TEXT);
            txtNumber.setInputType(InputType.TYPE_CLASS_PHONE);
            AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsTechnician, true);
            AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsClient, false);
        } else if (DesignationSec.equals("Co-Ordinator")) {
            RequireService.setVisibility(View.GONE);
            designationtype = "Admin";
            locationtext="* To login Co-ordinator, user must enable background location permission.\n" +
                    "* This app collects location data to monitor Co-ordinator travelled distance even when the app is closed or not in use.\n" +
                    "* The locations of the technician can we viewed only by Super Admin.";
            alert();
            txtName.setInputType(InputType.TYPE_CLASS_TEXT);
            txtNumber.setInputType(InputType.TYPE_CLASS_PHONE);
            AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsTechnician, true);
            AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsClient, false);
        } else if (DesignationSec.equals("Sales")) {
            RequireService.setVisibility(View.GONE);
            designationtype = "Sales Executive";
            locationtext="* To login Sales Executive, user must enable background location permission.\n" +
                    "* This app collects location data to monitor sales executive travelled distance even when the app is closed or not in use.\n" +
                    "* The locations of the technician can we viewed only by admin.";
            alert();
            txtName.setInputType(InputType.TYPE_CLASS_TEXT);
            txtNumber.setInputType(InputType.TYPE_CLASS_PHONE);
            AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsTechnician, true);
            AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsClient, false);
        }

    }

    public void alert(){
        AlertDialog alertDialog = new AlertDialog.Builder(RegistrationActivity.this).create();
        alertDialog.setTitle("Disclosure");
        alertDialog.setMessage(locationtext);
        alertDialog.setButton(androidx.appcompat.app.AlertDialog.BUTTON_NEUTRAL, "OK",
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
        alertDialog.show();
    }

    private void blinkTextView() {
        final Handler handler = new Handler();
        new Thread(new Runnable() {
            @Override
            public void run() {
                int timeToBlink = 500;
                try {
                    Thread.sleep(timeToBlink);
                } catch (Exception e) {
                }
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (RequireService.getVisibility() == View.VISIBLE) {
                            RequireService.setVisibility(View.INVISIBLE);
                        } else {
                            RequireService.setVisibility(View.VISIBLE);
                        }
                        blinkTextView();
                    }
                });
            }
        }).start();
    }
    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.txt_require_service:
                showdialog();
                break;
            case R.id.doback:
                finish();
                break;
            case R.id.btnNext:
                gps = new GPSTracker(RegistrationActivity.this);
                if (checkLocationPermission()) {
                    if (gps.canGetLocation()) {
                        latitude = gps.getLatitude();
                        longitude = gps.getLongitude();
                        if (DesignationSec.equals("Co-Ordinator") || DesignationSec.equals("Admin")) {
                            ValidateAdminOnly();
                        } else if ((DesignationSec.equals("Sales") || DesignationSec.equals("Service"))) {
                            ValidateTechnicianOnly();
                        } else {
                            update();
                        }

                        // \n is for new line
                        //  Toast.makeText(getApplicationContext(), "Your Location is - \nLat: " + latitude + "\nLong: " + longitude, Toast.LENGTH_LONG).show();
                        Log.e("hi", String.valueOf(latitude));
                        Log.e("hi1", String.valueOf(longitude));
                    } else {

                        gps.showSettingsAlert();
                    }
                }
                break;
            default:
                break;
        }
    }

    private void ValidateAdminOnly() {

        String name = txtName.getText().toString().trim();

        String mobile = txtNumber.getText().toString().trim();


        if (Helper.isConnected(RegistrationActivity.this)) {
            findViewById(R.id.btnNext).setClickable(false);
            findViewById(R.id.btnNext).setEnabled(false);
            showLoadingDialog(RegistrationActivity.this);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            Call<ResponseBody> register = api.validateTechnician("ValidateAdminOnly", name, mobile);
            register.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    findViewById(R.id.btnNext).setClickable(true);
                    findViewById(R.id.btnNext).setEnabled(true);
                    if (response != null && response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        if (Helper.isValidJSONFormat(responseMessage)) {
                            findViewById(R.id.btnNext).setClickable(true);
                            findViewById(R.id.btnNext).setEnabled(true);
                            try {
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                if (jsonObject.has("TechnicianInfo")) {
                                    JSONArray customerArray = jsonObject.getJSONArray("TechnicianInfo");
                                    if (customerArray.length() > 0) {
                                        JSONObject techObj = customerArray.getJSONObject(0);
                                        String type = techObj.getString("Type");
                                        String designation = techObj.getString("Desgination");
                                        if (type.equalsIgnoreCase(designationtype)) {
                                            if(DesignationSec.equalsIgnoreCase("Co-Ordinator")){
                                                if(!designation.equalsIgnoreCase("Admin")){
                                                    update();
                                                    findViewById(R.id.btnNext).setClickable(true);
                                                    findViewById(R.id.btnNext).setEnabled(true);
                                                    AppPreferences.setStringValue(getApplicationContext(), PreferenceKeys.keyisDesgination, designation);


                                                }else{
                                                    Toast.makeText(getApplicationContext(), "You are not a " + DesignationSec, Toast.LENGTH_SHORT).show();

                                                }
                                            }else if(DesignationSec.equalsIgnoreCase("Admin")){
                                                if(designation.equalsIgnoreCase("Admin")){
                                                    update();
                                                    findViewById(R.id.btnNext).setClickable(true);
                                                    findViewById(R.id.btnNext).setEnabled(true);
                                                    AppPreferences.setStringValue(getApplicationContext(), PreferenceKeys.keyisDesgination, designation);


                                                }else{
                                                    Toast.makeText(getApplicationContext(), "You are not a " + DesignationSec, Toast.LENGTH_SHORT).show();

                                                }
                                            }


                                        } else if (type.equalsIgnoreCase("Super Admin")) {
                                            update();
                                            findViewById(R.id.btnNext).setClickable(true);
                                            findViewById(R.id.btnNext).setEnabled(true);
                                            AppPreferences.setStringValue(getApplicationContext(), PreferenceKeys.keyisDesgination, designation);

                                        }else {
                                            findViewById(R.id.btnNext).setClickable(true);
                                            findViewById(R.id.btnNext).setEnabled(true);
                                            Toast.makeText(getApplicationContext(), "You are not a " + DesignationSec, Toast.LENGTH_SHORT).show();
                                        }
                                    } else {
                                        findViewById(R.id.btnNext).setClickable(true);
                                        findViewById(R.id.btnNext).setEnabled(true);
                                        Toast.makeText(getApplicationContext(), "You are not a " + DesignationSec, Toast.LENGTH_SHORT).show();
                                    }

                                } else {
                                    findViewById(R.id.btnNext).setClickable(true);
                                    findViewById(R.id.btnNext).setEnabled(true);
                                    Helper.showAlert(RegistrationActivity.this, "Could not able to login. Try again.");
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                                findViewById(R.id.btnNext).setClickable(true);
                                findViewById(R.id.btnNext).setEnabled(true);
                                // Helper.showAlert(RegistrationActivity.this,"Internet is not connected");
                            }
                        }

                        hideLoading();

                    } else {
                        hideLoading();
                        Helper.showAlert(RegistrationActivity.this, "Could not able to login, try again");
                    }


                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    findViewById(R.id.btnNext).setClickable(true);
                    findViewById(R.id.btnNext).setEnabled(true);
                    hideLoading();
                    Helper.showAlert(RegistrationActivity.this, "Could not able to Login, try again");
                }

            });
        } else {
            Helper.showAlert(RegistrationActivity.this, "Internet is not connected");

        }
    }

    private void ValidateTechnicianOnly() {
        String name = txtName.getText().toString().trim();

        String mobile = txtNumber.getText().toString().trim();


        if (Helper.isConnected(RegistrationActivity.this)) {
            findViewById(R.id.btnNext).setClickable(false);
            findViewById(R.id.btnNext).setEnabled(false);
            showLoadingDialog(RegistrationActivity.this);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            Call<ResponseBody> register = api.validateTechnician("ValidateTechnicianOnly", name, mobile);
            register.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    findViewById(R.id.btnNext).setClickable(true);
                    findViewById(R.id.btnNext).setEnabled(true);
                    if (response != null && response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        if (Helper.isValidJSONFormat(responseMessage)) {
                            findViewById(R.id.btnNext).setClickable(true);
                            findViewById(R.id.btnNext).setEnabled(true);
                            try {
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                if (jsonObject.has("TechnicianInfo")) {
                                    JSONArray customerArray = jsonObject.getJSONArray("TechnicianInfo");
                                    if (customerArray.length() > 0) {
                                        JSONObject techObj = customerArray.getJSONObject(0);
                                        String type = techObj.getString("Type");
                                        String designation = techObj.getString("Desgination");
                                        if (type.equalsIgnoreCase(designationtype)) {
                                            update();
                                            findViewById(R.id.btnNext).setClickable(true);
                                            findViewById(R.id.btnNext).setEnabled(true);
                                            AppPreferences.setStringValue(getApplicationContext(), PreferenceKeys.keyisDesgination, designation);

                                        } else {
                                            findViewById(R.id.btnNext).setClickable(true);
                                            findViewById(R.id.btnNext).setEnabled(true);
                                            Toast.makeText(getApplicationContext(), "You are not in " + DesignationSec+" Team", Toast.LENGTH_SHORT).show();
                                        }
                                    } else {
                                        findViewById(R.id.btnNext).setClickable(true);
                                        findViewById(R.id.btnNext).setEnabled(true);
                                        Toast.makeText(getApplicationContext(), "You are not in " + DesignationSec+" Team", Toast.LENGTH_SHORT).show();
                                    }

                                } else {
                                    findViewById(R.id.btnNext).setClickable(true);
                                    findViewById(R.id.btnNext).setEnabled(true);
                                    Helper.showAlert(RegistrationActivity.this, "Could not able to login. Try again.");
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                                findViewById(R.id.btnNext).setClickable(true);
                                findViewById(R.id.btnNext).setEnabled(true);
                                // Helper.showAlert(RegistrationActivity.this,"Internet is not connected");
                            }
                        }

                        hideLoading();

                    } else {
                        hideLoading();
                        Helper.showAlert(RegistrationActivity.this, "Could not able to login, try again");
                    }


                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    findViewById(R.id.btnNext).setClickable(true);
                    findViewById(R.id.btnNext).setEnabled(true);
                    hideLoading();
                    Helper.showAlert(RegistrationActivity.this, "Could not able to Login, try again");
                }

            });
        } else {
            Helper.showAlert(RegistrationActivity.this, "Internet is not connected");

        }
    }

    public void update() {
        String name = txtName.getText().toString().trim();

        String mobile = txtNumber.getText().toString().trim();
        String name1 = mobile;

        if (AppPreferences.getBooleanValue(this, PreferenceKeys.keyIsClient)) {
                    /*if (TextUtils.isEmpty(name)) {
                        txtName.setError("Please enter Mobile No");
                        txtName.requestFocus();
                        return;
                    }*/
            if (TextUtils.isEmpty(mobile)) {
                txtNumber.setError("Please enter Mobile No");
                txtNumber.requestFocus();
                return;
            }
        } else {
                    /*if (TextUtils.isEmpty(name)) {
                        txtName.setError("Please enter name");
                        txtName.requestFocus();
                        return;
                    }*/
            if (TextUtils.isEmpty(mobile)) {
                txtNumber.setError("Please enter Mobile No");
                txtNumber.requestFocus();
                return;
            }

        }


        if (Helper.isConnected(RegistrationActivity.this)) {
            findViewById(R.id.btnNext).setClickable(false);
            findViewById(R.id.btnNext).setEnabled(false);
            showLoadingDialog(RegistrationActivity.this);

            if (AppPreferences.getBooleanValue(this, PreferenceKeys.keyIsClient)) {
                // InsertCustomer
                try {
                    mAPI.registerClient("InsertCustomer", name1, mobile).enqueue(new Callback<NoOfMachines>() {
                        @Override
                        public void onResponse(Call<NoOfMachines> call, Response<NoOfMachines> response) {
                            try {
                                if (response != null && response.body() != null) {
                                    //customerList.add(response.body());
                                    hideLoading();
                                    String CustomerId = response.body().getCustomerInfo().get(0).getCustomerId();
                                    AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.clientLoggedIn, true);
                                    AppPreferences.setStringValue(RegistrationActivity.this, PreferenceKeys.keyCustomerId, CustomerId);
                                    AppPreferences.setStringValue(RegistrationActivity.this, PreferenceKeys.clientName, name);
                                    AppPreferences.setStringValue(RegistrationActivity.this, PreferenceKeys.clientMobile, mobile);


                                    Intent intent = new Intent(RegistrationActivity.this, ClientViewActivity.class);
                                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                    //intent.putExtras(bundle);
                                    startActivity(intent);
                                    finish();
                                } else {
                                    hideLoading();
                                    Helper.showAlert(RegistrationActivity.this, "Could not able to login, try again");
                                    findViewById(R.id.btnNext).setClickable(true);
                                    findViewById(R.id.btnNext).setEnabled(true);
                                }

                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                        @Override
                        public void onFailure(Call<NoOfMachines> call, Throwable t) {
                            hideLoading();
                            Helper.showAlert(RegistrationActivity.this, "Could not able to login. Try again.");
                            findViewById(R.id.btnNext).setClickable(true);
                            findViewById(R.id.btnNext).setEnabled(true);

                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }


            if (AppPreferences.getBooleanValue(this, PreferenceKeys.keyIsTechnician)) {
                API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                Call<ResponseBody> register = api.validateTechnician("ValidateTechnician", name, mobile);
                register.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        findViewById(R.id.btnNext).setClickable(true);
                        findViewById(R.id.btnNext).setEnabled(true);
                        if (response != null && response.body() != null) {
                            String responseMessage = Helper.fromStream(response.body().byteStream());
                            if (Helper.isValidJSONFormat(responseMessage)) {
                                try {
                                    JSONObject jsonObject = new JSONObject(responseMessage);
                                    if (jsonObject.has("TechnicianInfo")) {
                                        JSONArray customerArray = jsonObject.getJSONArray("TechnicianInfo");
                                        if (customerArray.length() > 0) {
                                            JSONObject techObj = customerArray.getJSONObject(0);
                                            if (techObj.has("Result")) {
                                                String result = techObj.getString("Result");
                                                String type = techObj.getString("Type");
                                                String name = techObj.getString("Name");
                                                String empId1 = techObj.getString("empid");
                                                AppPreferences.setStringValue(RegistrationActivity.this, PreferenceKeys.keyAdminId, empId1);
                                                if (type.equalsIgnoreCase("Sales Executive")) {
                                                    String currentdate = new SimpleDateFormat("dd/MM/yyyy ", Locale.getDefault()).format(new Date());
                                                    AppPreferences.setStringValue(getApplicationContext(), PreferenceKeys.keyisPreviousdate, currentdate);
                                                    // AppPreferences.setStringValue(RegistrationActivity.this, PreferenceKeys.keyEmpId, empId);
                                                    AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyisSales, true);
                                                    String empId = techObj.getString("empid");
                                                    AppPreferences.setStringValue(RegistrationActivity.this, PreferenceKeys.keyEmpId, empId);
                                                    //Update();
                                                    Intent intent = new Intent(RegistrationActivity.this, MainActivity.class);
                                                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                                    startActivity(intent);
                                                    finish();
                                                }
                                                if (type.equalsIgnoreCase("Technician")) {
                                                    String currentdate = new SimpleDateFormat("dd/MM/yyyy ", Locale.getDefault()).format(new Date());
                                                    AppPreferences.setStringValue(getApplicationContext(), PreferenceKeys.keyisPreviousdate, currentdate);
                                                    // AppPreferences.setStringValue(RegistrationActivity.this, PreferenceKeys.keyEmpId, empId);
                                                    AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyisSales, false);
                                                }

                                                if (!name.isEmpty()) {
                                                    AppPreferences.setStringValue(RegistrationActivity.this, PreferenceKeys.keyIsName, name);
                                                }

                                                if (type.equalsIgnoreCase("Admin")) {
                                                    String currentdate = new SimpleDateFormat("dd/MM/yyyy ", Locale.getDefault()).format(new Date());
                                                    AppPreferences.setStringValue(getApplicationContext(), PreferenceKeys.keyisPreviousdate, currentdate);

                                                    AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsAdmin, true);
                                                    String name1 = techObj.getString("Name");
                                                    String empId2 = techObj.getString("empid");
                                                    AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsSuperAdmin, false);
                                                    AppPreferences.setStringValue(RegistrationActivity.this, PreferenceKeys.keyIsAdmin1, empId2);
                                                    Intent intent = new Intent(RegistrationActivity.this, MainActivity.class);
                                                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                                    startActivity(intent);
                                                    finish();
                                                } else if (type.equalsIgnoreCase("Super Admin")) {
                                                    String currentdate = new SimpleDateFormat("dd/MM/yyyy ", Locale.getDefault()).format(new Date());
                                                    AppPreferences.setStringValue(getApplicationContext(), PreferenceKeys.keyisPreviousdate, currentdate);

                                                    AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsSuperAdmin, true);
                                                    String name1 = techObj.getString("Name");
                                                    String empId2 = techObj.getString("empid");
                                                    AppPreferences.setStringValue(RegistrationActivity.this, PreferenceKeys.keyIsAdmin1, empId2);
                                                    Intent intent = new Intent(RegistrationActivity.this, MainActivity.class);
                                                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                                    startActivity(intent);
                                                    finish();
                                                }
                                                else if (type.equalsIgnoreCase("Technician")) {
                                                    if (result.equalsIgnoreCase("true")) {
                                                        API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                                                        Call<ResponseBody> getInfo = api.registerTechnician("GetTechnicianInfo", mobile);
                                                        getInfo.enqueue(new Callback<ResponseBody>() {
                                                            @Override
                                                            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                                                if (response != null && response.body() != null) {
                                                                    String responseMessage = Helper.fromStream(response.body().byteStream());
                                                                    if (Helper.isValidJSONFormat(responseMessage)) {
                                                                        try {
                                                                            JSONObject jsonObject = new JSONObject(responseMessage);
                                                                            if (jsonObject.has("TechnicianInfo")) {
                                                                                JSONArray customerArray = jsonObject.getJSONArray("TechnicianInfo");
                                                                                if (customerArray.length() > 0) {
                                                                                    JSONObject techObj = customerArray.getJSONObject(0);
                                                                                    if (techObj.has("EmpId")) {
                                                                                        String empId = techObj.getString("EmpId");
                                                                                        AppPreferences.setStringValue(RegistrationActivity.this, PreferenceKeys.keyEmpId, empId);
                                                                                        //Update();
                                                                                        if (AppPreferences.getBooleanValue(RegistrationActivity.this, PreferenceKeys.keyisSales)) {
                                                                                            String currentdate = new SimpleDateFormat("dd/MM/yyyy ", Locale.getDefault()).format(new Date());
                                                                                            AppPreferences.setStringValue(getApplicationContext(), PreferenceKeys.keyisPreviousdate, currentdate);
                                                                                            Intent intent = new Intent(RegistrationActivity.this, MainActivity.class);
                                                                                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                                                                            startActivity(intent);
                                                                                            finish();
                                                                                        } else {
                                                                                            String currentdate = new SimpleDateFormat("dd/MM/yyyy ", Locale.getDefault()).format(new Date());
                                                                                            AppPreferences.setStringValue(getApplicationContext(), PreferenceKeys.keyisPreviousdate, currentdate);
                                                                                            Intent intent = new Intent(RegistrationActivity.this, MainActivity.class);
                                                                                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                                                                            startActivity(intent);
                                                                                            finish();

                                                                                        }
                                                                                               /* Intent intent = new Intent(RegistrationActivity.this, TechnicianAttendanceActivity.class);

                                                                                                startActivity(intent);
                                                                                                finish();*/
                                                                                    }
                                                                                }
                                                                            }
                                                                        } catch (Exception e) {
                                                                            Helper.showAlert(RegistrationActivity.this, "Could not able to login. Try again.");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            @Override
                                                            public void onFailure(Call<ResponseBody> call, Throwable t) {
                                                                Helper.showAlert(RegistrationActivity.this, "Could not able to login. Try again.");
                                                            }
                                                        });
                                                    }
                                                    AppPreferences.setBooleanValue(RegistrationActivity.this, PreferenceKeys.keyIsAdmin, false);
                                                }


                                            }
                                        } else {
                                            Helper.showAlert(RegistrationActivity.this, "Could not able to login. Try again.");
                                        }

                                    } else {
                                        Helper.showAlert(RegistrationActivity.this, "Could not able to login. Try again.");
                                    }
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                    // Helper.showAlert(RegistrationActivity.this,"Internet is not connected");
                                }
                            }
                            hideLoading();
                        } else {
                            hideLoading();
                            Helper.showAlert(RegistrationActivity.this, "Could not able to login, try again");
                        }


                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        findViewById(R.id.btnNext).setClickable(true);
                        findViewById(R.id.btnNext).setEnabled(true);
                        hideLoading();
                        Helper.showAlert(RegistrationActivity.this, "Could not able to Login, try again");
                    }

                });
            }

        } else {
            Helper.showAlert(RegistrationActivity.this, "Internet is not connected");
        }
    }

    private void showdialog() {

        Builder dialogBuilder = new Builder(RegistrationActivity.this);
        LayoutInflater inflater = this.getLayoutInflater();
        final View dialogView = inflater.inflate(R.layout.custom_dialog, null);
        dialogBuilder.setView(dialogView);

        final EditText edt = (EditText) dialogView.findViewById(R.id.mobile_id);

        dialogBuilder.setTitle("Enter Mobile No");
        //dialogBuilder.setMessage("Enter text below");
        dialogBuilder.setPositiveButton("submit", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {

                String getNo = edt.getText().toString();
                if (getNo.isEmpty() || getNo.length() < 10 || !Patterns.PHONE.matcher(getNo).matches()) {
                    edt.setError("Enter Valid Mobile Number");
                } else {
                    edt.setError(null);
                    sendData(getNo);
                }


                //do something with edt.getText().toString();
            }
        });
        dialogBuilder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {
                //pass
            }
        });
        AlertDialog b = dialogBuilder.create();
        b.show();

    }

    private void sendData(String getNo) {
        if (Helper.isConnected(RegistrationActivity.this)) {
            showLoadingDialog(RegistrationActivity.this);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            Call<ResponseBody> register = api.sendMessge("SendMessageToAdmin", getNo,id);
            register.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    if (response != null) {

                    }
                    hideLoading();
                    Helper.showAlert(RegistrationActivity.this, "Our Technician will call you Shortly");


                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(RegistrationActivity.this, "Could not able to register, try again");

                }
            });

        } else {
            Helper.showAlert(RegistrationActivity.this, "Internet is not connected");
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
                                ActivityCompat.requestPermissions(RegistrationActivity.this,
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
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == MY_REQUEST_CODE) {
            if (resultCode != RESULT_OK) {
                // Log.e(TAG, "onActivityResult: app download failed");
            }
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        //Toast.makeText(getApplicationContext(),"Rssumed",Toast.LENGTH_SHORT).show();
        mAppUpdateManager= AppUpdateManagerFactory.create(RegistrationActivity.this);
        // mAppUpdateManager.registerListener(installStateUpdatedListener);
        Task<AppUpdateInfo> appUpdateInfoTask = mAppUpdateManager.getAppUpdateInfo();

        appUpdateInfoTask.addOnSuccessListener(appUpdateInfo -> {
            if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
                    // For a flexible update, use AppUpdateType.FLEXIBLE
                    && appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)) {
                // Request the update.
                try {
                    mAppUpdateManager.startUpdateFlowForResult(
                            // Pass the intent that is returned by 'getAppUpdateInfo()'.
                            appUpdateInfo,
                            // Or 'AppUpdateType.FLEXIBLE' for flexible updates.
                            AppUpdateType.IMMEDIATE,
                            // The current activity making the update request.
                            this,
                            // Include a request code to later monitor this update request.
                            MY_REQUEST_CODE);
                } catch (IntentSender.SendIntentException e) {
                    e.printStackTrace();
                }
            }

        });
    }
}