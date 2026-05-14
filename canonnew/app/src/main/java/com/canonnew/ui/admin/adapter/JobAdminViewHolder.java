package com.canonnew.ui.admin.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.AdminJobData;



public class JobAdminViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName;
    private TextView lblAssignDate;
    private TextView lblStatus;
    private TextView lblEmpName;
    private TextView lblType;
    private TextView lblCommitedDate,lblAssignedDate1;
    private TextView lblAllocatedto;
    private LinearLayout lnrJobs;
    private TextView btnChangeStatus;
    private Button btnViewDetails;

    public JobAdminViewHolder(View itemView) {
        super(itemView);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblAssignedDate1 = itemView.findViewById(R.id.lblAssignedDate1);
        lblStatus = itemView.findViewById(R.id.lblStatus);
        lblEmpName = itemView.findViewById(R.id.lblEmpName);
        lblType = itemView.findViewById(R.id.lblType);
        lnrJobs = itemView.findViewById(R.id.lnrJob);
      //  lblAllocatedto = itemView.findViewById(R.id.alloctedto);
        lblCommitedDate = itemView.findViewById(R.id.lblCommitedOn);
        btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
        //btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
    }

    public void onBind(AdminJobData.Jobs jobinfo, View.OnClickListener listener){
        lblJobName.setText(jobinfo.Complaint);
        lblAssignDate.setText(jobinfo.CommittedOn);
        lblAssignedDate1.setText(jobinfo.JobDate);
        lblStatus.setText(jobinfo.MachineDetails);
        lblEmpName.setText(jobinfo.AttendedBy);
        lblType.setText(jobinfo.CustomerDetail);
       // lblCommitedDate.setText(jobinfo.CommittedOn);

//        btnChangeStatus.setVisibility(jobinfo.job_type == 1 ? View.GONE : View.VISIBLE);
//        btnViewDetails.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 2 ? View.GONE : View.VISIBLE);
       // btnViewDetails.setOnClickListener(listener);
       // btnViewDetails.setTag(jobinfo);
        btnChangeStatus.setTag(jobinfo);
       // btnChangeStatus.setText("Re-Allocate");
        btnChangeStatus.setOnClickListener(listener);
        if (jobinfo != null) {

//            spinChangeStatus.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//                @Override
//                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
//                    if (listner != null){
//                        API api = RestAdapter.getInstance().getRetrofit().create(API.class);
//                        Call<ResponseBody> call = api.updateJosInfo("UpdateJobStatus", jobinfo.JobId, status[i]);
//                        call.enqueue(new Callback<ResponseBody>() {
//                            @Override
//                            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
//                                listner.statusChanged();
//                            }
//
//                            @Override
//                            public void onFailure(Call<ResponseBody> call, Throwable t) {
//
//                            }
//                        });
//                    }
//
//                }
//
//                @Override
//                public void onNothingSelected(AdapterView<?> adapterView) {
//
//                }
//            });
        }
    }
}
