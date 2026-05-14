package com.canonnew.ui.admin.sales.complete;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.AdminSalesInfo;

public class AppointmentCompleteListViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName;
    private TextView lblAssignDate,lblAssignDate1;
    private TextView lblStatus;
    private TextView lblStatusHeading;
    private TextView lblEmpName,lblWarrrantystatus,lblJobdetail;
    private TextView lblType;
    TextView view,close;
    private TextView lblCommitedDate,lblCommitedDate1;
    private LinearLayout lnrJobs,reopenlayout,reopenlayout1;
    //private ImageView btnChangeStatus;
    private TextView btnChangeStatus;
    private Button btnViewDetails;

    public AppointmentCompleteListViewHolder(View itemView) {
        super(itemView);
        view = itemView.findViewById(R.id.view);
        close = itemView.findViewById(R.id.close);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblStatus = itemView.findViewById(R.id.lblStatus);
        lblStatusHeading = itemView.findViewById(R.id.lblStatusHeading);
        lblEmpName = itemView.findViewById(R.id.lblEmpName);
       /* lblWarrrantystatus = itemView.findViewById(R.id.WStatus);
        lblJobdetail = itemView.findViewById(R.id.jobdetail);*/
        lblType = itemView.findViewById(R.id.lblType);
        lnrJobs = itemView.findViewById(R.id.lnrJob);
        reopenlayout = itemView.findViewById(R.id.reopenlayout);
        // lblCommitedDate = itemView.findViewById(R.id.lblCommitedOn);
        btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);
        btnViewDetails = itemView.findViewById(R.id.btnViewDetails);

        lblAssignDate1 = itemView.findViewById(R.id.lblAssignedDate1);
        // lblCommitedDate1 = itemView.findViewById(R.id.lblCommitedOn1);
        reopenlayout1 = itemView.findViewById(R.id.reopenlayout1);
    }

    public void onBind(AdminSalesInfo.Jobs jobinfo, View.OnClickListener listener){
        lblJobName.setText(jobinfo.customerId);
        lblAssignDate.setText(jobinfo.appointmentId);

        if (jobinfo.attendedby !=null && !jobinfo.attendedby.equals("")){
            lblStatus.setText(jobinfo.attendedby);
            lblStatusHeading.setVisibility(View.VISIBLE);
            lblStatus.setVisibility(View.VISIBLE);
        }else {
            lblStatusHeading.setVisibility(View.GONE);
            lblStatus.setVisibility(View.GONE);
        }
        lblType.setText(jobinfo.customerInfo);
        /*lblWarrrantystatus.setText(jobinfo.WarrantyStatus);
        lblJobdetail.setText(jobinfo.Jobdetail);*/
        // lblCommitedDate.setText(jobinfo.CommittedOn);

        lblEmpName.setText(jobinfo.callDate);

        lblAssignDate1.setText(jobinfo.committedon);
        //  lblCommitedDate1.setText(jobinfo.CommittedOn);

//        btnChangeStatus.setVisibility(jobinfo.job_type == 1 ? View.GONE : View.VISIBLE);
//        btnViewDetails.setVisibility(jobinfo.job_type == 1 || jobinfo.job_type == 2 ? View.GONE : View.VISIBLE);
        //btnViewDetails.setOnClickListener(listener);
        // btnViewDetails.setTag(jobinfo);
        btnChangeStatus.setTag(jobinfo);
        view.setTag(jobinfo);
        close.setTag(jobinfo);
        view.setOnClickListener(listener);
        close.setOnClickListener(listener);

        //btnChangeStatus.setText("Allocate");
        btnChangeStatus.setOnClickListener(listener);
        if (jobinfo != null) {

//
        }
    }
}
