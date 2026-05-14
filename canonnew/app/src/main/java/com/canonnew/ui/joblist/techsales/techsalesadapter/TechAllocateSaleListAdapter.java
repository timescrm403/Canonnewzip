package com.canonnew.ui.joblist.techsales.techsalesadapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;

import com.canonnew.Map.TechSalesFilter.TechSalesAllocatedFilter;
import com.canonnew.R;
import com.canonnew.model.AdminSalesInfo;
import com.canonnew.ui.joblist.adapter.HeaderViewHolder;

import java.util.ArrayList;
import java.util.List;

public class TechAllocateSaleListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Filterable {
    public List<AdminSalesInfo.Jobs> jobInfoList;
    private List<AdminSalesInfo.Jobs> filterList;
    private LayoutInflater inflater;
    private final int VIEW_HEADER = 1;
    private final int VIEW_JOBS = 2;
    private int[] status;
    private TechSalesAllocatedFilter filter;
    private View.OnClickListener listener;

    public TechAllocateSaleListAdapter(Context context, List<AdminSalesInfo.Jobs> jobInfoList, View.OnClickListener listener) {
        this.jobInfoList = jobInfoList;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
        this.filterList = jobInfoList;
    }
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == VIEW_HEADER){
            View view = inflater.inflate(R.layout.view_holder_header, parent, false);
            return new HeaderViewHolder(view);
        }else{
            View view = inflater.inflate(R.layout.view_holder_techappointments_inprog_salelist, parent, false);
            return new TechAllocateSaleListViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof TechAllocateSaleListViewHolder){
            ((TechAllocateSaleListViewHolder)holder).onBind(jobInfoList.get(position), listener);
        }else if (holder instanceof HeaderViewHolder){
            //  ((HeaderViewHolder)holder).onBind(jobInfoList.get(position).header);
        }
    }
    @Override
    public int getItemCount() {

        return jobInfoList != null ? jobInfoList.size() : 0;

    }

    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new TechSalesAllocatedFilter((ArrayList<AdminSalesInfo.Jobs>) filterList, this);
        }

        return filter;
    }

    public void refreshItem(List<AdminSalesInfo.Jobs> jobInfoList){
        this.jobInfoList = jobInfoList;
        notifyDataSetChanged();
    }
}


