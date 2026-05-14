package com.canonnew.ui.admin.sales;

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
import com.canonnew.model.NotInterest;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class NotInterestActivity extends AppCompatActivity implements View.OnClickListener{
    private RecyclerView recyclerView;
    private NotInterestAdapter adapter;
    ArrayList<NotInterest.NotInterestAppoinment> notinterestlist = new ArrayList<>();
    SearchView Csv;
    TextView totaljob;
    Toolbar t1;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_not_interest);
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
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);
            Call<NotInterest> call = api.getNotInterestbranchList("GetNotInterestAppoinments",id,branchid);
            call.enqueue(new Callback<NotInterest>() {
                @Override
                public void onResponse(Call<NotInterest> call, Response<NotInterest> response) {
                    NotInterest getnotinterestlist = response.body();
                    hideLoading();
                    try {
                        if (response != null) {
                            hideLoading();
                            totaljob.setText(String.valueOf(getnotinterestlist.getNotInterestAppoinments().size()));
                            notinterestlist.addAll(getnotinterestlist.getNotInterestAppoinments());
                            show();

                        }
                        hideLoading();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(Call<NotInterest> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(NotInterestActivity.this, "Try Again");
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
        adapter = new NotInterestAdapter(this, notinterestlist,  this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {

    }
}
