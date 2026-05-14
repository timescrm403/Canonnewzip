package com.canonnew.Map;


import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;



import java.util.List;

public class SuperAdminSalesAdapter extends RecyclerView.Adapter<SuperAdminSalesAdapter.ViewHolder>{

    private List<Salesmodel.SalesEmployee> android;
    Context context;
    View.OnClickListener listener;


    public SuperAdminSalesAdapter(Context context,List<Salesmodel.SalesEmployee>android,View.OnClickListener listener) {
        this.android = android;
        this.context=context;
        this.listener = listener;
    }



    @Override
    public SuperAdminSalesAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup,int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate( R.layout.techmap1, viewGroup, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(SuperAdminSalesAdapter.ViewHolder holder, int i) {

        holder.empid.setText( android.get( i ).getEmpId());
        holder.empname.setText( android.get( i ).getEmpName());
        holder.linear.setTag(android.get( i ));
        holder.linear.setOnClickListener(listener);
    }

    @Override
    public int getItemCount() {
        return android.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder{
        private TextView header,customerinfo,machineinfo,tx;
        private TextView empname;
        private TextView empid;
        private LinearLayout linear;
        public ViewHolder(View view) {
            super(view);

            //header = (TextView)view.findViewById(R.id.lblJobName);
            //customerinfo = (TextView)view.findViewById(R.id.lblType);
            //machineinfo = (TextView)view.findViewById(R.id.lblStatus);
            empname = view.findViewById(R.id.empname);
            empid = view.findViewById(R.id.empid);
            linear = view.findViewById(R.id.linear);
            //tx = (TextView)view.findViewById(R.id.btnChangeStatus);



        }
    }
}

