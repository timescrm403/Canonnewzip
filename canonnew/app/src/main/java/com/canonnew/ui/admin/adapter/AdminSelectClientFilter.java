package com.canonnew.ui.admin.adapter;

import android.widget.Filter;

import com.canonnew.model.CustomerData;


import java.util.ArrayList;

public class AdminSelectClientFilter extends Filter {

    AdmSelectClientAdapter adapter;
    ArrayList<CustomerData.CustomerInfo> filterList;

    public AdminSelectClientFilter(ArrayList<CustomerData.CustomerInfo> filterList, AdmSelectClientAdapter adapter) {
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
            ArrayList<CustomerData.CustomerInfo> filteredPlayers = new ArrayList<>();


            try {
                for (int i = 0; i < filterList.size(); i++) {

                    //CHECK
                    if (filterList.get(i).CustomerName.toUpperCase().contains(constraint)||filterList.get(i).mobile1.toUpperCase().contains(constraint)) {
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

        adapter.customerInfos = (ArrayList<CustomerData.CustomerInfo>) results.values;

        //REFRESH
        adapter.notifyDataSetChanged();

    }

}
