package com.canonnew.ui.admin.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.canonnew.R;
import com.canonnew.model.GetAdminLocations;

import java.util.List;

public class AdminIndividualDetailAdapter extends RecyclerView.Adapter<AdminIndividualDetailViewHolder>{
    private List<GetAdminLocations.LoginHistory> locationlist;
    private LayoutInflater inflater;
    private View.OnClickListener listener;

    public AdminIndividualDetailAdapter(Context context, List<GetAdminLocations.LoginHistory> locationlist, View.OnClickListener listener) {
        this.locationlist = locationlist;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    public AdminIndividualDetailViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.getadminlocations, parent, false);
        return new AdminIndividualDetailViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AdminIndividualDetailViewHolder holder, int position) {
        holder.onBind(locationlist.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return locationlist != null ? locationlist.size() : 0;
    }

    public void refreshItem(List<GetAdminLocations.LoginHistory> locationlist){
        this.locationlist = locationlist;
        //notifyDataSetChanged();
    }
}