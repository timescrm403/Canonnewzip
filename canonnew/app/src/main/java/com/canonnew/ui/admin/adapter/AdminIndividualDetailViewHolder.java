package com.canonnew.ui.admin.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.GetAdminLocations;

public class AdminIndividualDetailViewHolder extends RecyclerView.ViewHolder {
    private TextView empname;
    private TextView empid;
    private LinearLayout linear;
    private TextView logintime;
    private TextView loginaddress;
    private TextView logouttime;
    private TextView logoutaddress;


    public AdminIndividualDetailViewHolder(View itemView) {
        super(itemView);

        empname=itemView.findViewById(R.id.adname);
        logintime = itemView.findViewById(R.id.logintime);
        loginaddress = itemView.findViewById(R.id.loginaddress);
        logouttime = itemView.findViewById(R.id.logouttime);
        logoutaddress = itemView.findViewById(R.id.logoutaddress);

    }

    public void onBind(GetAdminLocations.LoginHistory jobinfo, View.OnClickListener listener){
        if (jobinfo != null) {


            empname.setText(jobinfo.empname);
            logintime.setText(jobinfo.loginTime);
            logouttime.setText(jobinfo.logoutTime);

            loginaddress.setText(jobinfo.loginAddress);
//
            //logouttime.setText(jobinfo.loginPlace);
            logoutaddress.setText(jobinfo.logoutAddress);


        }
    }


}