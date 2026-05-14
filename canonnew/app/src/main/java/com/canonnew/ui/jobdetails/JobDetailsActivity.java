package com.canonnew.ui.jobdetails;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.ui.BaseAppcompatActivty;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;



public class JobDetailsActivity extends BaseAppcompatActivty implements View.OnClickListener{
    private  TextView txtStatus,techniciannane,txtSerial,txtModel,txtServiceType,txtDescript,txtObservation,txtAction,txtAssigned,txtCommited,txtComplete,txtReport;
    private String status="open";
    private CardView card1,card2,card3;
    private Animation animation;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_details);
        animation = AnimationUtils.loadAnimation(this, R.anim.uptodown);
        card1 = findViewById(R.id.cardView);
        card2 = findViewById(R.id.cardView1);
        card3 = findViewById(R.id.cardView2);
        card1.setAnimation(animation);
        card2.setAnimation(animation);
        card3.setAnimation(animation);
        txtStatus = findViewById(R.id.jsts);
        techniciannane = findViewById(R.id.technicianname);
        txtSerial = findViewById(R.id.esno);
        txtModel = findViewById(R.id.emno);
        txtServiceType = findViewById(R.id.typsrvc);
        txtDescript = findViewById(R.id.des);
        txtObservation = findViewById(R.id.obs);
        txtAction = findViewById(R.id.action);
        txtAssigned = findViewById(R.id.adate);
        txtCommited = findViewById(R.id.comdate);
        txtComplete = findViewById(R.id.cdate);
        txtReport = findViewById(R.id.reportno);
        description = getIntent().getExtras().getString("jobdescription");
        getJobDetails();
    }
    String jobId,description;
    public void getJobDetails() {
        try {
            if (Helper.isConnected(this)) {
                showLoadingDialog(this);
                jobId = getIntent().getExtras().getString("jobid");
               // Toast.makeText(getApplicationContext(),jobId,Toast.LENGTH_SHORT).show();
                API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
                String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

                Call<ResponseBody> call = api.getJobbranchDetails("GetMachineDetails", jobId,id,branchid);
                call.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        if (response != null && response.body() != null) {
                            String responseMessage = Helper.fromStream(response.body().byteStream());
                            if (Helper.isValidJSONFormat(responseMessage)) {
                                try {
                                    JSONObject jsonObject = new JSONObject(responseMessage);
                                    if (jsonObject.has("MachineDetails")) {
                                        JSONArray customerArray = jsonObject.getJSONArray("MachineDetails");
                                        if (customerArray.length() > 0) {
                                            JSONObject techObj = customerArray.getJSONObject(0);
                                            if (techObj.has("MachineId")) {
                                                status = techObj.getString("StatusId");
                                                techniciannane.setText(techObj.getString("Technician"));
                                                if (status.equals("31")){

                                                    txtStatus.setText("Completed");

                                                }else if(status.equals("1")){
                                                    txtStatus.setText("Open");

                                                }
                                                else if(status.equals("12")){
                                                    txtStatus.setText("In-Progress");
                                                }
                                                else if(status.equals("2")){
                                                    txtStatus.setText("Re-open");
                                                }
                                                else if(status.equals("3")){
                                                    txtStatus.setText("Redated");
                                                }
                                                else if(status.equals("11")){
                                                    txtStatus.setText("Allocated");
                                                }
                                                else if(status.equals("98")){
                                                    txtStatus.setText("Cancelled");
                                                }
                                                else if(status.equals("99")){
                                                    txtStatus.setText("Closed");
                                                }
                                                else if(status.equals("10")){
                                                    txtStatus.setText("Estimation");
                                                }
                                                txtSerial.setText(""+techObj.getString("SerialNum"));
                                                txtModel.setText(""+techObj.getString("ModelName"));
                                                txtServiceType.setText(""+techObj.getString("TypeofService"));
                                                txtDescript.setText(""+techObj.getString("Description"));
                                                txtObservation.setText(""+techObj.getString("Observation"));
                                                txtAction.setText(""+techObj.getString("ActionTaken"));
                                                txtAssigned.setText(""+techObj.getString("InstallationDate"));
                                                txtCommited.setText(""+techObj.getString("CommittedOn"));
                                                txtComplete.setText(""+techObj.getString("Updated"));
                                                txtReport.setText(""+techObj.getString("ReportNumber"));
                                           }
                                        }
                                    }
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                        hideLoading();
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        hideLoading();
                    }
                });
            } else {
                Helper.showAlert(this, "Internet is not connected");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public void onClick(View view) {
        switch (view.getId()){
            // case R.id.btnViewInvoice:
//                Intent intent = new Intent(this, ViewInvoiceActivity.class);
//                intent.putExtra("jobId", jobId);
//                startActivity(intent);
            //  new DownloadFile(jobId, this).execute();
            //  break;
            default:
                break;
        }
    }
    public void onBackPressed() {

        setResult(Activity.RESULT_CANCELED);
        finish();
    }
}