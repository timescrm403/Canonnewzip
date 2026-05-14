package com.canonnew.ui.joblist.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;



public class HeaderViewHolder extends RecyclerView.ViewHolder {
    private TextView lblHeader;
    public HeaderViewHolder(View itemView) {
        super(itemView);
        lblHeader = (TextView) itemView;
    }

    public void onBind(String header){
        lblHeader.setText(header);
    }

}
