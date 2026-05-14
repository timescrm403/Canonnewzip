package com.canonnew.ui.joblist.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.JobListTech;

/*
public class JobTechCompleteViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName;
    private TextView lblAssignDate;
    private TextView lblStatus;
    private TextView lblEmpName;
    private TextView lblType;
    private TextView lblCommitedDate;
    private TextView lblReportNumber;
    private LinearLayout lnrJobs,Reportlayout;
    private TextView lblAllocatedto;
    private ImageView btnChangeStatus;
    private ImageView btnViewDetails;

    public JobTechCompleteViewHolder(View itemView) {
        super(itemView);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblStatus = itemView.findViewById(R.id.lblStatus);
        lblEmpName = itemView.findViewById(R.id.lblEmpName);
        lblType = itemView.findViewById(R.id.lblType);
        lnrJobs = itemView.findViewById(R.id.lnrJob);
        lblCommitedDate = itemView.findViewById(R.id.lblCommitedOn);
        btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
        btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
      //  lblAllocatedto = itemView.findViewById(R.id.alloctedto);
        lblReportNumber = itemView.findViewById(R.id.lblReportNumber);
        Reportlayout = itemView.findViewById(R.id.Reportlayout);
    }

    public void onBind(JobListTech.Jobs jobinfo, View.OnClickListener listener){
        lblJobName.setText(jobinfo.Complaint);
        lblAssignDate.setText(jobinfo.JobDate);
        lblStatus.setText(jobinfo.MachineDetails);
        lblEmpName.setText(jobinfo.AttendedBy);
        lblType.setText(jobinfo.CustomerDetail);
        lblCommitedDate.setText(jobinfo.UpdatedOn);
        if (jobinfo.ReportNumber!=null && !jobinfo.ReportNumber.equals("")){
            Reportlayout.setVisibility(View.VISIBLE);
            lblReportNumber.setText(jobinfo.ReportNumber);
        }else{
            Reportlayout.setVisibility(View.GONE);
        }
        btnChangeStatus.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 3 ? View.GONE : View.VISIBLE);
        btnViewDetails.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 2 ? View.GONE : View.VISIBLE);
        btnViewDetails.setOnClickListener(listener);
        btnViewDetails.setTag(jobinfo);
        btnChangeStatus.setTag(jobinfo);
        btnChangeStatus.setOnClickListener(listener);

    }
}*/
public class JobTechCompleteViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName;
    private TextView lblAssignDate;
    private TextView lblStatus;
    private TextView lblEmpName;
    private TextView lblType;
    private TextView lblCommitedDate;
    private TextView lblReportNumber;
    private LinearLayout lnrJobs,Reportlayout;
    private TextView lblAllocatedto;
   /* private ImageView btnChangeStatus;
    private ImageView btnViewDetails;*/
    private TextView btnChangeStatus;
    private TextView btnViewDetails;


    public JobTechCompleteViewHolder(View itemView) {
        super(itemView);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblStatus = itemView.findViewById(R.id.lblStatus);
        lblEmpName = itemView.findViewById(R.id.lblEmpName);
        lblType = itemView.findViewById(R.id.lblType);
        lnrJobs = itemView.findViewById(R.id.lnrJob);
        lblCommitedDate = itemView.findViewById(R.id.lblCommitedOn);
       // btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
        btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
        //  lblAllocatedto = itemView.findViewById(R.id.alloctedto);
        lblReportNumber = itemView.findViewById(R.id.lblReportNumber);
        Reportlayout = itemView.findViewById(R.id.Reportlayout);
    }

    public void onBind(JobListTech.Jobs jobinfo, View.OnClickListener listener){
        lblJobName.setText(jobinfo.Complaint);
        lblAssignDate.setText(jobinfo.JobDate);
        lblStatus.setText(jobinfo.MachineDetails);
        lblEmpName.setText(jobinfo.AttendedBy);
        lblType.setText(jobinfo.CustomerDetail);
        lblCommitedDate.setText(jobinfo.UpdatedOn);
        if (jobinfo.ReportNumber!=null && !jobinfo.ReportNumber.equals("")){
            Reportlayout.setVisibility(View.VISIBLE);
            lblReportNumber.setText(jobinfo.ReportNumber);
        }else{
            Reportlayout.setVisibility(View.GONE);
        }
      //  btnChangeStatus.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 3 ? View.GONE : View.VISIBLE);
        btnViewDetails.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 2 ? View.GONE : View.VISIBLE);
        btnViewDetails.setOnClickListener(listener);
        btnViewDetails.setTag(jobinfo);
       // btnChangeStatus.setTag(jobinfo);
       // btnChangeStatus.setOnClickListener(listener);

    }
}