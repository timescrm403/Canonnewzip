package com.canonnew.ui.machinelist;

import android.content.DialogInterface;
import android.content.Intent;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import com.canonnew.ChooseDesignationActivity;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.NoOfMachines;
import com.canonnew.ui.RegistrationActivity;
import com.canonnew.ui.machinelist.adapter.CustomerListAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class ChooseCustomer extends AppCompatActivity implements View.OnClickListener {
    private RecyclerView recyclerView;
    private CustomerListAdapter customerListAdapter;
    private NoOfMachines noOfMachines;
    private TextView lblNoMachines;
    public ArrayList<NoOfMachines.CustomerInfo> customerList1=new ArrayList<NoOfMachines.CustomerInfo>();
    private RegistrationActivity registrationActivity;
    private Retrofit mClient;
    private API mAPI;
    private String nm,mob;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_customer);
      //  getSupportActionBar().setTitle("TimesPartnerServices-CLIENT");
        Bundle bundle=getIntent().getExtras();
        nm=bundle.getString("name");
        mob=bundle.getString("mobile");
        init();
    }


    private void init() {

        mClient = RestAdapter.getInstance().getRetrofit();
        mAPI = mClient.create(API.class);
        recyclerView = findViewById(R.id.recyclerView);
        lblNoMachines = findViewById(R.id.lblNoMachines);
        LinearLayoutManager manager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);

        getList();



    }

    private void getList() {
        if (Helper.isConnected(this)) {
        try {
            showLoadingDialog(this);
            mAPI.registerClient("InsertCustomer", nm, mob).enqueue(new Callback<NoOfMachines>() {
                @Override
                public void onResponse(Call<NoOfMachines> call, Response<NoOfMachines> response) {
                    try {
                        hideLoading();
                        customerList1.addAll(response.body().getCustomerInfo());


                     /*   Intent intent = new Intent(ChooseCustomer.this, ChooseCustomer.class);

                        startActivity(intent);
                        finish();
*/
                        setadapter();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(Call<NoOfMachines> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(ChooseCustomer.this, "Data could not be fetched.Try again");

                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void setadapter() {
        customerListAdapter = new CustomerListAdapter(this,customerList1,  this);
        recyclerView.setAdapter(customerListAdapter);
    }

   /* private void getMachines() {
        if (Helper.isConnected(this)) {
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            showLoadingDialog(this);
            Call<MachineList> call = api.getMachines("GetCustomerMachineList", AppPreferences.getStringValue(this, PreferenceKeys.keyCustomerId));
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
                    Helper.showAlert(MachineListActivity.this, "Could not able to fetch machine list");
                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }*/

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.cardView1:
                if (customerList1 != null) {
                    NoOfMachines.CustomerInfo machineInfo = (NoOfMachines.CustomerInfo) view.getTag();
                    Intent intent = new Intent(this, MachineListActivity.class);
                    String customerid=machineInfo.getCustomerId();
                    String customernm=machineInfo.getCustomerName();
                    AppPreferences.setStringValue(ChooseCustomer.this, PreferenceKeys.keyCustomerId, customerid);
                    AppPreferences.setStringValue(ChooseCustomer.this, PreferenceKeys.keyIsClientName, customernm);
                   // intent.putExtra("clientname", customernm);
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

    public void onBackPressed() {
        showAlert();
    }


    private void showAlert() {
        DialogInterface.OnClickListener dialogClickListener = new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                switch (which) {
                    case DialogInterface.BUTTON_POSITIVE:
                        //Yes button clicked
                        //openHomeFrag();
                        finish();
                        break;
                    case DialogInterface.BUTTON_NEGATIVE:
                        //No button clicked
                        break;
                }
            }
        };
        AlertDialog.Builder builder = new AlertDialog.Builder(ChooseCustomer.this);
        builder.setMessage("Do you want to exit application?").setPositiveButton("Yes", dialogClickListener).setIcon(R.drawable.cpplogo).setTitle("City Power Point")
                .setNegativeButton("No", dialogClickListener).show();
    }


}
