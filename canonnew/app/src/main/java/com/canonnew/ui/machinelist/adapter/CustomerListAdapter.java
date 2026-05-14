package com.canonnew.ui.machinelist.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.canonnew.R;
import com.canonnew.model.NoOfMachines;

import java.util.ArrayList;

public class CustomerListAdapter extends RecyclerView.Adapter<CustomerViewHolder> {
    private ArrayList<NoOfMachines.CustomerInfo> ClientInfos;
    private LayoutInflater inflater;
    private View.OnClickListener onClickListener;

    public CustomerListAdapter(Context context, ArrayList<NoOfMachines.CustomerInfo> ClientInfos, View.OnClickListener onClickListener) {
        this.ClientInfos = ClientInfos;
        this.inflater = LayoutInflater.from(context);
        this.onClickListener = onClickListener;
    }

    @Override
    public CustomerViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.view_holder_customer_list, parent, false);
        return new CustomerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CustomerViewHolder holder, int position) {
        holder.onBind(ClientInfos.get(position), onClickListener);
    }



    @Override
    public int getItemCount() {
        return ClientInfos != null ? ClientInfos.size() : 0;
    }

      /* public void refreshItem(List<MachineList.MachineInfo> machineInfos){
           this.machineInfos = machineInfos;
           notifyDataSetChanged();
       }*/
}