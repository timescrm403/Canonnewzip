package com.canonnew.Map.TechSalesFilter;

import android.widget.Filter;

import com.canonnew.Map.TechSales.TechNotIntrestAdapter;
import com.canonnew.model.NotInterest;
import com.canonnew.model.NotInterest1;
import com.canonnew.ui.admin.sales.NotInterestAdapter;

import java.util.ArrayList;

public class Adminnotinterestfilter  extends Filter {

    NotInterestAdapter adapter;

    ArrayList<NotInterest.NotInterestAppoinment> filterList;

    public Adminnotinterestfilter(ArrayList<NotInterest.NotInterestAppoinment> filterList, NotInterestAdapter adapter) {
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
            ArrayList<NotInterest.NotInterestAppoinment> filteredPlayers = new ArrayList<>();


            try {
                for (int i = 0; i < filterList.size(); i++) {

                    //CHECK
                    if (filterList.get(i).getCustomerInfo().toUpperCase().contains(constraint)||filterList.get(i).getAppointmentId().toUpperCase().contains(constraint)||filterList.get(i).getCallDate().toUpperCase().contains(constraint)||filterList.get(i).getCommittedon().toUpperCase().contains(constraint)) {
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

        adapter.calllaterlist = (ArrayList<NotInterest.NotInterestAppoinment>) results.values;
        //REFRESH
        adapter.notifyDataSetChanged();
    }
}



