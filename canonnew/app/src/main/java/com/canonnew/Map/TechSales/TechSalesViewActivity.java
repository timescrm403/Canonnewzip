package com.canonnew.Map.TechSales;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.animation.Animation;
import android.widget.TextView;

import com.canonnew.Map.ViewModel;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.ui.BaseAppcompatActivty;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class TechSalesViewActivity extends AppCompatActivity {
    TextView txtStatus,txtSerial,txtModel,txtServiceType,txtDescript,txtObservation,txtAction,txtAssigned,txtCommited,txtComplete,txtReport,customerfeedback;
    String status="open";
    CardView card1,card2,card3;
    Animation animation;
    RecyclerView recyclerView;
    ArrayList<ViewModel.OpenAppoinment> jobs;
    CompletedViewAdapter adapter;
    @Override
    public void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        setContentView(R.layout.compelted_view);
        recyclerView = findViewById(R.id.recyclerView);


        getJobDetails();
    }
    String jobId;
    private void getJobDetails() {
        try {
            if (Helper.isConnected(this)) {
                showLoadingDialog(this);
               //String jobId="2024102019026";
               jobId = getIntent().getExtras().getString("jobid");
              //  Toast.makeText(getApplicationContext(),jobId,Toast.LENGTH_SHORT).show();

                API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
                String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

                Call<ViewModel> call = api.getJobDetailsbranch("GetAppoinmentDetails", jobId,id,branchid);
                call.enqueue(new Callback<ViewModel>() {
                    @Override
                    public void onResponse(Call<ViewModel> call, Response<ViewModel> response) {

                        try {
                            if (response != null) {
                                ViewModel jobList = response.body();
                                jobs = new ArrayList<>();
                                if (jobList.getOpenAppoinments() != null) {
                                    jobs.addAll(jobList.getOpenAppoinments());
                                    show();
                                }}

                            BaseAppcompatActivty.hideLoading();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void onFailure(Call<ViewModel> call, Throwable t) {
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
    private void show() {
        LinearLayoutManager manager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new CompletedViewAdapter(getApplicationContext(), jobs);
        recyclerView.setAdapter(adapter);
    }

}
