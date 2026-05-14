package com.canonnew.ui.admin.sales;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;

import com.canonnew.Map.TechSalesFilter.Adminnotinterestfilter;
import com.canonnew.Map.TechSalesFilter.Techcalllaterfilter;
import com.canonnew.Map.TechSalesFilter.Technotinterestfilter;
import com.canonnew.R;
import com.canonnew.model.CallLater;
import com.canonnew.model.NotInterest;

import java.util.ArrayList;
import java.util.List;

public class NotInterestAdapter extends RecyclerView.Adapter<NotInterestViewHolder> implements Filterable {
    public List<NotInterest.NotInterestAppoinment> calllaterlist;
    public List<NotInterest.NotInterestAppoinment> filterlist;
    private LayoutInflater inflater;
    private View.OnClickListener listener;
    private Adminnotinterestfilter filter;


    public NotInterestAdapter(Context context, List<NotInterest.NotInterestAppoinment> calllaterlist, View.OnClickListener listener)   {
        this.calllaterlist = calllaterlist;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
        this.filterlist=calllaterlist;
    }

    public NotInterestViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.view_holder_notinterestlist, parent, false);
        return new NotInterestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(NotInterestViewHolder holder, int position) {
        holder.onBind(calllaterlist.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return calllaterlist != null ? calllaterlist.size() : 0;
    }

    public void refreshItem(List<NotInterest.NotInterestAppoinment> locationlist){
        this.calllaterlist = locationlist;
        //notifyDataSetChanged();
    }

    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new Adminnotinterestfilter((ArrayList<NotInterest.NotInterestAppoinment>) filterlist, this);
        }

        return filter;
    }
}