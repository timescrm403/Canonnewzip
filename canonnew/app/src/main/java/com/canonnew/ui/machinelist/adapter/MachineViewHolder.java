package com.canonnew.ui.machinelist.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.MachineList;



public class MachineViewHolder extends RecyclerView.ViewHolder {

    private LinearLayout cardView1;
    private TextView lblMachineName;

    public MachineViewHolder(View itemView) {
        super(itemView);
        cardView1 = itemView.findViewById(R.id.cardView1);
        lblMachineName = itemView.findViewById(R.id.lblMachineName);
    }

    public void onBind(MachineList.MachineInfo machineInfo, View.OnClickListener onClickListener){
        if (machineInfo != null) {
            lblMachineName.setText(machineInfo.MachineInfo);
            cardView1.setTag(machineInfo);
            cardView1.setOnClickListener(onClickListener);
        }
    }
}