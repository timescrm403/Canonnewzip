package com.canonnew.ui.joblist;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.Map.Api;
import com.canonnew.Map.Client;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.ExpenseCheck;
import com.canonnew.model.StartTimeModel;
import com.canonnew.model.TrackingModel;
import com.google.android.material.textfield.TextInputEditText;

import java.text.DateFormat;
import java.util.Date;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class TechnicianTravelAllowance1 extends AppCompatActivity implements View.OnClickListener {

    private TextView Start, End, Update,techname,petrolprice1,startpointfinaltxt,startsecond,stoppointtxtfinal,totaldiatancetxt,pricetext,update,todaydate;
    LinearLayout Startlayout, Endlayout, Updatelayout,end;
    Retrofit mClient1;
    Api mApi;
    String jobid,empid,einput,sinput,distance1,cb,price1,check1,app,starttimes,endtimes,rate;
    double price;
    long distance;
    TextInputEditText startinput,endinput;
    boolean callstartdes;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_technician_travel_allowance1);
        jobid="";
        callstartdes=false;
        //jobid = getIntent().getExtras().getString("jobid");
        empid=AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
        init();
    }





    private void init() {
        todaydate=findViewById(R.id.todaydate);
        pricetext=findViewById(R.id.pricetext);
        update=findViewById(R.id.update);
        update.setOnClickListener(this);
        totaldiatancetxt=findViewById(R.id.totaldiatancetxt);
        stoppointtxtfinal=findViewById(R.id.stoppointtxtfinal);
        endinput=findViewById(R.id.endnumber);
        startpointfinaltxt=findViewById(R.id.startpointfinaltxt);
        startsecond=findViewById(R.id.lblReportNumber);
        startinput=findViewById(R.id.startnumbers);
        Start = findViewById(R.id.startpoint);
        Start.setOnClickListener(this);
        End = findViewById(R.id.endpoint);
        End.setOnClickListener(this);
        Startlayout = findViewById(R.id.startreadinglayout);
        Startlayout.setOnClickListener(this);
        Endlayout = findViewById(R.id.stopreadinglayout);
        Endlayout.setOnClickListener(this);
        end = findViewById(R.id.endlayout);
        Updatelayout = findViewById(R.id.finallayout);
        Updatelayout.setOnClickListener(this);
        techname=findViewById(R.id.techname);
        petrolprice1=findViewById(R.id.petrolprice);
        techname.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName).toString());
        rate();
        check();
        String currentDateTimeString = DateFormat.getDateTimeInstance().format(new Date());
        todaydate.setText(currentDateTimeString);






    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.startpoint:
                start();
                break;
            case R.id.endpoint:
                einput = endinput.getText().toString();
                // app= AppPreferences.getStringValue(this, PreferenceKeys.keyCustomerId1).toString();


                if (TextUtils.isEmpty(einput)) {
                    endinput.setError("Please Enter End Point");
                    endinput.requestFocus();
                    return;
                }
                if(einput.equalsIgnoreCase("")|| einput==null){
                    einput="0";

                }
                if(Integer.parseInt(einput)<=Integer.parseInt(starttimes)){

                    Toast.makeText(this, "Endpoint should be greater than Start point", Toast.LENGTH_SHORT).show();
                    return;
                }
                callstartdes=false;
                startdis();

                break;
            case R.id.update:
                update();

                break;
            default:
                break;

        }
    }
    private void newrate() {

        if (Helper.isConnected(this)) {

            mClient1= Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mApi.time1("GetTrackingDetailsSales",empid,jobid,id).enqueue( new Callback<StartTimeModel>(){
                @Override
                public void onResponse(Call<StartTimeModel> call, Response<StartTimeModel> response) {

                    cb = response.body().getTrackingDetails().get(0).getRate().toString();
                    petrolprice1.setText(cb);

                }
                @Override
                public void onFailure(Call<StartTimeModel> call, Throwable t) {
                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }
    private void rate() {

        if (Helper.isConnected(this)) {
            mClient1= Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mApi.gettracking("GetTrackingRate",id).enqueue( new Callback<TrackingModel>(){
                @Override
                public void onResponse(Call<TrackingModel> call, Response<TrackingModel> response) {


                    cb = response.body().getTrackingRate().get(0).getAttValue().toString();
                    petrolprice1.setText(cb);
                }
                @Override
                public void onFailure(Call<TrackingModel> call, Throwable t) {
                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }



    private void start() {


        sinput=startinput.getText().toString();
        starttimes=sinput;
        AppPreferences.setStringValue(TechnicianTravelAllowance1.this, PreferenceKeys.keyCustomerId1, sinput);
        app= AppPreferences.getStringValue(this, PreferenceKeys.keyCustomerId1).toString();

        if (TextUtils.isEmpty(sinput)) {
            startinput.setError("Please Enter Start Point");
            startinput.requestFocus();
            return;
        }

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            mClient1= Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mApi.start1("StartTracking",empid,sinput,jobid,id).enqueue( new Callback<ResponseBody>(){
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    hideLoading();

                    Startlayout.setVisibility(View.GONE);
                    Endlayout.setVisibility(View.VISIBLE);
                    startpointfinaltxt.setText(app);
                    startsecond.setText(app);
                    end.setVisibility(View.VISIBLE);
                    Toast.makeText(TechnicianTravelAllowance1.this, "Start Time Updated", Toast.LENGTH_SHORT).show();

                }
                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void end(String value) {


        einput = endinput.getText().toString();
        // app= AppPreferences.getStringValue(this, PreferenceKeys.keyCustomerId1).toString();
        app=starttimes;

        if (TextUtils.isEmpty(einput)) {
            endinput.setError("Please Enter End Point");
            endinput.requestFocus();
            return;
        }
        Endlayout.setVisibility(View.GONE);
        Updatelayout.setVisibility(View.VISIBLE);
        end.setVisibility(View.GONE);
        stoppointtxtfinal.setText(einput);
        startpointfinaltxt.setText(app);
        distance=Long.parseLong(einput)-Long.parseLong(app);
        distance1=Long.toString(distance);
        //Toast.makeText(getApplicationContext(),distance1,Toast.LENGTH_SHORT).show();
        price=distance*Double.valueOf(value);
        price1=Double.toString(price);
        pricetext.setText(price1);
        totaldiatancetxt.setText(distance1);
        //Toast.makeText(getApplicationContext(),price1,Toast.LENGTH_SHORT).show();
    }

    private void update() {
        showLoadingDialog(this);

        if (Helper.isConnected(this)) {
            showLoadingDialog(TechnicianTravelAllowance1.this);
            mClient1= Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mApi.update1("StopTracking",empid,einput,jobid,cb,price1,distance1,id).enqueue( new Callback<ResponseBody>(){
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    hideLoading();

                    Toast.makeText(TechnicianTravelAllowance1.this, " Updated", Toast.LENGTH_SHORT).show();
                    setResult(Activity.RESULT_OK);
                    finish();
                }
                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void check() {
        showLoadingDialog(this);

        if (Helper.isConnected(this)) {
            mClient1= Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mApi.check("OnTracking",empid,jobid,id).enqueue( new Callback<ExpenseCheck>(){
                @Override
                public void onResponse(Call<ExpenseCheck> call, Response<ExpenseCheck> response) {
                    hideLoading();
                    check1 = response.body().getStatus().toString();
                    if(check1=="true"){
                        hideLoading();
                        callstartdes=true;
                        startdis();
                       // Toast.makeText(TechnicianTravelAllowance1.this, "jhjj", Toast.LENGTH_SHORT).show();
                       /* Startlayout.setVisibility(View.GONE);
                        Endlayout.setVisibility(View.VISIBLE);
                        end.setVisibility(View.VISIBLE);*/

                    }else{
                        Startlayout.setVisibility(View.VISIBLE);
                        Endlayout.setVisibility(View.GONE);
                        end.setVisibility(View.GONE);



                    }


                }
                @Override
                public void onFailure(Call<ExpenseCheck> call, Throwable t) {
                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void startdis() {


        if (Helper.isConnected(this)) {
            mClient1= Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            showLoadingDialog(this);
            mApi.time("GetTrackingDetails",empid,jobid,id).enqueue( new Callback<StartTimeModel>(){
                @Override
                public void onResponse(Call<StartTimeModel> call, Response<StartTimeModel> response) {
                    hideLoading();

                    starttimes = response.body().getTrackingDetails().get(0).getReadingStart().toString();
                    rate = response.body().getTrackingDetails().get(0).getRate().toString();
                    endtimes = response.body().getTrackingDetails().get(0).getReadingEnd().toString();
                   // Toast.makeText(TechnicianTravelAllowance1.this, endtimes, Toast.LENGTH_SHORT).show();
                    if(Integer.parseInt(endtimes)>0){
                        Startlayout.setVisibility(View.GONE);
                        Endlayout.setVisibility(View.GONE);
                        end.setVisibility(View.GONE);
                        Updatelayout.setVisibility(View.VISIBLE);
                        endinput.setText(endtimes);
                        callstartdes=false;
                        end(rate);
                        update.setVisibility(View.GONE);
                    }else if(callstartdes){
                        Startlayout.setVisibility(View.GONE);
                        Endlayout.setVisibility(View.VISIBLE);
                        end.setVisibility(View.VISIBLE);
                        Updatelayout.setVisibility(View.GONE);
                    }else{
                        end(cb);
                    }

                }
                @Override
                public void onFailure(Call<StartTimeModel> call, Throwable t) {
                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }


}
