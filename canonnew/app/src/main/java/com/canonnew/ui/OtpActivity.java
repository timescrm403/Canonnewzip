package com.canonnew.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import androidx.appcompat.widget.AppCompatButton;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.ui.admin.joblist.AdminJobHomeActivity;
import com.canonnew.ui.joblist.TechnicianJobHomeActivity;
import com.canonnew.ui.machinelist.MachineListActivity;
import com.canonnew.util.BundleKeys;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.Random;
import java.util.regex.Pattern;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OtpActivity extends BaseAppcompatActivty implements View.OnClickListener{

    private TextInputEditText txtOtp;
    private AppCompatButton btnLogin;
    private LinearLayout lytRoot;
    private Intent intent;
    private Bundle bundle;
    String mobile;
    String from;
    boolean isOtpValidated = false;
    String strOtpValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);
        initialize();
    }

    private void initialize() {
        intent = getIntent();
        bundle = intent.getExtras();
        if ( bundle != null && bundle.containsKey("mobile")){
            mobile = bundle.getString("mobile");
            if (bundle.containsKey("from")){
                from = bundle.getString("from");
            }
        }
        txtOtp = findViewById(R.id.txtOtp);
        btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(this);
        lytRoot = findViewById(R.id.lytRoot);

        String otpChar = from == null ? AppPreferences.getStringValue(OtpActivity.this, PreferenceKeys.keyCustomerId).substring(0,6) : mobile.substring(0,6);

        Random rnd = new Random();
        int otpValue = 100000 + rnd.nextInt(900000);
        strOtpValue = ""+otpValue;
        callWebService(mobile, "your otp is "+
                strOtpValue);

    }


    @Override
    protected void onResume() {
        super.onResume();
        IntentFilter smsFilter = new IntentFilter(BundleKeys.otpVerify);
//        smsFilter.addAction(BundleKeys.otpVerify);
        registerReceiver(smsReceiver, smsFilter);
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(smsReceiver);
    }

    private BroadcastReceiver smsReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            Pattern p = Pattern.compile("(|^)\\d{14}");
            Bundle bundle = intent.getExtras();
            if (bundle != null) {
                if (bundle.getString(BundleKeys.otpMsg) != null) {
                    String msgBody = bundle.getString(BundleKeys.otpMsg);
                    Snackbar.make(lytRoot, msgBody, Snackbar.LENGTH_LONG).show();
//                    Matcher m = p.matcher(msgBody);
//                    if (m.find()) {
//                        txtOtp.setText(m.group(0));
//                    }
                    txtOtp.setText(msgBody.replace("your otp is ", ""));
                }
            }
        }
    };

    private void callWebService(String mobile, String msgText) {
        if (Helper.isConnected(this)) {
            API api = RestAdapter.getInstance().getRetrofitSms().create(API.class);
            showLoadingDialog(this);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<ResponseBody> sms = api.getSms("20074459", "nndrbp", "TIMESS", mobile, msgText);

            sms.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    Log.e("RESPONSE","RESPONSE "+response.body());
                    hideLoading();
                    Toast.makeText(OtpActivity.this, "OTP successfull", Toast.LENGTH_LONG).show();

                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(OtpActivity.this, "Could not able to grt OTP, try again");

                }
            });

        }else {
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.btnLogin:
                String otp = txtOtp.getText().toString().trim();
                if (TextUtils.isEmpty(otp)){
                    txtOtp.setError("Please enter OTP");
                    txtOtp.requestFocus();
                    return;
                }

                if (from != null && strOtpValue.equalsIgnoreCase(otp)){
                    isOtpValidated = true;
                    if (AppPreferences.getBooleanValue(this, PreferenceKeys.keyIsAdmin)){
                        Intent intent = new Intent(OtpActivity.this, AdminJobHomeActivity.class);
                        startActivity(intent);
                        finish();
                    }else{
                        Intent intent = new Intent(OtpActivity.this, TechnicianJobHomeActivity.class);
                        startActivity(intent);
                        finish();
                    }

                }else if (strOtpValue.equalsIgnoreCase(otp)){
                    isOtpValidated = true;
                    Intent intent = new Intent(OtpActivity.this, MachineListActivity.class);
                    startActivity(intent);
                    finish();
                }else {
                    Helper.showAlert(this, "OTP is not matched");
                }

                break;
                default:
                    break;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (!isOtpValidated){
            AppPreferences.clearPreferences(this);
        }
    }
}
