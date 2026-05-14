package com.canonnew.Map;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.ui.BaseAppcompatActivty;
import com.canonnew.R;

import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;


public class SuperAdminSales extends AppCompatActivity implements View.OnClickListener {
    private RecyclerView recyclerView;
    private SuperAdminSalesAdapter adapter;
    String empid="";
    Button next;
    Api mApi;
    Retrofit mClient1;
    private ArrayList<Salesmodel.SalesEmployee> jobs ;
    Toolbar t1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView( R.layout.activity_super_admin_sales);
        Bundle bundle = getIntent().getExtras();
        //  empid=AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId);
        //init();
        recyclerView = findViewById(R.id.recyclerView);
        t1 =  findViewById(R.id.toolbar);
        t1.setTitle("");
        setSupportActionBar(t1);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);

        getAdminLocations();

    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch(item.getItemId()){
            case android.R.id.home:
                setResult(Activity.RESULT_OK);
                finish();
                break;

        }
        return true;
    }

    /*private void init() {

        recyclerView = findViewById(R.id.recyclerView);
        next=(Button)findViewById(R.id.next);


        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SuperAdminHome.this, AdminDashboardActivity.class);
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

    }*/

    private void getAdminLocations() {

        if (Helper.isConnected(this)) {
            BaseAppcompatActivty.showLoadingDialog(this);
            //String empid="1";
            mClient1=Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            mApi.getTechnicianbranchList("GetSalesEmployeesWithAdmin",id,branchid).enqueue( new Callback<Salesmodel>(){
                @Override
                public void onResponse(Call<Salesmodel> call,Response<Salesmodel> response) {
                    try {
                        if (response != null) {
                            Salesmodel jobList = response.body();
                            jobs = new ArrayList<>();
                            if (jobList.getSalesEmployees() != null) {
                                jobs.addAll(jobList.getSalesEmployees());
                                show();
                            }}

                        BaseAppcompatActivty.hideLoading();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                }

                @Override
                public void onFailure(Call<Salesmodel> call,Throwable t) {
                    BaseAppcompatActivty.hideLoading();

                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }



    private void show() {
        LinearLayoutManager manager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new SuperAdminSalesAdapter(getApplicationContext(), jobs,this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.linear:
                Salesmodel.SalesEmployee jobs1 = (  Salesmodel.SalesEmployee) v.getTag();
                /// Intent intent2 = new Intent(this, AdminIndividualDetails.class);
                Intent intent2 = new Intent(this, MapsActivity11.class);
                intent2.putExtra("empid", jobs1.empId);
                intent2.putExtra("name", jobs1.getEmpName());
                intent2.putExtra("designation",jobs1.getDesgination());
                startActivity(intent2);
                //Toast.makeText(getApplicationContext(),jobs1.techID,Toast.LENGTH_SHORT).show();
                break;
            default:
                break;
        }

    }
}
    /*Admin getlocation = response.body();

                    try {
                            if (response != null) {
                            jobs.addAll(getlocation.getTechnicationList());
                            show();

                            }
                            BaseAppcompatActivty.hideLoading();
                            } catch (Exception e) {
                            e.printStackTrace();
                            }*/