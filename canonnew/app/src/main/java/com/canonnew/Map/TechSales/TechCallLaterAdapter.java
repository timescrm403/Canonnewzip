package com.canonnew.Map.TechSales;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import com.canonnew.Map.TechSalesFilter.TechSalesInProgressFilter;
import com.canonnew.Map.TechSalesFilter.Techcalllaterfilter;
import com.canonnew.R;
import com.canonnew.model.AdminSalesInfo;
import com.canonnew.model.CallLater;

import java.util.ArrayList;
import java.util.List;

public class TechCallLaterAdapter extends RecyclerView.Adapter<TechCallLaterAdapter.ViewHolder>implements Filterable {
    public List<CallLater.CallBackAppoinment> calllaterlist;
    public List<CallLater.CallBackAppoinment> filterList;
    Context context;
    View.OnClickListener listener;
    private Techcalllaterfilter filter;


    public TechCallLaterAdapter(Context context, List<CallLater.CallBackAppoinment> calllaterlist,View.OnClickListener listener) {
        this.calllaterlist = calllaterlist;
        this.context=context;
        this.listener = listener;
        this.filterList = calllaterlist;
    }



    @Override
    public TechCallLaterAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate( R.layout.view_holder_calllaterlist, viewGroup, false);
        return new TechCallLaterAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(TechCallLaterAdapter.ViewHolder holder, int i) {

        holder.Appointmentid.setText(calllaterlist.get(i).getAppointmentId());
        holder.Customerinfo.setText(calllaterlist.get(i).getCustomerInfo());
        holder.Status.setText(calllaterlist.get(i).getCustomerFeedBack());
        holder.CallDate.setText(calllaterlist.get(i).getFollowupDate());
        holder.Followup.setText(calllaterlist.get(i).getAttendedby());
        holder.btnChangeStatus.setTag(calllaterlist.get(i));
        holder.btnChangeStatus.setOnClickListener(listener);
    }

    @Override
    public int getItemCount() {
        return calllaterlist != null ? calllaterlist.size() : 0;
    }

    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new Techcalllaterfilter((ArrayList<CallLater.CallBackAppoinment>) filterList, this);
        }

        return filter;
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        private TextView Appointmentid;
        private TextView Customerinfo;
        private TextView Status;
        private TextView CallDate;
        private TextView Followup;
        private TextView btnChangeStatus;
        public ViewHolder(View view) {
            super(view);

            Appointmentid = itemView.findViewById(R.id.appid);
            Customerinfo = itemView.findViewById(R.id.customerinfo);
            Status = itemView.findViewById(R.id.status);
            CallDate = itemView.findViewById(R.id.calldate);
            Followup = itemView.findViewById(R.id.followup);
            btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);



        }
    }
}
