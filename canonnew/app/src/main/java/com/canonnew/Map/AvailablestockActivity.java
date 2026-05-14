package com.canonnew.Map;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Filter;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.HardwareList;
import com.canonnew.model.NewInvoceList;
import com.canonnew.ui.BaseAppcompatActivty;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class AvailablestockActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    StockAdapter adapter;
    private ArrayList<HardwareList.MaterialDetail> jobs ;
    Retrofit mClient1;
    Api mApi;
    String empid="";
    int total=0;
    TextView totalquantity;
    SearchView Csv;
    Toolbar t1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_availablestock);
        empid= getIntent().getExtras().getString("empid");
        totalquantity=findViewById(R.id.totalquantity);
        recyclerView=findViewById(R.id.recycler_view);
        t1 =  findViewById(R.id.toolbar);
        t1.setTitle("");
        setSupportActionBar(t1);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        getMaterialstock();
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
                            int total=0;
                            for (int i=0;i<count;i++){
                                total=total+Integer.parseInt(jobs.get(i).getQuantity());

                            }
                            totalquantity.setText(String.valueOf(count));
                            //Toast.makeText(getContext(), String.valueOf(count), Toast.LENGTH_SHORT).show();
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return false;
            }
        });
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


    private void getMaterialstock() {

        // Toast.makeText(getApplicationContext(), empid, Toast.LENGTH_SHORT).show();
        if (Helper.isConnected(this)) {
            BaseAppcompatActivty.showLoadingDialog(this);
            //String empid="1";
            mClient1=Client.getClient();
            mApi=mClient1.create( Api.class );
            mApi.materialstock("GetMaterialsStock",empid).enqueue( new Callback<HardwareList>(){
                @Override
                public void onResponse(Call<HardwareList> call, Response<HardwareList> response) {
                    BaseAppcompatActivty.hideLoading();
                    try {
                        if (response != null) {
                            HardwareList jobList = response.body();
                            jobs = new ArrayList<>();
                            if (jobList.getMaterialDetails() != null) {
                                jobs.addAll(jobList.getMaterialDetails());
                                show();
                            }/*else  {
                                Toast.makeText(getApplicationContext(), "No Expense", Toast.LENGTH_SHORT).show();
                            }*/
                            total=0;
                            for(int i=0;i<jobList.getMaterialDetails().size();i++){
                                total=total+Integer.parseInt(jobList.getMaterialDetails().get(i).getQuantity());
                            }
                            totalquantity.setText(String.valueOf(jobList.getMaterialDetails().size()));
                        }


                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(getApplicationContext(), e.getMessage().toString(), Toast.LENGTH_SHORT).show();
                    }

                }

                @Override
                public void onFailure(Call<HardwareList> call,Throwable t) {
                    BaseAppcompatActivty.hideLoading();
                    Toast.makeText(getApplicationContext(), "Try Again", Toast.LENGTH_SHORT).show();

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
        adapter = new StockAdapter(getApplicationContext(), jobs);
        recyclerView.setAdapter(adapter);
    }
}