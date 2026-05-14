package com.canonnew.ui.admin.adapter.Estimate;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;

import com.canonnew.R;
import com.canonnew.model.AdminJobData;
import com.canonnew.ui.admin.adapter.open.JobAdminOpenListAdapter;
import com.canonnew.ui.joblist.adapter.HeaderViewHolder;

import java.util.ArrayList;
import java.util.List;

public class JobAdminEstimatedListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Filterable {

    public List<AdminJobData.Jobs> jobInfoList;
    private List<AdminJobData.Jobs> filterList;
    private LayoutInflater inflater;
    private final int VIEW_HEADER = 1;
    private final int VIEW_JOBS = 2;
    private int[] status;
    private AdminEstimateFilter filter;
    private View.OnClickListener listener;

    public JobAdminEstimatedListAdapter(Context context, List<AdminJobData.Jobs> jobInfoList, View.OnClickListener listener) {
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
            View view = inflater.inflate(R.layout.view_holder_admin_estimatelist, parent, false);
            return new JobAdminEstimateListViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof JobAdminEstimateListViewHolder){
            ((JobAdminEstimateListViewHolder)holder).onBind(jobInfoList.get(position), listener);
        }else if (holder instanceof HeaderViewHolder){
            ((HeaderViewHolder)holder).onBind(jobInfoList.get(position).header);
        }
    }

    @Override
    public int getItemCount() {
        return jobInfoList != null ? jobInfoList.size() : 0;
    }

    @Override
    public int getItemViewType(int position) {
        return !TextUtils.isEmpty(jobInfoList.get(position).header) ? VIEW_HEADER : VIEW_JOBS;
    }

    public void refreshItem(List<AdminJobData.Jobs> jobInfoList){
        this.jobInfoList = jobInfoList;
        notifyDataSetChanged();
    }
    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new AdminEstimateFilter((ArrayList<AdminJobData.Jobs>) filterList, this);
        }

        return filter;
    }

    private JobAdminOpenListAdapter.StatusChangeListner listner;

    public void setStatusChangeListner(JobAdminOpenListAdapter.StatusChangeListner listner){
        this.listner = listner;
    }

    public interface StatusChangeListner{
        void statusChanged();
    }
}


