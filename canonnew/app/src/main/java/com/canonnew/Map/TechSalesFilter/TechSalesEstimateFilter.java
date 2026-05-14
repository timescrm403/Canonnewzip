package com.canonnew.Map.TechSalesFilter;

import android.widget.Filter;

import com.canonnew.Map.TechSales.TechSalesEstimateAdapter;
import com.canonnew.model.TechSalesEstimateModel;

import java.util.ArrayList;

public class TechSalesEstimateFilter extends Filter {

    TechSalesEstimateAdapter adapter;
    ArrayList<TechSalesEstimateModel.QuoteAppoinment> filterList;

    public TechSalesEstimateFilter(ArrayList<TechSalesEstimateModel.QuoteAppoinment> filterList, TechSalesEstimateAdapter adapter) {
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
            ArrayList<TechSalesEstimateModel.QuoteAppoinment> filteredPlayers = new ArrayList<>();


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

        adapter.android = (ArrayList<TechSalesEstimateModel.QuoteAppoinment>) results.values;
        //REFRESH
        adapter.notifyDataSetChanged();
    }
}
