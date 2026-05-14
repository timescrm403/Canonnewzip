package com.canonnew.ui.admin.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.canonnew.R;
import com.canonnew.model.HelpRequestList;

import java.util.ArrayList;
import java.util.List;

public class JobAdminRequestAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder>{

    private List<HelpRequestList.Detail> helpList;
    private View.OnClickListener listener;
    private LayoutInflater inflater;
    Context context;

    public JobAdminRequestAdapter(Context context, ArrayList<HelpRequestList.Detail> helpList,View.OnClickListener listener) {
        this.inflater = LayoutInflater.from(context);
        this.helpList = helpList;
        this.listener = listener;

    }


    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_request_list, parent, false);
        return new JobRequestViewHolder(itemView);
      /*  final MyViewHolder myHolder=new MyViewHolder(itemView);
        return  myHolder;*/
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        ((JobRequestViewHolder)holder).onBind(helpList.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return helpList.size();
    }
    public void refreshItem(List<HelpRequestList.Detail> helpList){
        this.helpList = helpList;
        notifyDataSetChanged();
    }



    private JobAdminRequestAdapter.StatusChangeListner listner;

    public void setStatusChangeListner(JobAdminRequestAdapter.StatusChangeListner listner){
        this.listner = listner;
    }

    public interface StatusChangeListner extends View.OnClickListener {
        void statusChanged();
    }
}
