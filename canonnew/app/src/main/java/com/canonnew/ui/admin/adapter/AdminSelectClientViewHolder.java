package com.canonnew.ui.admin.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.CustomerData;

public class AdminSelectClientViewHolder extends RecyclerView.ViewHolder {

    private TextView lblJobName,aClientName,aClientSerial,aClientMobile,aClientAddress;
    private TextView lblAssignDate,lblAssignDate1;
    private TextView lblStatus;
    private TextView lblEmpName;
    private TextView lblType;
    private TextView lblCommitedDate,lblCommitedDate1;
    private LinearLayout lnrJobs,reopenlayout,reopenlayout1;
    private ImageView btnChangeStatus;
    private Button btnViewDetails;
    private LinearLayout cardView;

    public AdminSelectClientViewHolder(View itemView) {
        super(itemView);
        //  lblJobName = itemView.findViewById(R.id.lblJobName);
        aClientName = itemView.findViewById(R.id.name_id);
        aClientSerial = itemView.findViewById(R.id.aserial);
        aClientMobile = itemView.findViewById(R.id.amodel);
        aClientAddress = itemView.findViewById(R.id.adetails);
        cardView = itemView.findViewById(R.id.select_client_cardview);

    }

    public void onBind(CustomerData.CustomerInfo customerInfos, View.OnClickListener listener) {
        // lblJobName.setText(jobinfo.Complaint);
        aClientName.setText(customerInfos.CustomerName);
        aClientSerial.setText(customerInfos.SerialNum);
        aClientMobile.setText(customerInfos.mobile1);
        aClientAddress.setText(customerInfos.Address);
        cardView.setTag(customerInfos);
        cardView.setOnClickListener(listener);


    }
}
