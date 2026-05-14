package com.canonnew.ui.admin.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;

import com.canonnew.R;
import com.canonnew.model.CustomerData;
import com.canonnew.ui.joblist.adapter.HeaderViewHolder;

import java.util.ArrayList;
import java.util.List;

public class AdmSelectClientAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Filterable {

    public List<CustomerData.CustomerInfo> customerInfos;
    public List<CustomerData.CustomerInfo> filterList;
    private LayoutInflater inflater;
    private final int VIEW_HEADER = 1;
    private final int VIEW_JOBS = 2;
    private int[] status;
    private AdminSelectClientFilter filter;
    private View.OnClickListener listener;

    public AdmSelectClientAdapter(Context context, List<CustomerData.CustomerInfo> customerInfos, View.OnClickListener listener) {
        this.customerInfos = customerInfos;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
        this.filterList = customerInfos;
    }


    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == VIEW_HEADER){
            View view = inflater.inflate(R.layout.view_holder_header, parent, false);
            return new HeaderViewHolder(view);
        }else{
            View view = inflater.inflate(R.layout.view_holder_admin_select_client, parent, false);
            return new AdminSelectClientViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof AdminSelectClientViewHolder){
            ((AdminSelectClientViewHolder)holder).onBind(customerInfos.get(position), listener);
        }else if (holder instanceof HeaderViewHolder){
            ((HeaderViewHolder)holder).onBind(customerInfos.get(position).header);
        }
    }

    @Override
    public int getItemCount() {
        return customerInfos != null ? customerInfos.size() : 0;
    }

    @Override
    public int getItemViewType(int position) {
        return !TextUtils.isEmpty(customerInfos.get(position).header) ? VIEW_HEADER : VIEW_JOBS;
    }



    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new AdminSelectClientFilter((ArrayList<CustomerData.CustomerInfo>) filterList, this);
        }

        return filter;
    }
}