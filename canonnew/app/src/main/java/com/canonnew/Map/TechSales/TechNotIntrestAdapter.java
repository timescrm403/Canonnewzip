package com.canonnew.Map.TechSales;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import com.canonnew.Map.TechSalesFilter.Techcalllaterfilter;
import com.canonnew.Map.TechSalesFilter.Technotinterestfilter;
import com.canonnew.R;
import com.canonnew.model.CallLater;
import com.canonnew.model.NotInterest1;

import java.util.ArrayList;
import java.util.List;

public class TechNotIntrestAdapter extends RecyclerView.Adapter<TechNotIntrestAdapter.ViewHolder> implements Filterable {
    public List<NotInterest1.NotInterstedAppoinment> calllaterlist;
    public List<NotInterest1.NotInterstedAppoinment> filterList;
    private LayoutInflater inflater;
    private View.OnClickListener listener;
    private Technotinterestfilter filter;


    public TechNotIntrestAdapter(Context context, List<NotInterest1.NotInterstedAppoinment> calllaterlist,View.OnClickListener listener) {
        this.calllaterlist = calllaterlist;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
        this.filterList=calllaterlist;
    }



    @Override
    public TechNotIntrestAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate( R.layout.view_holder_notinterestlist, viewGroup, false);
        return new TechNotIntrestAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(TechNotIntrestAdapter.ViewHolder holder, int i) {

        holder.Appointmentid.setText(calllaterlist.get(i).getAppointmentId());
        holder.Customerinfo.setText(calllaterlist.get(i).getCustomerInfo());
        holder.Status.setText(calllaterlist.get(i).getCustomerFeedBack());
        holder.CallDate.setText(calllaterlist.get(i).getCallDate());
        holder.Commitedon.setText(calllaterlist.get(i).getCommittedon());
        // holder.btnChangeStatus.setText(calllaterlist.get(i).getAppointmentId());
    }

    @Override
    public int getItemCount() {
        return calllaterlist.size();
    }

    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new Technotinterestfilter((ArrayList<NotInterest1.NotInterstedAppoinment>) filterList, this);
        }

        return filter;
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        private TextView Appointmentid;
        private TextView Customerinfo;
        private TextView Status;
        private TextView CallDate;
        private TextView Commitedon;
        public ViewHolder(View view) {
            super(view);

            Appointmentid = itemView.findViewById(R.id.appid);
            Customerinfo = itemView.findViewById(R.id.customerinfo);
            Status = itemView.findViewById(R.id.status);
            CallDate = itemView.findViewById(R.id.calldate);
            Commitedon = itemView.findViewById(R.id.commiton);



        }
    }
}
