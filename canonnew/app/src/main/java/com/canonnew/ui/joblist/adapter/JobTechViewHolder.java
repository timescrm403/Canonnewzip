package com.canonnew.ui.joblist.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.JobListTech;



public class JobTechViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName,mobile1,mobile2;
    private TextView lblAssignDate,lblAssignDate1;
    private TextView lblStatus;
    private TextView lblEmpName;
    private TextView lblType;
    private TextView lblCommitedDate;
    private LinearLayout lnrJobs,mobile;
    private TextView lblAllocatedto;
   // private ImageView btnChangeStatus;
    private TextView btnChangeStatus;
    private TextView btnViewDetails,busexpense;

    public JobTechViewHolder(View itemView) {
        super(itemView);
        mobile1 = itemView.findViewById(R.id.mobile1);
        mobile2 = itemView.findViewById(R.id.mobile2);
        mobile = itemView.findViewById(R.id.mobile);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblAssignDate1 = itemView.findViewById(R.id.lblAssignedDate1);
        lblStatus = itemView.findViewById(R.id.lblStatus);

        lblEmpName = itemView.findViewById(R.id.lblEmpName);

        lblType = itemView.findViewById(R.id.lblType);
        lnrJobs = itemView.findViewById(R.id.lnrJob);
        //lblCommitedDate = itemView.findViewById(R.id.lblCommitedOn);




        busexpense = itemView.findViewById(R.id.busexpense);


        btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
        btnViewDetails = itemView.findViewById(R.id.travelallowance);
        // lblAllocatedto = itemView.findViewById(R.id.alloctedto);
    }

    public void onBind(JobListTech.Jobs jobinfo, View.OnClickListener listener){
        mobile1.setText(jobinfo.mobile1);
        mobile2.setText(jobinfo.mobile2);
        lblJobName.setText(jobinfo.Complaint);
        lblAssignDate.setText(jobinfo.CommittedOn);
        lblAssignDate1.setText(jobinfo.JobDate);
        lblStatus.setText(jobinfo.MachineDetails);


        lblEmpName.setText(jobinfo.AttendedBy);


        lblType.setText(jobinfo.CustomerDetail);
//        lblCommitedDate.setText(jobinfo.CommittedOn);






        btnChangeStatus.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 3 ? View.GONE : View.VISIBLE);
          //btnViewDetails.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 2 ? View.GONE : View.VISIBLE);
        btnViewDetails.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 3  ? View.GONE : View.VISIBLE);

        busexpense.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 3  ? View.GONE : View.VISIBLE);
        mobile.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 3  ? View.GONE : View.VISIBLE);

        busexpense.setTag(jobinfo);
        busexpense.setOnClickListener(listener);

          btnViewDetails.setOnClickListener(listener);
          btnViewDetails.setTag(jobinfo);
        btnChangeStatus.setTag(jobinfo);
        btnChangeStatus.setOnClickListener(listener);

        mobile1.setOnClickListener(listener);
        mobile1.setTag(jobinfo);
        mobile2.setOnClickListener(listener);
        mobile2.setTag(jobinfo);

    }
}
