package com.canonnew.ui.admin.adapter.inprogress;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.AdminJobData;



/*public class JobAdminInProgressViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName;
    private TextView lblAssignDate;
    private TextView lblStatus;
    private TextView lblEmpName;
    private TextView lblType;
    private TextView lblCommitedDate;
    private LinearLayout lnrJobs;
    private ImageView btnChangeStatus;
    private Button btnViewDetails;

    public JobAdminInProgressViewHolder(View itemView) {
        super(itemView);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblStatus = itemView.findViewById(R.id.lblStatus);
        lblEmpName = itemView.findViewById(R.id.lblEmpName);
        lblType = itemView.findViewById(R.id.lblType);
        lnrJobs = itemView.findViewById(R.id.lnrJob);
        lblCommitedDate = itemView.findViewById(R.id.lblCommitedOn);
        btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
       // btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
    }

    public void onBind(AdminJobData.Jobs jobinfo, View.OnClickListener listener){
        lblJobName.setText(jobinfo.Complaint);
        lblAssignDate.setText(jobinfo.JobDate);
        lblStatus.setText(jobinfo.MachineDetails);
        lblEmpName.setText(jobinfo.AttendedBy);
        lblType.setText(jobinfo.CustomerDetail);
        lblCommitedDate.setText(jobinfo.CommittedOn);
       // btnViewDetails.setOnClickListener(listener);
       // btnViewDetails.setTag(jobinfo);
        btnChangeStatus.setVisibility(View.VISIBLE);
        btnChangeStatus.setTag(jobinfo);
       // btnChangeStatus.setText("Re-Allocate");
        btnChangeStatus.setOnClickListener(listener);
    }
}*/
public class JobAdminInProgressViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName;
    private TextView lblAssignDate,lblAssignDate1;
    private TextView lblStatus;
    private TextView lblEmpName,lblWarrrantystatus,lblJobdetail,jobdetails;;
    private TextView lblType;
    private TextView lblCommitedDate;
    private LinearLayout lnrJobs;
    private TextView btnChangeStatus;
    private Button btnViewDetails;

    public JobAdminInProgressViewHolder(View itemView) {
        super(itemView);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblAssignDate1 = itemView.findViewById(R.id.lblAssignedDate1);
        lblStatus = itemView.findViewById(R.id.lblStatus);
        lblEmpName = itemView.findViewById(R.id.lblEmpName);
       /*lblWarrrantystatus = itemView.findViewById(R.id.WStatus);
       lblJobdetail = itemView.findViewById(R.id.jobdetail);*/
        lblType = itemView.findViewById(R.id.lblType);
        lnrJobs = itemView.findViewById(R.id.lnrJob);
        jobdetails = itemView.findViewById(R.id.jobdetails);
        //  lblCommitedDate = itemView.findViewById(R.id.lblCommitedOn);
        btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
        // btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
    }

    public void onBind(AdminJobData.Jobs jobinfo, View.OnClickListener listener){
        lblJobName.setText(jobinfo.Complaint);
        lblAssignDate.setText(jobinfo.CommittedOn);
        lblAssignDate1.setText(jobinfo.JobDate);
        // lblStatus.setText(jobinfo.MachineDetails);
       /*lblWarrrantystatus.setText(jobinfo.WarrantyStatus);
       lblJobdetail.setText(jobinfo.Jobdetail);*/
        lblEmpName.setText(jobinfo.AttendedBy);
        // lblType.setText(jobinfo.CustomerDetail+","+jobinfo.Area);
       lblStatus.setText(jobinfo.MachineDetails);
        jobdetails.setText(jobinfo.Jobdetail);
        lblType.setText(jobinfo.CustomerDetail);
        // lblCommitedDate.setText(jobinfo.CommittedOn);
        // btnViewDetails.setOnClickListener(listener);
        // btnViewDetails.setTag(jobinfo);
        btnChangeStatus.setVisibility(View.VISIBLE);
        btnChangeStatus.setTag(jobinfo);
        // btnChangeStatus.setText("Re-Allocate");
        btnChangeStatus.setOnClickListener(listener);
    }
}
