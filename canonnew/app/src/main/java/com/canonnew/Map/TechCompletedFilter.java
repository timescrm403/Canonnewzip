package com.canonnew.Map;

import android.widget.Filter;

import com.canonnew.model.JobListTech;
import com.canonnew.ui.joblist.adapter.JoblistCompltedadapter;


import java.util.ArrayList;

public class TechCompletedFilter extends Filter {
    JoblistCompltedadapter adapter;
    ArrayList<JobListTech.Jobs> filterList;

    public TechCompletedFilter(ArrayList<JobListTech.Jobs> filterList, JoblistCompltedadapter adapter) {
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
            ArrayList<JobListTech.Jobs> filteredPlayers = new ArrayList<>();


            try {
                for (int i = 0; i < filterList.size(); i++) {

                    //CHECK
                    if (filterList.get(i).CustomerDetail.toUpperCase().contains(constraint)||filterList.get(i).JobId.toUpperCase().contains(constraint)||filterList.get(i).MachineDetails.toUpperCase().contains(constraint)||filterList.get(i).ComplaintDetails.toUpperCase().contains(constraint)||filterList.get(i).Area.toUpperCase().contains(constraint)) {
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

        adapter.jobInfoList = (ArrayList<JobListTech.Jobs>) results.values;

        //REFRESH
        adapter.notifyDataSetChanged();
    }
}
