package com.canonnew.ui.admin.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.Admin;

public class SuperAdminViewholder extends RecyclerView.ViewHolder {

    private TextView empname;
    private TextView empid;
    private LinearLayout linear;
    private TextView logintime;
    private TextView loginaddress;
    private TextView logouttime;
    private TextView logoutaddress;


    public SuperAdminViewholder(View itemView) {
        super(itemView);
        empname = itemView.findViewById(R.id.empname);
        empid = itemView.findViewById(R.id.empid);
        linear = itemView.findViewById(R.id.linear);
      /* logintime = itemView.findViewById(R.id.logintime);
       loginaddress = itemView.findViewById(R.id.loginaddress);
       logouttime = itemView.findViewById(R.id.logouttime);
       logoutaddress = itemView.findViewById(R.id.logoutaddress);*/

    }

    public void onBind(Admin.TechnicationList jobinfo, View.OnClickListener listener){
        if (jobinfo != null) {
            empname.setText(jobinfo.empname);
            empid.setText(jobinfo.empid);
            linear.setTag(jobinfo);
            linear.setOnClickListener(listener);


          /* loginaddress.setText(jobinfo.loginAddress);
//
           //logouttime.setText(jobinfo.loginPlace);
           logoutaddress.setText(jobinfo.logoutAddress);*/


        }
    }


}