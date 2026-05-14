package com.canonnew.Map.TechSales;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.Map.ViewModel;
import com.canonnew.R;

import java.util.List;

public class CompletedViewAdapter extends RecyclerView.Adapter<CompletedViewAdapter.ViewHolder> {
    private List<ViewModel.OpenAppoinment> android;
    Context context;
    View.OnClickListener listener;


    public CompletedViewAdapter(Context context,List<ViewModel.OpenAppoinment>android) {
        this.android = android;
        this.context=context;
        //this.listener = listener;
    }



    @Override
    public CompletedViewAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate( R.layout.activity_tech_sales_view, viewGroup, false);
        return new CompletedViewAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CompletedViewAdapter.ViewHolder holder, int i) {

        holder.header.setText( android.get( i ).getProduct());
        holder.customerinfo.setText( android.get( i ).getModelName());
        holder.machineinfo.setText( android.get( i ).getQty());
        holder.tx.setText( android.get( i ).getSubDescription());
        holder.ty.setText( android.get( i ).getCustomerFeedback());
        holder.tt.setText( android.get( i ).getUpdated());
       // holder.linear.setTag(android.get( i ));
       // holder.linear.setOnClickListener(listener);
    }

    @Override
    public int getItemCount() {
        return android.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder{
        private TextView header,customerinfo,machineinfo,tx,ty,tt;
        private TextView empname;
        private TextView empid;
        private LinearLayout linear;
        public ViewHolder(View view) {
            super(view);


            header = view.findViewById(R.id.reportno);
            customerinfo = view.findViewById(R.id.esno);
            machineinfo = view.findViewById(R.id.emno);
            tx = view.findViewById(R.id.jsts);
            ty = view.findViewById(R.id.cusfeedback);
            tt = view.findViewById(R.id.typsrvc);





        }
    }
}
