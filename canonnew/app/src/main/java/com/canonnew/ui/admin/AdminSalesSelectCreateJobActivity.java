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

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.CustomerData;
import com.canonnew.model.MachineList;
import com.canonnew.ui.admin.adapter.AdmSelectClientAdapter;
import com.canonnew.ui.admin.joblist.AdminOpenFragment;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class AdminSalesSelectCreateJobActivity extends AppCompatActivity implements View.OnClickListener {
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private AdmSelectClientAdapter adapter;
    SearchView Csv;
    private ArrayList<CustomerData.CustomerInfo> customerInfos;
    AdminOpenFragment.DataSavedListener dataSavedListener;
    String[] machineName;
    String[] machineId;
    String branchid="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adm_select_client_create_job);

         branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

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
            API api = RestAdapter.getInstance().getRetrofit1().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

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
                    Toast.makeText(AdminSalesSelectCreateJobActivity.this, "Could not able to fetch customer list, please try after some time.", Toast.LENGTH_LONG).show();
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
                   // getMachines(customerid);
                    Intent intent = new Intent(AdminSalesSelectCreateJobActivity.this, AppointmentRegisterActivity.class);
                    intent.putExtra("customerID", customerid);
                    startActivityForResult(intent,246);
                    //finish();
                }
                break;
            default:
                break;
        }

    }

    private void getMachines(String customerId){
        showLoadingDialog(this);
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        API api = RestAdapter.getInstance().getRetrofit().create(API.class);
        Call<MachineList> call = api.getMachines("GetCustomerMachineList", customerId,id);
        call.enqueue(new Callback<MachineList>() {
            @Override
            public void onResponse(Call<MachineList> call, Response<MachineList> response) {
                if (response.body() != null) {
                    MachineList machines = response.body();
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

                    AlertDialog.Builder builder = new AlertDialog.Builder(AdminSalesSelectCreateJobActivity.this,  R.style.AppTheme_Dialog_Dark);
                    builder.setTitle("Choose Machines");
                    builder.setSingleChoiceItems(machineName, 0, null)
                            .setPositiveButton("Create Sales", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int whichButton) {
                                    dialog.dismiss();
                                    int selectedPosition = ((AlertDialog)dialog).getListView().getCheckedItemPosition();
                                    String MachineID = machines.MachineInfo.get(selectedPosition).MachineId;
                                    // Do something useful withe the position of the selected radio button
                                    Intent intent = new Intent(AdminSalesSelectCreateJobActivity.this, AppointmentRegisterActivity.class);
                                    intent.putParcelableArrayListExtra("machines", (ArrayList<? extends Parcelable>) machines.MachineInfo);
                                    intent.putExtra("customerID", customerId);
                                    intent.putExtra("MachineID", MachineID);
                                    startActivity(intent);
                                    finish();
                                    dialog.cancel();
                                }
                            });



                    builder.setNeutralButton("Cancel",new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int whichButton) {
                            dialog.cancel();
                        }
                    }).show();



                }
                hideLoading();
            }

            @Override
            public void onFailure(Call<MachineList> call, Throwable t) {
                hideLoading();
                Toast.makeText(AdminSalesSelectCreateJobActivity.this, "Could not able to fetch machine list, please try after some time.", Toast.LENGTH_LONG).show();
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


}
