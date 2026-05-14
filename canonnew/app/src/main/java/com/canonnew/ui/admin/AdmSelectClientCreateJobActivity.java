package com.canonnew.ui.admin;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Parcelable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.SearchView;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.canonnew.Map.Api;
import com.canonnew.Map.Client;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.CustomerData;
import com.canonnew.model.Jobstatuscheck;
import com.canonnew.model.MachineList;
import com.canonnew.ui.admin.adapter.AdmSelectClientAdapter;
import com.canonnew.ui.admin.joblist.AdminOpenFragment;
import com.canonnew.ui.joblist.EstimationActivity;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class AdmSelectClientCreateJobActivity extends AppCompatActivity implements View.OnClickListener {
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private AdmSelectClientAdapter adapter;
    SearchView Csv;
    private ArrayList<CustomerData.CustomerInfo> customerInfos;
    AdminOpenFragment.DataSavedListener dataSavedListener;
    String[] machineName;
    String[] machineId;
    Retrofit mClient1;
    Api mApi;
    String status;
    String MachineID;
    MachineList machines;
    String customerid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adm_select_client_create_job);
        init();
    }

    private void init() {
        recyclerView = findViewById(R.id.recyclerView);
        progressBar =findViewById(R.id.progress);
        Csv = (SearchView)findViewById(R.id.tcSearch);
        Csv.setQueryHint("Search by Customer Name,Mobile..");
        getJobs();


        Csv.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String query) {
                //FILTER AS YOU TYPE

                adapter.getFilter().filter(query);
                return false;
            }
        });
    }

    private void getJobs() {
        if (Helper.isConnected(this)){
            showLoadingDialog(this);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            Call<CustomerData> call = api.getbranchCustomers("GetCustomers",id,branchid);
            call.enqueue(new Callback<CustomerData>() {
                @Override
                public void onResponse(Call<CustomerData> call, Response<CustomerData> response) {

                    if (response.body() != null) {
                        CustomerData customers  = response.body();
                        customerInfos = new ArrayList<>();
                        customerInfos.addAll(customers.CustomerInfo);
                        show();
                        hideLoading();
                    }
                }

                @Override
                public void onFailure(Call<CustomerData> call, Throwable t) {
                    hideLoading();
                    Toast.makeText(AdmSelectClientCreateJobActivity.this, "Could not able to fetch customer list, please try after some time.", Toast.LENGTH_LONG).show();
                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void show() {
        LinearLayoutManager manager = new LinearLayoutManager(getApplicationContext());
        recyclerView.setLayoutManager(manager);
        recyclerView.setHasFixedSize(true);
        adapter = new AdmSelectClientAdapter(getApplicationContext(), customerInfos, this);
        recyclerView.setAdapter(adapter);

    }

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.select_client_cardview:
                if (customerInfos != null) {
                    CustomerData.CustomerInfo customerInfos = (CustomerData.CustomerInfo) view.getTag();
                    String customerid=customerInfos.CustomerId;
                    String customername=customerInfos.CustomerName;
                    // Toast.makeText(getApplicationContext(),""+customerid+customername,Toast.LENGTH_LONG).show();
                    getMachines(customerid);
                }
                break;
            default:
                break;
        }

    }

    private void getMachines(String customerId){
        showLoadingDialog(this);
        API api = RestAdapter.getInstance().getRetrofit().create(API.class);
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
        String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

        Call<MachineList> call = api.getbranchMachines("GetCustomerMachineList", customerId,id,branchid);
        call.enqueue(new Callback<MachineList>() {
            @Override
            public void onResponse(Call<MachineList> call, Response<MachineList> response) {
                if (response.body() != null) {
                    //MachineList machines = response.body();
                    machines = response.body();
                    try {
                        if (machines.MachineInfo!= null && machines.MachineInfo.size()>0){
                            machineName = new String[machines.MachineInfo.size()];
                            machineId = new String[machines.MachineInfo.size()];

                            for (int i=0; i<machines.MachineInfo.size(); i++){
                                machineName[i] = machines.MachineInfo.get(i).MachineInfo;
                                machineId[i] = machines.MachineInfo.get(i).MachineId;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    AlertDialog.Builder builder = new AlertDialog.Builder(AdmSelectClientCreateJobActivity.this,  R.style.AppTheme_Dialog_Dark);
                    builder.setTitle("Choose Machines");
                    builder.setSingleChoiceItems(machineName, 0, null)
                            .setPositiveButton("Create Job", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int whichButton) {
                                   /* dialog.dismiss();
                                    int selectedPosition = ((AlertDialog)dialog).getListView().getCheckedItemPosition();
                                    String MachineID = machines.MachineInfo.get(selectedPosition).MachineId;
                                    // Do something useful withe the position of the selected radio button
                                    Intent intent = new Intent(AdmSelectClientCreateJobActivity.this, AdminCreateJobActivity.class);
                                    intent.putParcelableArrayListExtra("machines", (ArrayList<? extends Parcelable>) machines.MachineInfo);
                                    intent.putExtra("customerID", customerId);
                                    intent.putExtra("MachineID", MachineID);
                                    startActivityForResult(intent,246);
                                    dialog.cancel();*/
                                    dialog.dismiss();
                                    int selectedPosition = ((AlertDialog)dialog).getListView().getCheckedItemPosition();
                                    MachineID = machines.MachineInfo.get(selectedPosition).MachineId;
                                    //Toast.makeText(AdmSelectClientCreateJobActivity.this, MachineID, Toast.LENGTH_LONG).show();
                                    check();
                                }
                            });

                    builder.setNegativeButton("Add Quotation", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int whichButton) {
                            dialog.dismiss();
                            int selectedPosition = ((AlertDialog)dialog).getListView().getCheckedItemPosition();
                            String MachineID = machines.MachineInfo.get(selectedPosition).MachineId;

                            Intent intent = new Intent(AdmSelectClientCreateJobActivity.this, EstimationActivity.class);
                            intent.putExtra("customerID", customerId);
                            intent.putExtra("MachineID", MachineID);
                            startActivity(intent);
                            dialog.cancel();

                            //  Toast.makeText(getApplicationContext(), "Your Location is - \nLat: " + customerId + "\nLong: " +MachineID+"\n", Toast.LENGTH_LONG).show();
                        }
                    });

                    builder.setNeutralButton("Cancel",new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int whichButton) {
                            dialog.cancel();
                        }
                    }).show();



                 /*   builder.setSingleChoiceItems(machineName, 0, (dialogInterface, i) -> selectedMachineID = machineId[i]);
                    builder.setPositiveButton("Create Job", (dialogInterface, i) -> {

                        Intent intent = new Intent(AdminJobHomeActivity.this, AdminCreateJobActivity.class);
                        intent.putParcelableArrayListExtra("machines", (ArrayList<? extends Parcelable>) machines.MachineInfo);
                        intent.putExtra("customerID", customerId);
                        startActivity(intent);

                        dialogInterface.cancel();
                    });*/


                }
                hideLoading();
            }

            @Override
            public void onFailure(Call<MachineList> call, Throwable t) {
                hideLoading();
                Toast.makeText(AdmSelectClientCreateJobActivity.this, "Could not able to fetch machine list, please try after some time.", Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            switch (requestCode) {
                case 246:
                    setResult(Activity.RESULT_OK);
                    finish();
                    break;
                default:
                    break;
            }
        }

    }
    private void check() {
        // Toast.makeText(getApplicationContext(), MachineID, Toast.LENGTH_SHORT).show();
        if (Helper.isConnected(this)) {
            mClient1= Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            mApi.checkbranch("GetJobStatus", MachineID,id,branchid ).enqueue( new Callback<Jobstatuscheck>(){
                @Override
                public void onResponse(Call<Jobstatuscheck> call, Response<Jobstatuscheck> response) {



                    // check1 = response.body().getInfo().toString();
                    status=response.body().getInfo().toString();
                    //check1=Boolean.toString(status);
                    //Toast.makeText(AdmSelectClientCreateJobActivity.this, check1, Toast.LENGTH_LONG).show();
                    if (status.equalsIgnoreCase("false")) {
                        // Toast.makeText(AdmSelectClientCreateJobActivity.this, check1, Toast.LENGTH_LONG).show();
                        Intent intent = new Intent(AdmSelectClientCreateJobActivity.this, AdminCreateJobActivity.class);
                        intent.putParcelableArrayListExtra("machines", (ArrayList<? extends Parcelable>) machines.MachineInfo);
                        intent.putExtra("customerID", customerid);
                        intent.putExtra("MachineID", MachineID);
                        //Toast.makeText(getApplicationContext(), customerid, Toast.LENGTH_SHORT).show();
                        startActivityForResult(intent, 246);
                        //  dialog.cancel();
                    }else if(status.equalsIgnoreCase("true")){
                        Toast.makeText(AdmSelectClientCreateJobActivity.this, "Job Inprocess", Toast.LENGTH_LONG).show();
                    }
                    else {
                        Toast.makeText(AdmSelectClientCreateJobActivity.this, "Job Inprocess", Toast.LENGTH_LONG).show();
                    }
                                /*if (check1.equalsIgnoreCase("true")){
                                    Toast.makeText(AdmSelectClientCreateJobActivity.this, check1, Toast.LENGTH_LONG).show();
                                }

                                else {
                                    Toast.makeText(AdmSelectClientCreateJobActivity.this, "Job", Toast.LENGTH_LONG).show();

                                }*/




                }
                @Override
                public void onFailure(Call<Jobstatuscheck> call, Throwable t) {
                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }

}