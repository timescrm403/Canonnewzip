package com.canonnew.ui.admin.sales.inprogress;

import android.widget.Filter;

import com.canonnew.model.AdminSalesInfo;

import java.util.ArrayList;

public class AppointmentInprogressFilter extends Filter {

    AppointmentInprogressListAdapter adapter;
    ArrayList<AdminSalesInfo.Jobs> filterList;

    public AppointmentInprogressFilter(ArrayList<AdminSalesInfo.Jobs> filterList, AppointmentInprogressListAdapter adapter) {
        this.adapter = adapter;
        this.filterList = filterList;
    }


    @Override
    protected Filter.FilterResults performFiltering(CharSequence constraint) {
        Filter.FilterResults results = new Filter.FilterResults();

        //CHECK CONSTRAINT VALIDITY
        if (constraint != null && constraint.length() > 0) {
            //CHANGE TO UPPER
            constraint = constraint.toString().toUpperCase();
            //STORE OUR FILTERED PLAYERS
            ArrayList<AdminSalesInfo.Jobs> filteredPlayers = new ArrayList<>();


            try {
                for (int i = 0; i < filterList.size(); i++) {

                    //CHECK
                    if (filterList.get(i).customerInfo.toUpperCase().contains(constraint)||filterList.get(i).appointmentId.toUpperCase().contains(constraint)) {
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
    protected void publishResults(CharSequence constraint, Filter.FilterResults results) {

        adapter.jobInfoList = (ArrayList<AdminSalesInfo.Jobs>) results.values;

        //REFRESH
        adapter.notifyDataSetChanged();
    }
}
