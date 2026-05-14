package com.canonnew.ui.admin;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.Admin;
import com.canonnew.ui.admin.adapter.SuperAdminLocationAdapter;
import com.canonnew.ui.admin.joblist.AdminJobHomeActivity;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class SuperAdminHomeActivity extends AppCompatActivity implements View.OnClickListener {
    private RecyclerView recyclerView;
    private SuperAdminLocationAdapter adapter;
    String empid="";
    Button next;
    private ArrayList<Admin.TechnicationList> jobs = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_super_admin_home);
        Bundle bundle = getIntent().getExtras();
        // empid=AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId);
        init();

    }

    private void init() {

        recyclerView = findViewById(R.id.recyclerView);
        next=(Button)findViewById(R.id.next);


        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SuperAdminHomeActivity.this, AdminJobHomeActivity.class);
                // Bundle bundle = new Bundle();

//Add your data to bundle
                //   bundle.putString("empid",empid);

//Add the bundle to the intent
                //   intent.putExtras(bundle);
                // intent.putExtra("empid",empid);
                startActivity(intent);
            }
        });
        getAdminLocations();

    }

    private void getAdminLocations() {

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            Call<Admin> call = api.getAdminLocationsbranch("GetTechnicationListWithAdmin",id,branchid);
            call.enqueue(new Callback<Admin>() {
                @Override
                public void onResponse(Call<Admin> call, Response<Admin> response) {
                  Admin getlocation = response.body();

                    try {
                        if (response != null) {
                            jobs.addAll(getlocation.getTechnicationList());
                            show();

                        }
                        hideLoading();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(Call<Admin> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(SuperAdminHomeActivity.this, "Try Again");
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
        adapter = new SuperAdminLocationAdapter(this, jobs,this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.linear:
                Admin.TechnicationList jobs1 = ( Admin.TechnicationList) v.getTag();
                Intent intent2 = new Intent(this, AdminIndividualDetails.class);
                intent2.putExtra("empid", jobs1.empid);
                startActivity(intent2);
                //Toast.makeText(getApplicationContext(),jobs1.empid,Toast.LENGTH_SHORT).show();
                break;
            default:
                break;
        }

    }
}