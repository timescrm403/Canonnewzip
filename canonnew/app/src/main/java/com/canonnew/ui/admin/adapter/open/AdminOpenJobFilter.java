package com.canonnew.ui.admin.adapter.open;

import android.widget.Filter;

import com.canonnew.model.AdminJobData;

import java.util.ArrayList;

public class AdminOpenJobFilter extends Filter {

    JobAdminOpenListAdapter adapter;
    ArrayList<AdminJobData.Jobs> filterList;

    public AdminOpenJobFilter(ArrayList<AdminJobData.Jobs> filterList, JobAdminOpenListAdapter adapter) {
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
            ArrayList<AdminJobData.Jobs> filteredPlayers = new ArrayList<>();


            try {
                for (int i = 0; i < filterList.size(); i++) {

                    //CHECK
                    if (filterList.get(i).CustomerDetail.toUpperCase().contains(constraint)||filterList.get(i).JobId.toUpperCase().contains(constraint)||filterList.get(i).MachineDetails.toUpperCase().contains(constraint)||filterList.get(i).AttendedBy.toUpperCase().contains(constraint)) {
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

        adapter.jobInfoList = (ArrayList<AdminJobData.Jobs>) results.values;

        //REFRESH
        adapter.notifyDataSetChanged();
    }
}


