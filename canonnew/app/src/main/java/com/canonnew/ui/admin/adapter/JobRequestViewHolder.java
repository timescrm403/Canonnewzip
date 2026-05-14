package com.canonnew.ui.admin.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.HelpRequestList;

public class JobRequestViewHolder extends RecyclerView.ViewHolder {

    TextView txtPhoneNumber,txtDate,txtid;
    TextView Closereq;

    public JobRequestViewHolder(View itemView) {
        super(itemView);
        txtPhoneNumber = (TextView) itemView.findViewById(R.id.id_PhoneNum);
        txtDate = (TextView) itemView.findViewById(R.id.id_date);
        //txtid = (TextView) itemView.findViewById(R.id.id);

        Closereq=(TextView) itemView.findViewById(R.id.closereq);

    }

    public void onBind(HelpRequestList.Detail jobinfo, View.OnClickListener listener){
        txtPhoneNumber.setText(jobinfo.phoneNumber);
        txtDate.setText(jobinfo.dateCreated);
        // txtid.setText(jobinfo.id);
        Closereq.setOnClickListener(listener);
//        btnChangeStatus.setVisibility(jobinfo.job_type == 1 ? View.GONE : View.VISIBLE);

        Closereq.setTag(jobinfo);
    }
}