package com.canonnew.ui.admin.sales;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.os.Bundle;

import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.MenuItem;
import android.view.View;
import android.widget.Filter;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.CallLater;
import com.canonnew.model.SalesEmployeList;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class CallLaterActivity extends AppCompatActivity implements View.OnClickListener{

    private RecyclerView recyclerView;
    private CallLaterListAdapter adapter;
    ArrayList<CallLater.CallBackAppoinment> callLaterlist;
    String[] technianName;
    String[] technicianId;
    String techId,strappointmentId;
    SearchView Csv;
    TextView totaljob;
    int i;
    Toolbar t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_call_later);
        recyclerView = findViewById(R.id.recyclerView);
        Csv = (SearchView) findViewById(R.id.tcSearch);
        totaljob = findViewById(R.id.totaljob);
        t1 =  findViewById(R.id.toolbar);
        t1.setTitle("");
        setSupportActionBar(t1);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        Csv.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String query) {
                //FILTER AS YOU TYPE
                try {
                    adapter.getFilter().filter(query);
                    adapter.getFilter().filter(query, new Filter.FilterListener() {
                        public void onFilterComplete(int count) {
                            totaljob.setText(String.valueOf(count));
                            //Toast.makeText(getContext(), String.valueOf(count), Toast.LENGTH_SHORT).show();
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return false;
            }
        });
        calllaterlist();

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

    private void calllaterlist() {
        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
            Call<CallLater> call = api.getCallLaterbranchList("GetCallBackAppoinments",id,branchid);
            call.enqueue(new Callback<CallLater>() {
                @Override
                public void onResponse(Call<CallLater> call, Response<CallLater> response) {
                    CallLater getcalllaterlist = response.body();
                    i=getcalllaterlist.getCallBackAppoinments().size();
                    totaljob.setText(String.valueOf(i));

                    try {
                        if (response != null) {
                            hideLoading();
                            callLaterlist = new ArrayList<>();
                            callLaterlist.addAll(getcalllaterlist.getCallBackAppoinments());
                            show();

                        }
                        hideLoading();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(Call<CallLater> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(CallLaterActivity.this, "No Call Later Data");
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
        adapter = new CallLaterListAdapter(this, callLaterlist,  this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.btnChangeStatus:
                CallLater.CallBackAppoinment jobData = (CallLater.CallBackAppoinment) v.getTag();
                strappointmentId=jobData.getAppointmentId().toString();
                if (Helper.isConnected(this)) {

                        showLoadingDialog(CallLaterActivity.this);
                        API  api = RestAdapter.getInstance().getRetrofit1().create(API.class);
                    String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
                    String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

                    Call<SalesEmployeList> call = api.getSalesbranchEmployees("GetSalesEmployees",id,branchid);
                        call.enqueue(new Callback<SalesEmployeList>() {
                            @Override
                            public void onResponse(Call<SalesEmployeList> call, Response<SalesEmployeList> response) {
                                if (response.body() != null) {
                                    SalesEmployeList salesEmployeList = response.body();
                                    if (salesEmployeList.salesEmployees != null) {
                                        technianName = new String[salesEmployeList.salesEmployees.size()];
                                        technicianId = new String[salesEmployeList.salesEmployees.size()];

                                        for (int i=0; i<salesEmployeList.getSalesEmployees().size(); i++){
                                            technicianId[i] =salesEmployeList.salesEmployees.get(i).empId;
                                            technianName[i] =salesEmployeList.salesEmployees.get(i).empName;
                                        }

                                        AlertDialog.Builder builder = new AlertDialog.Builder(CallLaterActivity.this,  R.style.AppTheme_Dialog_Dark);
                                        builder.setTitle("Allocate To");



                                        builder.setSingleChoiceItems(technianName, -1, (dialogInterface, i) -> techId = technicianId[i]);
                                        builder.setPositiveButton("Allocate", (dialogInterface, i) -> {
                                            API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
                                            showLoadingDialog(CallLaterActivity.this);
                                           // Toast.makeText(getApplicationContext(),techId,Toast.LENGTH_SHORT).show();
                                            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
                                            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

                                            Call<ResponseBody> callAssign = api.ReallocateJobTobranchTechnician("ReAllocateAppoinment",techId, strappointmentId,id,branchid);
                                            callAssign.enqueue(new Callback<ResponseBody>() {
                                                @Override
                                                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                                    hideLoading();

                                                    if (response.body()!=null){
                                                        if(i==1){
                                                            setResult(Activity.RESULT_OK);
                                                            finish();

                                                        }else {
                                                            calllaterlist();}

                                                    }
                                                }

                                                @Override
                                                public void onFailure(Call<ResponseBody> call, Throwable t) {
                                                    hideLoading();
                                                    Toast.makeText(CallLaterActivity.this, "Could not allocate the job now, kindly try after come time.", Toast.LENGTH_LONG).show();
                                                }
                                            });
                                        });
                                        builder.create().show();

                                    }
                                }
                                hideLoading();
                            }

                            @Override
                            public void onFailure(Call<SalesEmployeList> call, Throwable t) {
                                hideLoading();
                                Toast.makeText(CallLaterActivity.this, "Could not able to fetch technician list, please try after some time.", Toast.LENGTH_LONG).show();
                            }
                        });

                    }


                    else {
                    Helper.showAlert(this, "Internet is not connected");
                }

                break;
        }

    }
}