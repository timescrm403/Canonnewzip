package com.canonnew.ui.machinelist.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.canonnew.R;
import com.canonnew.model.MachineList;

import java.util.List;



public class MachineListAdapter extends RecyclerView.Adapter<MachineViewHolder> {

    private List<MachineList.MachineInfo> machineInfos;
    private LayoutInflater inflater;
    private View.OnClickListener onClickListener;

    public MachineListAdapter(Context context, List<MachineList.MachineInfo> machineInfos, View.OnClickListener onClickListener) {
        this.machineInfos = machineInfos;
        this.inflater = LayoutInflater.from(context);
        this.onClickListener = onClickListener;
    }

    @Override
    public MachineViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.view_holder_machine_list, parent, false);
        return new MachineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MachineViewHolder holder, int position) {
        holder.onBind(machineInfos.get(position), onClickListener);
    }

    @Override
    public int getItemCount() {
        return machineInfos != null ? machineInfos.size() : 0;
    }

    public void refreshItem(List<MachineList.MachineInfo> machineInfos){
        this.machineInfos = machineInfos;
        notifyDataSetChanged();
    }
}
