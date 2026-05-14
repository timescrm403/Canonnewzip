package com.canonnew.Map.TechSalesFilter;

import android.widget.Filter;

import com.canonnew.Map.StockAdapter;
import com.canonnew.model.HardwareList;
import com.canonnew.model.JobListTech;
import com.canonnew.ui.joblist.adapter.JobTechListAdapter;

import java.util.ArrayList;

public class AvailableStockFilter extends Filter {

    StockAdapter adapter;
    ArrayList<HardwareList.MaterialDetail> hardwareList;

    public AvailableStockFilter(ArrayList<HardwareList.MaterialDetail> filterList, StockAdapter adapter) {
        this.adapter = adapter;
        this.hardwareList = filterList;
    }


    @Override
    protected Filter.FilterResults performFiltering(CharSequence constraint) {
        Filter.FilterResults results = new Filter.FilterResults();

        //CHECK CONSTRAINT VALIDITY
        if (constraint != null && constraint.length() > 0) {
            //CHANGE TO UPPER
            constraint = constraint.toString().toUpperCase();
            //STORE OUR FILTERED PLAYERS
            ArrayList<HardwareList.MaterialDetail> filteredPlayers = new ArrayList<>();


            try {
                for (int i = 0; i < hardwareList.size(); i++) {

                    //CHECK
                    if (hardwareList.get(i).getDescription().toUpperCase().contains(constraint)) {
                        //ADD PLAYER TO FILTERED PLAYERS
                        filteredPlayers.add(hardwareList.get(i));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            results.count = filteredPlayers.size();
            results.values = filteredPlayers;
        } else {
            results.count = hardwareList.size();
            results.values = hardwareList;
        }

        return results;
    }

    @Override
    protected void publishResults(CharSequence constraint, Filter.FilterResults results) {

        adapter.jobInfoList = (ArrayList<HardwareList.MaterialDetail>) results.values;

        //REFRESH
        adapter.notifyDataSetChanged();
    }
}
