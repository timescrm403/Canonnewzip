package com.canonnew.ui.joblist.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import java.util.ArrayList;



public class JobFragmentAdapter extends FragmentPagerAdapter {

    private ArrayList<Fragment> listFragments = new ArrayList<>();
    private ArrayList<String> lstFragmentTitle = new ArrayList<>();

    public JobFragmentAdapter(FragmentManager fm) {
        super(fm);
    }

    @Override
    public Fragment getItem(int position) {
        return listFragments.get(position);
    }

    @Override
    public int getCount() {
        return listFragments != null ? listFragments.size() : 0;
    }

    public void addFragment(Fragment fragment, String title) {
        listFragments.add(fragment);
        lstFragmentTitle.add(title);
    }

    @Override
    public CharSequence getPageTitle(int position) {
        return lstFragmentTitle.get(position);
    }

}
