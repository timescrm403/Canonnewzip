package com.canonnew.Map.TechSales;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.MenuItem;
import android.view.View;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.CallLater;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class TechCallLaterActivity extends AppCompatActivity implements View.OnClickListener {

    private RecyclerView recyclerView;
    private TechCallLaterAdapter adapter;
    ArrayList<CallLater.CallBackAppoinment> callLaterlist;
    String[] technianName;
    String[] technicianId;
    String techId,strappointmentId;
    String empid,sizeee;
    int i;
    SearchView Csv;
    TextView totaljob;
    Toolbar t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tech_call_later);
        recyclerView = findViewById(R.id.recyclerView);
        empid= AppPreferences.getStringValue(this,PreferenceKeys.keyEmpId);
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
            API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<CallLater> call = api.techgetCallLaterList("GetCallBackAppTech",empid,id);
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
                   // Helper.showAlert(TechCallLaterActivity.this, "No Call Later Data");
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
        adapter = new TechCallLaterAdapter(this, callLaterlist,  this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.btnChangeStatus:
                CallLater.CallBackAppoinment jobData = (CallLater.CallBackAppoinment) v.getTag();
               // empid= AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId);
                strappointmentId=jobData.getAppointmentId().toString();
                if (Helper.isConnected(this)) {
                    API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
                    showLoadingDialog(TechCallLaterActivity.this);
                    String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

                    Call<ResponseBody> callAssign = api.ReallocateJobToTechnician("ReAllocateAppoinment",empid, strappointmentId,id);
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
                            Toast.makeText(TechCallLaterActivity.this, "Could not allocate the job now, kindly try after come time.", Toast.LENGTH_LONG).show();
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
