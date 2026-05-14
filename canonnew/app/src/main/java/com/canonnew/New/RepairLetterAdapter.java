package com.canonnew.New;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.canonnew.Map.Salesmodel;
import com.canonnew.R;
import com.canonnew.model.JobListTech;

import java.util.ArrayList;
import java.util.List;

public class RepairLetterAdapter extends RecyclerView.Adapter<RepairLetterAdapter.ViewHolder> implements Filterable {

    public List<JobListTech.Jobs> android;
    private List<JobListTech.Jobs> filterList;
    Context context;
    View.OnClickListener listener;
    RepairLetterFilter filter;


    public RepairLetterAdapter( Context context, List<JobListTech.Jobs>android,  View.OnClickListener listener) {
        this.android = android;
        this.context=context;
        this.listener = listener;
        this.filterList = android;
    }



    @Override
    public RepairLetterAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate( R.layout.estimate_layout, viewGroup, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(RepairLetterAdapter.ViewHolder holder, int i) {

        holder.lblJobName.setText( android.get( i ).Complaint);
        holder.lblType.setText( android.get( i ).CustomerDetail);
        holder.machineinfo.setText( android.get( i ).MachineDetails);
        holder.allocateDate.setText( android.get( i ).CommittedOn);
        holder.lblEmpName.setText( android.get( i ).AttendedBy);
        holder.lblAssignedDate1.setText( android.get( i ).JobDate);
        holder.update.setTag(android.get( i ));
        holder.update.setOnClickListener(listener);
    }
    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new RepairLetterFilter((ArrayList<JobListTech.Jobs>) filterList, this);
        }

        return filter;
    }
    @Override
    public int getItemCount() {
        return android.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        private TextView lblJobName,lblType,machineinfo,allocateDate,lblEmpName,lblAssignedDate1,update;
        private TextView empname;
        private TextView empid;
        private LinearLayout linear;
        public ViewHolder(View view) {
            super(view);

            lblEmpName = (TextView)view.findViewById(R.id.lblEmpName);
            allocateDate = (TextView)view.findViewById(R.id.allocateDate);
            machineinfo = (TextView)view.findViewById(R.id.lblStatus);
            lblJobName = view.findViewById(R.id.lblJobName);
            lblType = view.findViewById(R.id.lblType);
            lblAssignedDate1 = view.findViewById(R.id.lblAssignedDate1);
            update = view.findViewById(R.id.update);
            //linear = view.findViewById(R.id.linear);
            //tx = (TextView)view.findViewById(R.id.btnChangeStatus);



        }
    }
}
