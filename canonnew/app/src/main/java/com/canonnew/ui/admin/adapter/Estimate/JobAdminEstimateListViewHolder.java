package com.canonnew.ui.admin.adapter.Estimate;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.AdminJobData;

public class JobAdminEstimateListViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName;
   // private TextView lblAssignDate,lblAssignDate1;
    private TextView lblStatus;
    private TextView lblAssignDate,lblAssignDate1;
    // private TextView lblEmpName,lblWarrrantystatus,lblJobdetail;
    private TextView lblType;
    private TextView lblCommitedDate,lblCommitedDate1;
  //  private LinearLayout lnrJobs,reopenlayout,reopenlayout1;
    //private ImageView btnChangeStatus;
    private TextView btnChangeStatus;
    private Button btnViewDetails;

    public JobAdminEstimateListViewHolder(View itemView) {
        super(itemView);
        lblJobName = itemView.findViewById(R.id.lblJobName);
     //   lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblStatus = itemView.findViewById(R.id.lblStatus);
      //  lblEmpName = itemView.findViewById(R.id.lblEmpName);
       /* lblWarrrantystatus = itemView.findViewById(R.id.WStatus);
        lblJobdetail = itemView.findViewById(R.id.jobdetail);*/
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblAssignDate1 = itemView.findViewById(R.id.lblAssignedDate1);
        lblType = itemView.findViewById(R.id.lblType);
      //  lnrJobs = itemView.findViewById(R.id.lnrJob);
      //  reopenlayout = itemView.findViewById(R.id.reopenlayout);
        // lblCommitedDate = itemView.findViewById(R.id.lblCommitedOn);
        btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
        btnViewDetails = itemView.findViewById(R.id.btnViewDetails);

     //   lblAssignDate1 = itemView.findViewById(R.id.lblAssignedDate1);
        // lblCommitedDate1 = itemView.findViewById(R.id.lblCommitedOn1);
      //  reopenlayout1 = itemView.findViewById(R.id.reopenlayout1);
    }

    public void onBind(AdminJobData.Jobs jobinfo, View.OnClickListener listener){
        lblJobName.setText(jobinfo.Complaint);
       // lblAssignDate.setText(jobinfo.JobDate);
        lblAssignDate.setText(jobinfo.CommittedOn);
        lblAssignDate1.setText(jobinfo.JobDate);
        lblStatus.setText(jobinfo.MachineDetails);
        lblType.setText(jobinfo.CustomerDetail+"\n"+"Job Detail : "+jobinfo.Jobdetail);
        /*lblWarrrantystatus.setText(jobinfo.WarrantyStatus);
        lblJobdetail.setText(jobinfo.Jobdetail);*/
        // lblCommitedDate.setText(jobinfo.CommittedOn);
       /* if (jobinfo.AttendedBy!=null && !jobinfo.AttendedBy.equals("")){
            reopenlayout.setVisibility(View.VISIBLE);
            reopenlayout1.setVisibility(View.GONE);
            lblEmpName.setText(jobinfo.AttendedBy);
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

