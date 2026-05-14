package com.canonnew.ui.admin.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.canonnew.R;
import com.canonnew.model.Admin;

import java.util.List;

public class SuperAdminLocationAdapter extends RecyclerView.Adapter<SuperAdminViewholder>{
    private List<Admin.TechnicationList> locationlist;
    private LayoutInflater inflater;
    private View.OnClickListener listener;

    public SuperAdminLocationAdapter(Context context, List<Admin.TechnicationList> locationlist, View.OnClickListener listener) {
        this.locationlist = locationlist;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    public SuperAdminViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.getadminlist, parent, false);
        return new SuperAdminViewholder(view);
    }

    @Override
    public void onBindViewHolder(SuperAdminViewholder holder, int position) {
        holder.onBind(locationlist.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return locationlist != null ? locationlist.size() : 0;
    }

    public void refreshItem(List<Admin.TechnicationList> locationlist){
        this.locationlist = locationlist;
        //notifyDataSetChanged();
    }
}