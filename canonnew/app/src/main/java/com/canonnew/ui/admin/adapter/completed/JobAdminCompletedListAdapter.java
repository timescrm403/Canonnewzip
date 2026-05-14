package com.canonnew.ui.admin.adapter.completed;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;

import com.canonnew.R;
import com.canonnew.model.AdminCompletedJobData;
import com.canonnew.ui.joblist.adapter.HeaderViewHolder;

import java.util.ArrayList;
import java.util.List;


public class JobAdminCompletedListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Filterable {

    public List<AdminCompletedJobData.CompletedJobs> jobInfoList;
    private List<AdminCompletedJobData.CompletedJobs> filterList;
    private LayoutInflater inflater;
    private final int VIEW_HEADER = 1;
    private final int VIEW_JOBS = 2;
    private int[] status;
    private View.OnClickListener listener;
    private AdminClosedJobFilter filter;

    public JobAdminCompletedListAdapter(Context context, List<AdminCompletedJobData.CompletedJobs> jobInfoList, View.OnClickListener listener) {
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
            View view = inflater.inflate(R.layout.view_holder_job_admin_complist, parent, false);
            return new JobAdminCompletedViewHolder(view);
        }

    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof JobAdminCompletedViewHolder){
            ((JobAdminCompletedViewHolder)holder).onBind(jobInfoList.get(position), listener);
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

    public void refreshItem(List<AdminCompletedJobData.CompletedJobs> jobInfoList){
        this.jobInfoList = jobInfoList;
        notifyDataSetChanged();
    }

    private StatusChangeListner listner;

    public void setStatusChangeListner(StatusChangeListner listner){
        this.listner = listner;
    }

    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new AdminClosedJobFilter((ArrayList<AdminCompletedJobData.CompletedJobs>) filterList, this);
        }

        return filter;
    }

    public interface StatusChangeListner{
        void statusChanged();
    }
}
