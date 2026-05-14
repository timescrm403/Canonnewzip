package com.canonnew.Map;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.TecModel;
import com.canonnew.ui.BaseAppcompatActivty;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class SuperAdminService extends AppCompatActivity implements View.OnClickListener {
    private RecyclerView recyclerView;
    private SuperAdminAdapter adapter;
    String empid="";
    Button next;
    Api mApi;
    Retrofit mClient1;
    private ArrayList<TecModel.TechnicationList> jobs ;
    String Value="";
    Toolbar t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView( R.layout.activity_super_admin_service);
        Bundle bundle = getIntent().getExtras();
        //  empid=AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId);
        //init();
        recyclerView = findViewById(R.id.recyclerView);
        Value=getIntent().getExtras().getString("Value");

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



    private void getAdminLocations() {

        if (Helper.isConnected(this)) {
            BaseAppcompatActivty.showLoadingDialog(this);
            //String empid="1";
            mClient1=Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            mApi.TechnicianbranchList("GetTechnicationListWithAdmin",id,branchid).enqueue( new Callback<TecModel>(){
                @Override
                public void onResponse(Call<TecModel> call,Response<TecModel> response) {
                    try {
                        if (response != null) {
                            TecModel jobList = response.body();
                            jobs = new ArrayList<>();
                            if (jobList.getTechnicationList() != null) {
                                jobs.addAll(jobList.getTechnicationList());
                                show();
                            }}

                        BaseAppcompatActivty.hideLoading();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                }

                @Override
                public void onFailure(Call<TecModel> call,Throwable t) {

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
        adapter = new SuperAdminAdapter(getApplication(), jobs,this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.linear:
                if(Value.equalsIgnoreCase("Map")){
                TecModel.TechnicationList jobs1 = (  TecModel.TechnicationList) v.getTag();
                /// Intent intent2 = new Intent(this, AdminIndividualDetails.class);
                Intent intent2 = new Intent(this, MapsActivity11.class);
                intent2.putExtra("empid", jobs1.empid);
                intent2.putExtra("name", jobs1.getEmpname());
                intent2.putExtra("designation",jobs1.getDesgination());
                startActivity(intent2);
                }else{
                    TecModel.TechnicationList jobs1 = (  TecModel.TechnicationList) v.getTag();
                    /// Intent intent2 = new Intent(this, AdminIndividualDetails.class);
                    Intent intent2 = new Intent(this, AvailablestockActivity.class);
                    intent2.putExtra("empid", jobs1.empid);
                    intent2.putExtra("designation",jobs1.getDesgination());
                    startActivity(intent2);
                }
                //Toast.makeText(getApplicationContext(),jobs1.empid,Toast.LENGTH_SHORT).show();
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