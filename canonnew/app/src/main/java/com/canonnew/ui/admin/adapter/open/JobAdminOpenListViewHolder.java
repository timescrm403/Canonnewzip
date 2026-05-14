package com.canonnew.ui.admin.adapter.open;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.AdminJobData;

/*
public class JobAdminOpenListViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName;
    private TextView lblAssignDate,lblAssignDate1;
    private TextView lblStatus;
    private TextView lblEmpName;
    private TextView lblType;
    private TextView lblCommitedDate,lblCommitedDate1;
    private LinearLayout lnrJobs,reopenlayout,reopenlayout1;
    private ImageView btnChangeStatus;
    private Button btnViewDetails;

    public JobAdminOpenListViewHolder(View itemView) {
        super(itemView);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblStatus = itemView.findViewById(R.id.lblStatus);
        lblEmpName = itemView.findViewById(R.id.lblEmpName);
        lblType = itemView.findViewById(R.id.lblType);
        lnrJobs = itemView.findViewById(R.id.lnrJob);
        reopenlayout = itemView.findViewById(R.id.reopenlayout);
        lblCommitedDate = itemView.findViewById(R.id.lblCommitedOn);
        btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
        btnViewDetails = itemView.findViewById(R.id.btnViewDetails);

        lblAssignDate1 = itemView.findViewById(R.id.lblAssignedDate1);
        lblCommitedDate1 = itemView.findViewById(R.id.lblCommitedOn1);
        reopenlayout1 = itemView.findViewById(R.id.reopenlayout1);
    }

    public void onBind(AdminJobData.Jobs jobinfo, View.OnClickListener listener){
        lblJobName.setText(jobinfo.Complaint);
        lblAssignDate.setText(jobinfo.JobDate);
        lblStatus.setText(jobinfo.MachineDetails);
        // lblEmpName.setText(jobinfo.AttendedBy);
        lblType.setText(jobinfo.CustomerDetail);
        lblCommitedDate.setText(jobinfo.CommittedOn);
        if (jobinfo.AttendedBy!=null && !jobinfo.AttendedBy.equals("")){
            reopenlayout.setVisibility(View.VISIBLE);
            reopenlayout1.setVisibility(View.GONE);
            lblEmpName.setText(jobinfo.AttendedBy);
        }else{
            reopenlayout.setVisibility(View.GONE);
            reopenlayout1.setVisibility(View.VISIBLE);
            lblAssignDate1.setText(jobinfo.JobDate);
            lblCommitedDate1.setText(jobinfo.CommittedOn);
        }
//        btnChangeStatus.setVisibility(jobinfo.job_type == 1 ? View.GONE : View.VISIBLE);
//        btnViewDetails.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 2 ? View.GONE : View.VISIBLE);
        //btnViewDetails.setOnClickListener(listener);
        // btnViewDetails.setTag(jobinfo);
        btnChangeStatus.setTag(jobinfo);
        //btnChangeStatus.setText("Allocate");
        btnChangeStatus.setOnClickListener(listener);
        if (jobinfo != null) {

//
        }
    }
}
*/

public class JobAdminOpenListViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName;
    private TextView lblAssignDate,lblAssignDate1;
    private TextView lblStatus;
    private TextView lblEmpName,lblWarrrantystatus,lblJobdetail;
    private TextView lblType,jobdetails;
    private TextView lblAssignedDate2,demandeddate;
    private LinearLayout lnrJobs,reopenlayout,reopenlayout1;
    //private ImageView btnChangeStatus;
    private TextView btnChangeStatus;
    private Button btnViewDetails;

    public JobAdminOpenListViewHolder(View itemView) {
        super(itemView);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        demandeddate = itemView.findViewById(R.id.demandeddate);
        lblStatus = itemView.findViewById(R.id.lblStatus);
        lblEmpName = itemView.findViewById(R.id.lblEmpName);
        jobdetails = itemView.findViewById(R.id.jobdetails);

       /* lblWarrrantystatus = itemView.findViewById(R.id.WStatus);
        lblJobdetail = itemView.findViewById(R.id.jobdetail);*/
        lblType = itemView.findViewById(R.id.lblType);
        lnrJobs = itemView.findViewById(R.id.lnrJob);
       // reopenlayout = itemView.findViewById(R.id.reopenlayout);
        // lblCommitedDate = itemView.findViewById(R.id.lblCommitedOn);
        btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
        btnViewDetails = itemView.findViewById(R.id.btnViewDetails);

        lblAssignDate1 = itemView.findViewById(R.id.lblAssignedDate1);
       // lblCommitedDate1 = itemView.findViewById(R.id.lblCommitedOn1);
       // reopenlayout1 = itemView.findViewById(R.id.reopenlayout1);
    }

    public void onBind(AdminJobData.Jobs jobinfo, View.OnClickListener listener){
        lblJobName.setText(jobinfo.Complaint);
        lblAssignDate.setText(jobinfo.JobDate);
        demandeddate.setText(jobinfo.CommittedOn);
        lblStatus.setText(jobinfo.MachineDetails);
        lblType.setText(jobinfo.CustomerDetail);
        jobdetails.setText(jobinfo.Jobdetail);

        /*lblWarrrantystatus.setText(jobinfo.WarrantyStatus);
        lblJobdetail.setText(jobinfo.Jobdetail);*/
        // lblCommitedDate.setText(jobinfo.CommittedOn);

        /*if (jobinfo.AttendedBy!=null && !jobinfo.AttendedBy.equals("")){
            reopenlayout.setVisibility(View.VISIBLE);
            reopenlayout1.setVisibility(View.GONE);
           // lblEmpName.setText(jobinfo.AttendedBy);
        }else{
            reopenlayout.setVisibility(View.GONE);
            reopenlayout1.setVisibility(View.VISIBLE);
            lblAssignDate1.setText(jobinfo.JobDate);
            //  lblCommitedDate1.setText(jobinfo.CommittedOn);
        }*/

//        btnChangeStatus.setVisibility(jobinfo.job_type == 1 ? View.GONE : View.VISIBLE);
//        btnViewDetails.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 2 ? View.GONE : View.VISIBLE);
        //btnViewDetails.setOnClickListener(listener);
        // btnViewDetails.setTag(jobinfo);

        btnChangeStatus.setTag(jobinfo);
        //btnChangeStatus.setText("Allocate");
        btnChangeStatus.setOnClickListener(listener);
        if (jobinfo != null) {

//
        }
    }
}

