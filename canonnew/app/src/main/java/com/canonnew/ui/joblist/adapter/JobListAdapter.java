package com.canonnew.ui.joblist.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.canonnew.R;
import com.canonnew.model.JobList;

import java.util.List;



public class JobListAdapter extends RecyclerView.Adapter<JobViewHolder> {

    private List<JobList.JobInfo> jobInfoList;
    private LayoutInflater inflater;
    private View.OnClickListener listener;

    public JobListAdapter(Context context, List<JobList.JobInfo> jobInfoList,View.OnClickListener listener) {
        this.jobInfoList = jobInfoList;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    @Override
    public JobViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.view_holder_job_list, parent, false);
        return new JobViewHolder(view);
    }

    @Override
    public void onBindViewHolder(JobViewHolder holder, int position) {
        holder.onBind(jobInfoList.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return jobInfoList != null ? jobInfoList.size() : 0;
    }

    public void refreshItem(List<JobList.JobInfo> jobInfoList){
        this.jobInfoList = jobInfoList;
        notifyDataSetChanged();
    }
}
