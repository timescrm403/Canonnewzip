package com.canonnew.ui.admin.adapter.completed;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.AdminCompletedJobData;



public class JobAdminCompletedViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName;
    private TextView lblAssignDate;
    private TextView lblStatus;
    private TextView lblEmpName;
    private TextView lblType;
    private TextView lblReportNumber;
    private LinearLayout lnrJobs,Reportlayout;
    private TextView lblCompletedDate;
    /*private ImageView btnChangeStatus;
    private ImageView btnViewDetails;*/
    private TextView btnChangeStatus,downloadfsr;
    private TextView btnViewDetails;

    public JobAdminCompletedViewHolder(View itemView) {
        super(itemView);
        downloadfsr = itemView.findViewById(R.id.downloadfsr);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblStatus = itemView.findViewById(R.id.lblStatus);
        lblEmpName = itemView.findViewById(R.id.lblEmpName);
        lblType = itemView.findViewById(R.id.lblType);
        lnrJobs = itemView.findViewById(R.id.lnrJob);
        lblReportNumber = itemView.findViewById(R.id.lblReportNumber);
        Reportlayout = itemView.findViewById(R.id.Reportlayout);
        lblCompletedDate = itemView.findViewById(R.id.lblCommitedOn);
        btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
        btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
    }

    public void onBind(AdminCompletedJobData.CompletedJobs jobinfo, View.OnClickListener listener){
        lblJobName.setText(jobinfo.Complaint);
        lblAssignDate.setText(jobinfo.JobDate);
        lblStatus.setText(jobinfo.MachineDetails);
        lblEmpName.setText(jobinfo.AttendedBy);
        lblType.setText(jobinfo.CustomerDetail);
        lblCompletedDate.setText(jobinfo.UpdatedOn);
        if (jobinfo.ReportNumber!=null && !jobinfo.ReportNumber.equals("")){
            Reportlayout.setVisibility(View.VISIBLE);
            lblReportNumber.setText(jobinfo.ReportNumber);
        }else{
            Reportlayout.setVisibility(View.GONE);
        }
//        btnChangeStatus.setVisibility(jobinfo.job_type == 1 ? View.GONE : View.VISIBLE);
        btnViewDetails.setVisibility(View.VISIBLE);
        btnViewDetails.setOnClickListener(listener);
        btnViewDetails.setTag(jobinfo);
        btnChangeStatus.setTag(jobinfo);
        // btnChangeStatus.setText("Close");
        btnChangeStatus.setOnClickListener(listener);
        downloadfsr.setOnClickListener(listener);
        downloadfsr.setTag(jobinfo);

    }
}
