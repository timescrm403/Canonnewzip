package com.canonnew.ui;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;

import androidx.annotation.Nullable;

import android.text.TextUtils;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.canonnew.ChooseDesignationActivity;
import com.canonnew.LocationUpdatesService;
import com.canonnew.MainActivity;
import com.canonnew.Map.AdminbranchActivity;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.ui.admin.AdminStartActivity;
import com.canonnew.ui.joblist.TechnicianJobHomeActivity;
import com.canonnew.ui.joblist.techsales.TechSalesActivity;
import com.canonnew.ui.machinelist.ClientViewActivity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


public class SplashActivity extends Activity {

    LinearLayout l1;
    Animation anime, downtoup;
    Date strDate = null;
    Date strDate1 = null;
    String currentTime, currentdate;
    private static final String TAG = TechnicianJobHomeActivity.class.getSimpleName();
    // Used in checking for runtime permissions.
    private static final int REQUEST_PERMISSIONS_REQUEST_CODE = 34;

    // The BroadcastReceiver used to listen from broadcasts from the service.
    // private TechnicianJobHomeActivity.MyReceiver myReceiver;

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

        if (!isTaskRoot()) {
            finish();
            return;
        }
        setContentView(R.layout.activity_spalsh);
        l1 = (LinearLayout) findViewById(R.id.linear1);
        anime = AnimationUtils.loadAnimation(this, R.anim.uptodown);
        downtoup = AnimationUtils.loadAnimation(this, R.anim.downtoup);
        l1.setAnimation(downtoup);
        currentTime = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());
        currentdate = new SimpleDateFormat("dd/MM/yyyy ", Locale.getDefault()).format(new Date());
        // AppPreferences.setStringValue(getApplicationContext(),PreferenceKeys.keyisPreviousdate,"09/09/2020");
        // Toast.makeText(getApplicationContext(),currentTime,Toast.LENGTH_LONG).show();
        new Handler().postDelayed(() -> {

            if (AppPreferences.getBooleanValue(SplashActivity.this, PreferenceKeys.keyIsAdmin)) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                String valid_until = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisPreviousdate);

                try {
                    strDate = sdf.parse(valid_until);
                    strDate1 = sdf.parse(currentdate);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                if (strDate1.after(strDate)) {
                    Intent intent = new Intent(getApplicationContext(), ChooseDesignationActivity.class);
                    // intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    mService.removeLocationUpdates();
                    AppPreferences.clearPreferences(getApplicationContext());
                    startActivity(intent);
                    finish();
                    AppPreferences.setBooleanValue(getApplicationContext(), PreferenceKeys.keyisEvening, false);

                    // Toast.makeText(getApplicationContext(),"currentTime",Toast.LENGTH_LONG).show();
                    return;
                }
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
                        if (AppPreferences.getBooleanValue(getApplicationContext(), PreferenceKeys.keylocationon)) {
                            Intent intent = new Intent(SplashActivity.this, AdminStartActivity.class);
                            startActivity(intent);
                            finish();

                        } else {
                            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                            startActivity(intent);
                            finish();
                        }
                    }

                } else {

                    if (AppPreferences.getBooleanValue(getApplicationContext(), PreferenceKeys.keylocationon)) {
                        Intent intent = new Intent(SplashActivity.this, AdminStartActivity.class);
                        // Toast.makeText(getApplicationContext(),String.valueOf(currentTime.compareTo(currentdate+"15:34")),Toast.LENGTH_LONG).show();
                        startActivity(intent);
                        finish();
                    } else {
                        Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                        startActivity(intent);
                        finish();
                    }
                }
            } else if (AppPreferences.getBooleanValue(SplashActivity.this, PreferenceKeys.keyIsSuperAdmin)) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                String valid_until = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisPreviousdate);

                try {
                    strDate = sdf.parse(valid_until);
                    strDate1 = sdf.parse(currentdate);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                if (strDate1.after(strDate)) {
                    Intent intent = new Intent(getApplicationContext(), ChooseDesignationActivity.class);
                    // intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    mService.removeLocationUpdates();
                    AppPreferences.clearPreferences(getApplicationContext());
                    startActivity(intent);
                    finish();
                    AppPreferences.setBooleanValue(getApplicationContext(), PreferenceKeys.keyisEvening, false);

                    // Toast.makeText(getApplicationContext(),"currentTime",Toast.LENGTH_LONG).show();
                    return;
                }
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
                        if (AppPreferences.getBooleanValue(getApplicationContext(), PreferenceKeys.keylocationon)) {
                            Intent intent = new Intent(SplashActivity.this, AdminbranchActivity.class);
                            startActivity(intent);
                            finish();

                        } else {
                            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                            startActivity(intent);
                            finish();
                        }
                    }

                } else {

                    if (AppPreferences.getBooleanValue(getApplicationContext(), PreferenceKeys.keylocationon)) {
                        Intent intent = new Intent(SplashActivity.this, AdminbranchActivity.class);
                        // Toast.makeText(getApplicationContext(),String.valueOf(currentTime.compareTo(currentdate+"15:34")),Toast.LENGTH_LONG).show();
                        startActivity(intent);
                        finish();
                    } else {
                        Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                        startActivity(intent);
                        finish();
                    }
                }
            }


            else if (!TextUtils.isEmpty(AppPreferences.getStringValue(SplashActivity.this, PreferenceKeys.keyEmpId))) {
                if (AppPreferences.getBooleanValue(SplashActivity.this, PreferenceKeys.keyisSales)) {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    String valid_until = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisPreviousdate);

                    try {
                        strDate = sdf.parse(valid_until);
                        strDate1 = sdf.parse(currentdate);
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                    if (strDate1.after(strDate)) {
                        Intent intent = new Intent(getApplicationContext(), ChooseDesignationActivity.class);
                        // intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        mService.removeLocationUpdates();
                        AppPreferences.clearPreferences(getApplicationContext());
                        startActivity(intent);
                        finish();
                        AppPreferences.setBooleanValue(getApplicationContext(), PreferenceKeys.keyisEvening, false);

                        // Toast.makeText(getApplicationContext(),"currentTime",Toast.LENGTH_LONG).show();
                        return;
                    }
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
                            if (AppPreferences.getBooleanValue(getApplicationContext(), PreferenceKeys.keylocationon)) {
                                Intent intent = new Intent(SplashActivity.this, TechSalesActivity.class);
                                startActivity(intent);
                                finish();

                            } else {
                                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                                startActivity(intent);
                                finish();
                            }
                        }

                    } else {

                        if (AppPreferences.getBooleanValue(getApplicationContext(), PreferenceKeys.keylocationon)) {
                            Intent intent = new Intent(SplashActivity.this, TechSalesActivity.class);
                            // Toast.makeText(getApplicationContext(),String.valueOf(currentTime.compareTo(currentdate+"15:34")),Toast.LENGTH_LONG).show();
                            startActivity(intent);
                            finish();
                        } else {
                            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                            startActivity(intent);
                            finish();
                        }
                    }
                } else {

                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                    String valid_until = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisPreviousdate);

                    try {
                        strDate = sdf.parse(valid_until);
                        strDate1 = sdf.parse(currentdate);
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                    if (strDate1.after(strDate)) {
                        Intent intent = new Intent(getApplicationContext(), ChooseDesignationActivity.class);
                        // intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        mService.removeLocationUpdates();
                        AppPreferences.clearPreferences(getApplicationContext());
                        startActivity(intent);
                        finish();
                        AppPreferences.setBooleanValue(getApplicationContext(), PreferenceKeys.keyisEvening, false);

                        // Toast.makeText(getApplicationContext(),"currentTime",Toast.LENGTH_LONG).show();
                        return;
                    }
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
                            if (AppPreferences.getBooleanValue(getApplicationContext(), PreferenceKeys.keylocationon)) {
                                // Toast.makeText(getApplicationContext(),"jhj",Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(SplashActivity.this, TechnicianJobHomeActivity.class);
                                startActivity(intent);
                                finish();

                            } else {
                                //  Toast.makeText(getApplicationContext(),"jhj",Toast.LENGTH_LONG).show();
                                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                                startActivity(intent);
                                finish();
                            }
                        }

                    } else {
                        if (AppPreferences.getBooleanValue(getApplicationContext(), PreferenceKeys.keylocationon)) {
                            Intent intent = new Intent(SplashActivity.this, TechnicianJobHomeActivity.class);
                            startActivity(intent);
                            finish();

                        } else {
                            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                            startActivity(intent);
                            finish();
                        }

                    }
                }
            } else if (AppPreferences.getBooleanValue(SplashActivity.this, PreferenceKeys.clientLoggedIn)) {
                Intent intent = new Intent(SplashActivity.this, ClientViewActivity.class);
                startActivity(intent);
                finish();
            } else {
                Intent intent = new Intent(SplashActivity.this, ChooseDesignationActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);

                finish();
                // Toast.makeText(getApplicationContext(),"hi",Toast.LENGTH_SHORT).show();
            }
        }, 2000);

    }

    @Override
    protected void onStart() {
        super.onStart();
        bindService(new Intent(this, LocationUpdatesService.class), mServiceConnection,
                Context.BIND_AUTO_CREATE);
    }

    @Override
    protected void onResume() {
        super.onResume();

    }

    @Override
    protected void onPause() {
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

        super.onStop();
    }

}
