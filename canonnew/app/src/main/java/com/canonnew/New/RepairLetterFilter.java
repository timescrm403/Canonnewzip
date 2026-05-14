package com.canonnew.New;

import android.widget.Filter;

import com.canonnew.model.JobListTech;

import java.util.ArrayList;

public class RepairLetterFilter extends Filter {
    RepairLetterAdapter adapter;
    ArrayList<JobListTech.Jobs> filterList;

    public RepairLetterFilter(ArrayList<JobListTech.Jobs> filterList, RepairLetterAdapter adapter) {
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
                    if (filterList.get(i).CustomerDetail.toUpperCase().contains(constraint)||filterList.get(i).JobId.toUpperCase().contains(constraint)||filterList.get(i).MachineDetails.toUpperCase().contains(constraint)||filterList.get(i).AttendedBy.toUpperCase().contains(constraint)||filterList.get(i).mobile2.toUpperCase().contains(constraint)||filterList.get(i).mobile1.toUpperCase().contains(constraint)) {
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

        adapter.android = (ArrayList<JobListTech.Jobs>) results.values;

        //REFRESH
        adapter.notifyDataSetChanged();
    }
}
