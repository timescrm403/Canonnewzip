package com.canonnew.ui.admin;

import android.app.Activity;
import android.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.EstimationList;
import com.canonnew.model.TechnicianList;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;


import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class AdminJobEstimateView extends AppCompatActivity implements View.OnClickListener {

    String jobId="",complaint="",customerDetails="",attendedBy="",jobAssignDate="",machineDetails="";
    TextView txtComplaint,txtcustomerDetails,txtattendedBy,txtjobAssignDate,txtmachineDetails,txtQuotationDate,txtNetAmount;
    Button button;
    String[] technianName;
    String[] technicianId;
    String techId;
    private EstimationList estimationList;
    private RecyclerView recyclerView;
    private EstimationAdapter mestimationAdapter;
    String branchid="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_job_estimate_view);

        jobId= getIntent().getStringExtra("jobid");
        complaint= getIntent().getStringExtra("complaint");
        customerDetails= getIntent().getStringExtra("customerDetails");
        attendedBy= getIntent().getStringExtra("attendedBy");
        jobAssignDate= getIntent().getStringExtra("jobAssignDate");
        machineDetails= getIntent().getStringExtra("machineDetails");
       //Toast.makeText(getApplicationContext(), ""+jobId, Toast.LENGTH_SHORT).show();
        branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

        init();
        getDetails();
    }

    private void init() {
        txtComplaint=findViewById(R.id.lblJobName);
        txtcustomerDetails=findViewById(R.id.lblType);
        txtattendedBy=findViewById(R.id.lblEmpName);
        txtjobAssignDate=findViewById(R.id.lblAssignedDate);
        txtmachineDetails=findViewById(R.id.lblStatus);
        txtQuotationDate=findViewById(R.id.Quotation_date_id);
        txtNetAmount=findViewById(R.id.net_amount_id);
        button=findViewById(R.id.id_reallocate);
        button.setOnClickListener(this);

        recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setNestedScrollingEnabled(false);

        txtComplaint.setText(complaint);
        txtcustomerDetails.setText(customerDetails);
        txtattendedBy.setText(attendedBy);
        txtjobAssignDate.setText(jobAssignDate);
        txtmachineDetails.setText(machineDetails);



    }

    private void getDetails() {
        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<EstimationList> call = api.getbranchQuotations("GetQuotationDetails",jobId,id,branchid);
            call.enqueue(new Callback<EstimationList>() {
                @Override
                public void onResponse(Call<EstimationList> call, Response<EstimationList> response) {


                    try {
                        if (response.body() != null) {
                            estimationList=response.body();
                            mestimationAdapter = new EstimationAdapter(estimationList);
                            RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(getApplicationContext());
                            recyclerView.setLayoutManager(mLayoutManager);
                            recyclerView.setItemAnimator(new DefaultItemAnimator());
                            recyclerView.setAdapter(mestimationAdapter);
                            mestimationAdapter.notifyDataSetChanged();
                            txtQuotationDate.setText(estimationList.getQuotationDetails().get(0).getQuotationdate());
                            txtNetAmount.setText(estimationList.getQuotationDetails().get(0).getNetAmount());
                            hideLoading();

                        }
                        hideLoading();
                    } catch (Exception e) {
                        hideLoading();
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(Call<EstimationList> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(AdminJobEstimateView.this, "There Is No Data");
                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.id_reallocate:
                 update();
                 break;
        }

    }

    private void update() {
        showLoadingDialog(this);
        API api = RestAdapter.getInstance().getRetrofit().create(API.class);
        String id= AppPreferences.getStringValue( this,PreferenceKeys.keyIsAdmin1 );

        Call<TechnicianList> call = api.getTechnicianbranchList("GetAllTechnicians",id,id,branchid);
        call.enqueue(new Callback<TechnicianList>() {
            @Override
            public void onResponse(Call<TechnicianList> call, Response<TechnicianList> response) {
                if (response.body() != null) {
                    TechnicianList technicianList = response.body();
                    if (technicianList.Technicians != null) {
                        technianName = new String[technicianList.Technicians.size()];
                        technicianId = new String[technicianList.Technicians.size()];

                        for (int i = 0; i < technicianList.Technicians.size(); i++) {
                            technianName[i] = technicianList.Technicians.get(i).TechName;
                            technicianId[i] = technicianList.Technicians.get(i).TechID;
                        }

                        AlertDialog.Builder builder = new AlertDialog.Builder(AdminJobEstimateView.this, R.style.AppTheme_Dialog_Dark);
                        builder.setTitle("Re Allocate To");

                        builder.setSingleChoiceItems(technianName, 0, (dialogInterface, i) -> techId = technicianId[i]);
                        builder.setPositiveButton("Allocate", (dialogInterface, i) -> {
                            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                            showLoadingDialog(AdminJobEstimateView.this);
                            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

                            Call<ResponseBody> callAssign = api.allocateJobTobranchTechnician("AllocateJobToTechnician",jobId, techId,id,branchid);
                            callAssign.enqueue(new Callback<ResponseBody>() {
                                @Override
                                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                                    hideLoading();

                                    if (response.body()!=null){
                                        setResult(Activity.RESULT_OK);
                                        finish();
                                    }



                            }

                            @Override
                            public void onFailure(Call<ResponseBody> call, Throwable t) {
                                hideLoading();
                                Toast.makeText(getApplicationContext(), "Could not Reallocate the job now, kindly try after come time.", Toast.LENGTH_LONG).show();
                            }
                        });
                    });
                    builder.create().show();

                }
            }
            hideLoading();
        }

        @Override
        public void onFailure(Call<TechnicianList> call, Throwable t) {
            hideLoading();
            Toast.makeText(getApplicationContext(), "Could not able to fetch technician list, please try after some time.", Toast.LENGTH_LONG).show();
        }
    });
    }

    public class EstimationAdapter extends RecyclerView.Adapter<EstimationAdapter.MyViewHolder> {

       // private List<Movie> moviesList;
       private EstimationList  estimationList;

        public class MyViewHolder extends RecyclerView.ViewHolder {
            public TextView txt1, txt2, txt3,txt4, txt5, txt6;

            public MyViewHolder(View view) {
                super(view);
                txt1 = (TextView) view.findViewById(R.id.desript_id);
                txt2 = (TextView) view.findViewById(R.id.hsn_id);
                txt3 = (TextView) view.findViewById(R.id.qty_id);
                txt4 = (TextView) view.findViewById(R.id.rate_id);
                txt5 = (TextView) view.findViewById(R.id.tax_id);
                txt6 = (TextView) view.findViewById(R.id.total_id);
            }
        }


        public EstimationAdapter(EstimationList estimationList) {
            this.estimationList=estimationList;

        }

        @Override
        public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View itemView = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.estimation_list_row, parent, false);
            return new MyViewHolder(itemView);
        }

        @Override
        public void onBindViewHolder(MyViewHolder holder, int position) {
            holder.txt1.setText(estimationList.getQuotationItemDetails().get(position).getDescription());
            holder.txt2.setText("Hsn : "+estimationList.getQuotationItemDetails().get(position).getHSN());
            holder.txt3.setText("Quantity : "+estimationList.getQuotationItemDetails().get(position).getQty());
            holder.txt4.setText("Price : "+estimationList.getQuotationItemDetails().get(position).getRate());
            holder.txt5.setText("Tax : "+estimationList.getQuotationItemDetails().get(position).getTax());
            holder.txt6.setText("Total : "+estimationList.getQuotationItemDetails().get(position).getNetAmount());

        }

        @Override
        public int getItemCount() {
            if (estimationList !=null){
                return estimationList.getQuotationItemDetails().size();
            }
            return 0;

        }
    }


}

