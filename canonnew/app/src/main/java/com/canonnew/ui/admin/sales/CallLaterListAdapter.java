package com.canonnew.ui.admin.sales;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;

import com.canonnew.Map.TechSalesFilter.Admincalllaterfilter;
import com.canonnew.Map.TechSalesFilter.Techcalllaterfilter;
import com.canonnew.R;
import com.canonnew.model.CallLater;

import java.util.ArrayList;
import java.util.List;

public class CallLaterListAdapter extends RecyclerView.Adapter<CallListViewHolder> implements Filterable {
    public List<CallLater.CallBackAppoinment> calllaterlist;
    public List<CallLater.CallBackAppoinment> filterList;
    private LayoutInflater inflater;
    private View.OnClickListener listener;
    private Admincalllaterfilter filter;

    public CallLaterListAdapter(Context context, List<CallLater.CallBackAppoinment> calllaterlist, View.OnClickListener listener) {
        this.calllaterlist = calllaterlist;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
        this.filterList=calllaterlist;

    }

    public CallListViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.view_holder_calllaterlist, parent, false);
        return new CallListViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CallListViewHolder holder, int position) {
        holder.onBind(calllaterlist.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return calllaterlist != null ? calllaterlist.size() : 0;
    }

    public void refreshItem(List<CallLater.CallBackAppoinment> locationlist){
        this.calllaterlist = locationlist;
        //notifyDataSetChanged();
    }

    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new Admincalllaterfilter((ArrayList<CallLater.CallBackAppoinment>) filterList, this);
        }

        return filter;
    }
}