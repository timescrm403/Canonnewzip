package com.canonnew.ui.joblist.updatejob;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.appcompat.app.AlertDialog;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.JobInfoData;
import com.canonnew.ui.BaseAppcompatActivty;
import com.canonnew.ui.createjob.DatePickerFragment;
import com.canonnew.ui.joblist.InvoiceActivity;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.text.SimpleDateFormat;
import java.util.Date;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by satheeshkumar on 29/01/18.
 * Copyright Indyzen Inc, 2018
 */

public class UpdateJobActivity extends BaseAppcompatActivty implements View.OnClickListener {

    private TextView lblVisitDate;
    private TextView lblCompleteDate;
    private LinearLayout lnrVisitDate;
    private LinearLayout lnrCompleteDate;
    private Spinner spinReason;
    private Spinner spinStatus;
    private EditText txtReportNumber;
    private EditText txtCustomerFeedback;
    private EditText txtTechnicianFeedback;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_update);

        lblVisitDate = findViewById(R.id.lblVisitDate);
        lblCompleteDate = findViewById(R.id.lblCompleteDate);
        lnrVisitDate = findViewById(R.id.lnrVisitDate);
        lnrCompleteDate = findViewById(R.id.lnrCompleteDate);
        spinReason = findViewById(R.id.spinReason);
        spinStatus = findViewById(R.id.spinStatus);
        txtReportNumber = findViewById(R.id.txtReportNumber);
        txtCustomerFeedback = findViewById(R.id.txtCustomerFeedback);
        txtTechnicianFeedback = findViewById(R.id.txtTechnicianFeedback);
        findViewById(R.id.btnUpdate).setOnClickListener(this);
        lnrCompleteDate.setOnClickListener(this);
        lnrVisitDate.setOnClickListener(this);

        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        lblVisitDate.setText(simpleDateFormat.format(date));
        lblCompleteDate.setText(simpleDateFormat.format(date));

        getJobDetails();

//        ArrayAdapter<String> reasonAdapter = new ArrayAdapter<String>(this, R.layout.inflate_adapter, getResources().getStringArray(R.array.reason));
//        spinReason.setAdapter(reasonAdapter);
//
//        ArrayAdapter<String> statusdapter = new ArrayAdapter<String>(this, R.layout.inflate_adapter, getResources().getStringArray(R.array.status));
//        spinStatus.setAdapter(statusdapter);

    }

    String jobid = "";

    private void getJobDetails(){
        showLoadingDialog(this);
        jobid = getIntent().getExtras().getString("jobid");
        API api = RestAdapter.getInstance().getRetrofit().create(API.class);
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        Call<JobInfoData> call = api.getJobInfo("GetJobDetails", jobid,id);
        call.enqueue(new Callback<JobInfoData>() {
            @Override
            public void onResponse(Call<JobInfoData> call, Response<JobInfoData> response) {
                try {
                    if (response != null) {
                        JobInfoData details = response.body();
                        txtCustomerFeedback.setText(details.JobInfo.get(0).CustomerFeedBack);
                        txtTechnicianFeedback.setText(details.JobInfo.get(0).TechnicianFeedBack);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                hideLoading();
            }

            @Override
            public void onFailure(Call<JobInfoData> call, Throwable t) {
                hideLoading();
            }
        });
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnUpdate:
                String reportNumber = txtReportNumber.getText().toString().trim();
                String custFeedBack = txtCustomerFeedback.getText().toString().trim();
                String techFeedback = txtTechnicianFeedback.getText().toString().trim();
                String reason = getResources().getStringArray(R.array.reason)[spinReason.getSelectedItemPosition()];
                int status = getResources().getIntArray(R.array.status)[spinStatus.getSelectedItemPosition()];
                String visitDate = lblVisitDate.getText().toString().trim();
                String completeDate = lblCompleteDate.getText().toString().trim();


                Bundle bundle = getIntent().getExtras();
                if (bundle != null) {
                    jobid = bundle.getString("jobid");
                }
                if (TextUtils.isEmpty(reportNumber)) {
                    txtReportNumber.setError("Please enter report number");
                    return;
                }

//                if (TextUtils.isEmpty(custFeedBack)) {
//                    txtCustomerFeedback.setError("Please enter customer feedback");
//                    return;
//                }
//
//                if (TextUtils.isEmpty(techFeedback)) {
//                    txtTechnicianFeedback.setError("Please enter technician feedback");
//                    return;
//                }

                if (visitDate.contains("yyyy")) {
                    Helper.showAlert(this, "Please choose visit date");
                    return;
                }

                if (completeDate.contains("yyyy")) {
                    Helper.showAlert(this, "Please choose complete date");
                    return;
                }

                showLoadingDialog(this);

                API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

                Call<ResponseBody> call = api.updateJosDetails("UpdateJobStatus", jobid, status, reportNumber,
                        visitDate, custFeedBack, techFeedback, completeDate, reason,id);
                call.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        hideLoading();

                        Toast.makeText(UpdateJobActivity.this, "JOB status updated", Toast.LENGTH_LONG).show();
                        if (status == 31){
                            AlertDialog.Builder builder = new AlertDialog.Builder(UpdateJobActivity.this, R.style.AppTheme_Dialog_Dark);
                            builder.setTitle("Confirm");
                            builder.setMessage("DO YOU WANT TO RAISE INVOICE?");
                            builder.setPositiveButton("YES", (dialogInterface, i) -> {
                                dialogInterface.cancel();
                                Intent intent = new Intent(UpdateJobActivity.this, InvoiceActivity.class);
                                intent.putExtra("jobid", jobid);
                                startActivityForResult(intent, 123);
                            });
                            builder.setNegativeButton("NO", (dialogInterface, i) -> {
                                setResult(RESULT_OK);
                                finish();
                            });
                            builder.create().show();
                        }else{
                            setResult(RESULT_OK);
                            finish();
                        }
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        hideLoading();
                        Toast.makeText(UpdateJobActivity.this, "JOB status could not updated", Toast.LENGTH_LONG).show();
                    }
                });
                break;
            case R.id.lnrVisitDate:
                DialogFragment newFragment = new DatePickerFragment(lblVisitDate);
                newFragment.show(getSupportFragmentManager(), "datePicker");
                break;
            case R.id.lnrCompleteDate:
                newFragment = new DatePickerFragment(lblCompleteDate);
                newFragment.show(getSupportFragmentManager(), "datePicker");
                break;
            default:
                break;
        }
    }
    private void callWebService(String mobile, String msgText) {
        if (Helper.isConnected(this)) {
            API api = RestAdapter.getInstance().getRetrofitSms().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<ResponseBody> sms = api.getSms("20074459", "nndrbp", "TIMESS", mobile, msgText);

            sms.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    Log.e("RESPONSE","RESPONSE "+response.body());
                    Toast.makeText(UpdateJobActivity.this, "Message sent to the customer.", Toast.LENGTH_LONG).show();

                }
                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    Helper.showAlert(UpdateJobActivity.this, "Could not able to send message");
                }
            });

        }else {
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        setResult(RESULT_OK);
        finish();
    }
}
