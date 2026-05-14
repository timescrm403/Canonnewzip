package com.canonnew.ui.joblist.techsales.techsalesadapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.AdminSalesInfo;

public class TechInprogSaleListViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName,mobile1,mobile2;
    private TextView lblAssignDate,lblAssignDate1,busexpense1;
    private TextView lblStatus;
    private TextView lblEmpName,lblWarrrantystatus,lblJobdetail;
    private TextView lblType;
    private TextView lblCommitedDate,lblCommitedDate1;
    private LinearLayout lnrJobs,reopenlayout,reopenlayout1,mobile;
    //private ImageView btnChangeStatus;
    private TextView btnChangeStatus,travelallowance;
    private Button btnViewDetails;

    public TechInprogSaleListViewHolder(View itemView) {
        super(itemView);
        mobile1 = itemView.findViewById(R.id.mobile1);
        mobile2 = itemView.findViewById(R.id.mobile2);
        mobile = itemView.findViewById(R.id.mobile);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblStatus = itemView.findViewById(R.id.lblStatus);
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
         travelallowance = itemView.findViewById(R.id.travelallowance);
        reopenlayout1 = itemView.findViewById(R.id.reopenlayout1);

        busexpense1 = itemView.findViewById(R.id.busexpense);
    }

    public void onBind(AdminSalesInfo.Jobs jobinfo, View.OnClickListener listener){
        mobile1.setText(jobinfo.mobile1);
        mobile2.setText(jobinfo.mobile2);
        lblJobName.setText(jobinfo.customerId);
        lblAssignDate.setText(jobinfo.appointmentId);
        lblStatus.setText(jobinfo.description);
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

        busexpense1.setTag(jobinfo);
        //btnChangeStatus.setText("Allocate");
        busexpense1.setOnClickListener(listener);

        travelallowance.setTag(jobinfo);
        //btnChangeStatus.setText("Allocate");
        travelallowance.setOnClickListener(listener);
        btnChangeStatus.setTag(jobinfo);
        mobile1.setOnClickListener(listener);
        mobile1.setTag(jobinfo);
        mobile2.setOnClickListener(listener);
        mobile2.setTag(jobinfo);

        //btnChangeStatus.setText("Allocate");
        btnChangeStatus.setOnClickListener(listener);
        if (jobinfo != null) {
//
        }
    }
}

