package com.canonnew.Map.TechSales;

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

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.NotInterest1;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class TechNotInstrestedActivity extends AppCompatActivity implements View.OnClickListener {
    private RecyclerView recyclerView;
    private TechNotIntrestAdapter adapter;
    ArrayList<NotInterest1.NotInterstedAppoinment> notinterestlist = new ArrayList<>();
    String empid;
    SearchView Csv;
    TextView totaljob;
    Toolbar t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tech_not_instrested);
        recyclerView = findViewById(R.id.recyclerView);
        empid= AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId);
        totaljob = findViewById(R.id.totaljob);
        t1 =  findViewById(R.id.toolbar);
        t1.setTitle("");
        setSupportActionBar(t1);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        Csv = (SearchView) findViewById(R.id.tcSearch);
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
        notinterestlist();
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

    private void notinterestlist() {
        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<NotInterest1> call = api.techgetNotInterestList("GetNotInterstedAppTech",empid,id);
            call.enqueue(new Callback<NotInterest1>() {
                @Override
                public void onResponse(Call<NotInterest1> call, Response<NotInterest1> response) {
                    NotInterest1 getnotinterestlist = response.body();
                    hideLoading();
                    try {
                        if (response != null) {
                            hideLoading();
                            totaljob.setText(String.valueOf(getnotinterestlist.getNotInterstedAppoinments().size()));
                            //Toast.makeText(getApplicationContext(),getnotinterestlist.getNotInterestAppoinments().get(0).getCustomerFeedBack().toString(),Toast.LENGTH_SHORT).show();
                            notinterestlist.addAll(getnotinterestlist.getNotInterstedAppoinments());
                            show();

                        }
                        hideLoading();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(Call<NotInterest1> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(TechNotInstrestedActivity.this, "Try Again");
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
        adapter = new TechNotIntrestAdapter(this, notinterestlist,  this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {

    }
}
