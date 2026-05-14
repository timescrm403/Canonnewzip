package com.canonnew.ui.joblist.adapter;

import android.graphics.Color;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.JobList;



public class  JobViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName;
    private TextView lblAssignDate;
    private TextView lblStatus;
    private TextView lblEmpName;
    private TextView lblType;
    private Button btnViewDetails;


    public JobViewHolder(View itemView) {
        super(itemView);
        lblJobName = itemView.findViewById(R.id.lblJobName);
        lblAssignDate = itemView.findViewById(R.id.lblAssignedDate);
        lblStatus = itemView.findViewById(R.id.lblStatus);
        // lblEmpName = itemView.findViewById(R.id.lblEmpName);
        lblType = itemView.findViewById(R.id.lblType);
        btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
    }

    public void onBind(JobList.JobInfo jobinfo, View.OnClickListener listener){
        if (jobinfo != null) {
            lblJobName.setText(jobinfo.Complaint);
            lblAssignDate.setText(jobinfo.Job_Date);


            lblStatus.setText(jobinfo.Status);
            lblType.setText(jobinfo.Type);

            if (jobinfo.Status.equalsIgnoreCase("Open")){
                lblStatus.setTextColor(Color.parseColor("#5CC615"));
            }
            else if (jobinfo.Status.equalsIgnoreCase("Inprogress")){
                lblStatus.setTextColor(Color.parseColor("#5CC615"));
            }
            else if (jobinfo.Status.equalsIgnoreCase("Completed")){
                lblStatus.setTextColor(Color.parseColor("#ff3333"));
            }
            else if (jobinfo.Status.equalsIgnoreCase("Reopen")){
                lblStatus.setTextColor(Color.parseColor("#5CC615"));
            }
            else if (jobinfo.Status.equalsIgnoreCase("Closed")){
                lblStatus.setTextColor(Color.parseColor("#3377ff"));
            }
            else {
                lblStatus.setTextColor(Color.parseColor("#5CC615"));
            }


            //lblEmpName.setText("Emp Assigned: "+jobinfo.EmpName);

            btnViewDetails.setOnClickListener(listener);
            btnViewDetails.setTag(jobinfo);

        }
    }
}