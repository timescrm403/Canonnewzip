package com.canonnew.ui.admin;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.GetAdminLocations;
import com.canonnew.ui.admin.adapter.AdminIndividualDetailAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class AdminIndividualDetails extends AppCompatActivity implements View.OnClickListener {
    private  String empid="";
    private RecyclerView recyclerView;
    private AdminIndividualDetailAdapter adapter;
    private ArrayList<GetAdminLocations.LoginHistory> jobs = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_individual_details);
        empid = getIntent().getExtras().getString("empid");
        recyclerView = findViewById(R.id.recyclerView);
        getAdminLocations(empid);
    }

    private void getAdminLocations(String empid) {

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            Call<GetAdminLocations> call = api.getbranchAdminIndividualLocations("GetTechLoginHistoryR",empid,id,branchid);
            call.enqueue(new Callback<GetAdminLocations>() {
                @Override
                public void onResponse(Call<GetAdminLocations> call, Response<GetAdminLocations> response) {
                    GetAdminLocations getlocation = response.body();

                    try {
                        if (response.body() != null) {
                            jobs.addAll(getlocation.getLoginHistory());
                            show();

                        }
                        hideLoading();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(Call<GetAdminLocations> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(AdminIndividualDetails.this, "There Is No Data For This Technician");
                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void show() {
        LinearLayoutManager manager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new AdminIndividualDetailAdapter(this, jobs,this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {

    }
}
