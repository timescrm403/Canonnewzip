package com.canonnew.Map;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.canonnew.Map.TechSalesFilter.AvailableStockFilter;
import com.canonnew.R;
import com.canonnew.model.HardwareList;
import com.canonnew.model.JobListTech;
import com.canonnew.model.NewInvoceList;

import java.util.ArrayList;
import java.util.List;

public class StockAdapter extends RecyclerView.Adapter<StockAdapter.MyViewHolder> implements Filterable {

    private List<HardwareList.MaterialDetail> hardwareList;
    public List<HardwareList.MaterialDetail> jobInfoList;
    AvailableStockFilter filter;
    Context context;

    public StockAdapter(Context context, List<HardwareList.MaterialDetail> hardwareList) {
        this.context = context;
        this.hardwareList = hardwareList;
        this.jobInfoList = hardwareList;

    }

    @NonNull
    @Override
    public StockAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.availablestockrecycle, parent, false);
        final StockAdapter.MyViewHolder myHolder = new StockAdapter.MyViewHolder(itemView);
        return myHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {

        holder.quantity.setText(jobInfoList.get(position).getQuantity());
        holder.description.setText(jobInfoList.get(position).getDescription());


    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public int getItemCount() {

        return jobInfoList != null ? jobInfoList.size() : 0;


    }

    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new AvailableStockFilter((ArrayList<HardwareList.MaterialDetail>) hardwareList, this);
        }

        return filter;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView description, quantity;

        // public RelativeLayout relativeLayout;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            description = (TextView) itemView.findViewById(R.id.description);
            quantity = (TextView) itemView.findViewById(R.id.quantity);


        }

        @Override
        public void onClick(View v) {
            switch (v.getId()) {


            }

        }


    }


}




