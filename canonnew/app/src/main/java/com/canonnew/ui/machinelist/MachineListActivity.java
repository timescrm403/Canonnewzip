package com.canonnew.ui.machinelist;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.canonnew.ChooseDesignationActivity;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.MachineList;
import com.canonnew.ui.BaseAppcompatActivty;
import com.canonnew.ui.joblist.JoblistActivity;
import com.canonnew.ui.machinelist.adapter.MachineListAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;



public class MachineListActivity extends BaseAppcompatActivty implements View.OnClickListener{

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView lblNoMachines;
    private MachineListAdapter adapter;
    private MachineList machineList;
    private String serialno="jdk";
    private Animation animation;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_machine_list);
       // getSupportActionBar().setTitle("AMRUTA-CLIENT");
        getSupportActionBar().setSubtitle(AppPreferences.getStringValue(this, PreferenceKeys.keyIsClientName));
        init();
    }

    private void init() {

        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progress);
        lblNoMachines = findViewById(R.id.lblNoMachines);
        animation = AnimationUtils.loadAnimation(this, R.anim.uptodown);
        LinearLayoutManager manager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new MachineListAdapter(this, null, this);
        recyclerView.setAdapter(adapter);
        recyclerView.setAnimation(animation);

        findViewById(R.id.btnAddJob).setVisibility(View.GONE);

        getMachines();
    }

    private void getMachines() {
        try {
            if (Helper.isConnected(this)) {
                API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                showLoadingDialog(this);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

                Call<MachineList> call = api.getMachines("GetCustomerMachineList", AppPreferences.getStringValue(this, PreferenceKeys.keyCustomerId),id);
                call.enqueue(new Callback<MachineList>() {
                    @Override
                    public void onResponse(Call<MachineList> call, Response<MachineList> response) {
                        if (response != null) {
                            machineList = response.body();
                            adapter.refreshItem(machineList.MachineInfo);
                        }
                        hideLoading();
                    }

                    @Override
                    public void onFailure(Call<MachineList> call, Throwable t) {
                        hideLoading();
                        Helper.showAlert(MachineListActivity.this, "No data available");
                    }
                });
            }else{
                Helper.showAlert(this, "Internet is not connected");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.cardView1:
                if (machineList != null) {
                    MachineList.MachineInfo machineInfo = (MachineList.MachineInfo) view.getTag();
                    Intent intent = new Intent(this, JoblistActivity.class);
                    intent.putExtra("machine_id", machineInfo.MachineId);
                    intent.putParcelableArrayListExtra("machines", (ArrayList<? extends Parcelable>) machineList.MachineInfo);
                    startActivity(intent);
                    overridePendingTransition(R.anim.goup,R.anim.godown);
                }
                break;
            default:
                break;
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.logout_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()){
            case R.id.menuRefresh:
                getMachines();
                break;
            case R.id.menuLogout:
                Intent intent = new Intent(this, ChooseDesignationActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |Intent.FLAG_ACTIVITY_CLEAR_TASK);
                AppPreferences.clearPreferences(this);
                startActivity(intent);
                break;
            default:
                break;
        }
        return super.onOptionsItemSelected(item);
    }
}
