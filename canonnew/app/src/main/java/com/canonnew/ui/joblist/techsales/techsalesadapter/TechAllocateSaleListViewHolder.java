package com.canonnew.ui.joblist.techsales.techsalesadapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.AdminSalesInfo;

public class TechAllocateSaleListViewHolder  extends RecyclerView.ViewHolder {

    private TextView lblJobName;
    private TextView lblAssignDate,lblAssignDate1,travel;
    private TextView lblStatus;
    private TextView lblEmpName,lblWarrrantystatus,lblJobdetail;
    private TextView lblType;
    private TextView lblCommitedDate,lblCommitedDate1;
    private LinearLayout lnrJobs,reopenlayout,reopenlayout1,mobilelayout,buslayout,travellayout,updatelayout;
    //private ImageView btnChangeStatus;
    private TextView btnChangeStatus;
    private Button btnViewDetails;

    public TechAllocateSaleListViewHolder(View itemView) {
        super(itemView);
        travel = itemView.findViewById(R.id.travelallowance);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblStatus = itemView.findViewById(R.id.lblStatus);
        lblEmpName = itemView.findViewById(R.id.lblEmpName);
        buslayout = itemView.findViewById(R.id.buslayout);
        travellayout = itemView.findViewById(R.id.travellayout);
        updatelayout = itemView.findViewById(R.id.updatelayout);
       /* lblWarrrantystatus = itemView.findViewById(R.id.WStatus);
        lblJobdetail = itemView.findViewById(R.id.jobdetail);*/
        lblType = itemView.findViewById(R.id.lblType);
        mobilelayout = itemView.findViewById(R.id.mobilelayout);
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
        travel.setVisibility(View.GONE);
        lblJobName.setText(jobinfo.customerId);
        lblAssignDate.setText(jobinfo.appointmentId);
        lblStatus.setText(jobinfo.description);
        lblType.setText(jobinfo.customerInfo);
        buslayout.setVisibility(View.GONE);
        travellayout.setVisibility(View.GONE);
        updatelayout.setVisibility(View.GONE);
        /*lblWarrrantystatus.setText(jobinfo.WarrantyStatus);
        lblJobdetail.setText(jobinfo.Jobdetail);*/
        // lblCommitedDate.setText(jobinfo.CommittedOn);

        lblEmpName.setText(jobinfo.callDate);
        mobilelayout.setVisibility(View.GONE);
        lblAssignDate1.setText(jobinfo.committedon);
        //  lblCommitedDate1.setText(jobinfo.CommittedOn);
        btnChangeStatus.setVisibility(View.GONE);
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


