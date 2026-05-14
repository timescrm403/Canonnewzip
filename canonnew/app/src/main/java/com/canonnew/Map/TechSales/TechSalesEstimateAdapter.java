package com.canonnew.Map.TechSales;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.Map.TechSalesFilter.TechSalesEstimateFilter;
import com.canonnew.R;
import com.canonnew.model.TechSalesEstimateModel;

import java.util.ArrayList;
import java.util.List;

public class TechSalesEstimateAdapter extends RecyclerView.Adapter<TechSalesEstimateAdapter.ViewHolder>  implements Filterable {

   // public ArrayList<AdminSalesInfo.Jobs> jobInfoList;
    public  List<TechSalesEstimateModel.QuoteAppoinment> android;
    Context context;
    View.OnClickListener listener;
    private TechSalesEstimateFilter filter;
     List<TechSalesEstimateModel.QuoteAppoinment> filterList;


    public TechSalesEstimateAdapter(Context context,List<TechSalesEstimateModel.QuoteAppoinment>android,View.OnClickListener listener) {
        this.android = android;
        this.context=context;
        this.listener = listener;
        this.filterList = android;
    }



    @Override
    public TechSalesEstimateAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate( R.layout.tech_sales_estimate_layout, viewGroup, false);
        return new TechSalesEstimateAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(TechSalesEstimateAdapter.ViewHolder holder, int i) {

        holder.lblType.setText( android.get( i ).getCustomerInfo());
        holder.lblStatus.setText( android.get( i ).getDescription());
        holder.lblAssignedDate1.setText( android.get( i ).getUpdated());
        holder.lblEmpName.setText( android.get( i ).getCallDate());
        holder.btnChangeStatus.setTag(android.get( i ));
        holder.btnChangeStatus.setOnClickListener(listener);
    }
    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new TechSalesEstimateFilter((ArrayList<TechSalesEstimateModel.QuoteAppoinment>) filterList, this);
        }

        return filter;
    }
    @Override
    public int getItemCount() {
        return android.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder{
        private TextView header,customerinfo,machineinfo,tx;
        private TextView btnChangeStatus;
        private TextView lblType,lblStatus,lblAssignedDate1,lblEmpName;
        private LinearLayout linear;
        public ViewHolder(View view) {
            super(view);

            //header = (TextView)view.findViewById(R.id.lblJobName);
            //customerinfo = (TextView)view.findViewById(R.id.lblType);
            //machineinfo = (TextView)view.findViewById(R.id.lblStatus);
            btnChangeStatus = view.findViewById(R.id.btnChangeStatus);
            lblType = view.findViewById(R.id.lblType);
            lblStatus = view.findViewById(R.id.lblStatus);
            lblAssignedDate1 = view.findViewById(R.id.lblAssignedDate1);
            lblEmpName = view.findViewById(R.id.lblEmpName);
           // empid = view.findViewById(R.id.empid);
           // linear = view.findViewById(R.id.linear);
            //tx = (TextView)view.findViewById(R.id.btnChangeStatus);



        }
    }

    public void refreshItem(List<TechSalesEstimateModel.QuoteAppoinment> android){
        this.android = android;
        notifyDataSetChanged();
    }
}
