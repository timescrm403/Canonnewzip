package com.canonnew.ui.machinelist.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.NoOfMachines;

public class CustomerViewHolder extends RecyclerView.ViewHolder {

    private LinearLayout cardView1;
    private TextView lblMachineName;
    private TextView Headline;

    public CustomerViewHolder(View itemView) {
        super(itemView);
        cardView1 = itemView.findViewById(R.id.cardView12);
        lblMachineName = itemView.findViewById(R.id.lblMachineName);
        //  Headline=itemView.findViewById(R.id.customerdetails);
    }

    public void onBind(NoOfMachines.CustomerInfo machineInfo, View.OnClickListener onClickListener){
        if (machineInfo != null) {
            //  Headline.setText("Client Details");
            lblMachineName.setText(machineInfo.getCustomerName());
            cardView1.setTag(machineInfo);
            cardView1.setOnClickListener(onClickListener);
        }
    }
}