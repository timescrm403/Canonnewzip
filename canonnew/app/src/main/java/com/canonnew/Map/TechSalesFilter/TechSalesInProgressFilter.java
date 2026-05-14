package com.canonnew.Map.TechSalesFilter;

import android.widget.Filter;

import com.canonnew.model.AdminSalesInfo;
import com.canonnew.ui.joblist.techsales.techsalesadapter.TechInprogressSaleListAdapter;

import java.util.ArrayList;

public class TechSalesInProgressFilter extends Filter {

    TechInprogressSaleListAdapter adapter;
    ArrayList<AdminSalesInfo.Jobs> filterList;

    public TechSalesInProgressFilter(ArrayList<AdminSalesInfo.Jobs> filterList, TechInprogressSaleListAdapter adapter) {
        this.adapter = adapter;
        this.filterList = filterList;
    }



    @Override
    protected FilterResults performFiltering(CharSequence constraint) {
        FilterResults results = new FilterResults();

        //CHECK CONSTRAINT VALIDITY
        if (constraint != null && constraint.length() > 0) {
            //CHANGE TO UPPER
            constraint = constraint.toString().toUpperCase();
            //STORE OUR FILTERED PLAYERS
            ArrayList<AdminSalesInfo.Jobs> filteredPlayers = new ArrayList<>();


            try {
                for (int i = 0; i < filterList.size(); i++) {

                    //CHECK
                    if (filterList.get(i).getCustomerInfo().toUpperCase().contains(constraint)||filterList.get(i).getAppointmentId().toUpperCase().contains(constraint)||filterList.get(i).getDescription().toUpperCase().contains(constraint)||filterList.get(i).getAppointmentStatus().toUpperCase().contains(constraint)) {
                        //ADD PLAYER TO FILTERED PLAYERS
                        filteredPlayers.add(filterList.get(i));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            results.count = filteredPlayers.size();
            results.values = filteredPlayers;
        } else {
            results.count = filterList.size();
            results.values = filterList;
        }

        return results;
    }

    @Override
    protected void publishResults(CharSequence constraint, FilterResults results) {

        adapter.jobInfoList = (ArrayList<AdminSalesInfo.Jobs>) results.values;
        //REFRESH
        adapter.notifyDataSetChanged();
    }
}
