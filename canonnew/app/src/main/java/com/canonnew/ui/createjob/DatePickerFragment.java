package com.canonnew.ui.createjob;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.PreferenceKeys;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;


@SuppressLint("ValidFragment")
public class DatePickerFragment extends DialogFragment implements
        DatePickerDialog.OnDateSetListener {
    TextView lblDob;

    public DatePickerFragment(TextView lblDob) {
        this.lblDob=lblDob;
        // TODO Auto-generated constructor stub
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        // Use the current date as the default date in the picker
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        // Create a new instance of DatePickerDialog and return it
        return new DatePickerDialog(getActivity(), this, year, month, day);
    }

    public void onDateSet(DatePicker view, int year, int month, int day) {
        if (view.isShown()) {
            //	Util.LOGV("isShown== =  >");

            Calendar c = Calendar.getInstance();
            SimpleDateFormat sdfs = new SimpleDateFormat("dd-MMM-yyyy");
            String strCurrentdate = sdfs.format(c.getTime());
            c.set(year, month, day);

            //c.add(Calendar.DATE, 4);

            SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");


            String strExpiryDate = sdf.format(c.getTime());

            Calendar c1= Calendar.getInstance();
            SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy");
            c1.add(Calendar.DATE, 4);


            String checkDate = sdf1.format(c1.getTime());

            Date selected_date = null;

            if (AppPreferences.getBooleanValue(getContext(), PreferenceKeys.keyIsAdmin)) {

                try {
                    selected_date = sdf.parse(strExpiryDate);

                    //int years = timeDifferenceInDays(strCurrentdate, strExpiryDate, "dd-MMM-yyyy");
                    if(selected_date.before(sdf.parse(strCurrentdate))){
                        Toast.makeText(getActivity(), "Please Choose valid date", Toast.LENGTH_LONG).show();
                        return;
                    }


                    lblDob.setTag(strCurrentdate);
                    lblDob.setText(sdf.format(selected_date));


                } catch (ParseException e) {
                    e.printStackTrace();
                }

            }
            else {

                try {
                    selected_date = sdf.parse(strExpiryDate);

                    //int years = timeDifferenceInDays(strCurrentdate, strExpiryDate, "dd-MMM-yyyy");
                   /* if(selected_date.before(sdf.parse(checkDate))){
                        Toast.makeText(getActivity(), "Please select 4+ days", Toast.LENGTH_LONG).show();
                        return;
                    }
*/

                    if(selected_date.before(sdf.parse(strCurrentdate))){
                        Toast.makeText(getActivity(), "Please Choose valid date", Toast.LENGTH_LONG).show();
                        return;
                    }

                    lblDob.setTag(strCurrentdate);
                    lblDob.setText(sdf.format(selected_date));


                } catch (ParseException e) {
                    e.printStackTrace();
                }

            }



        }


    }


    // Do something with the date chosen by the user

    private int timeDifferenceInDays(String time1, String time2, String timeformat) {
        SimpleDateFormat format = new SimpleDateFormat(timeformat);
        int days = 0;
        int diff = 0;
        try {
            Date Date1 = format.parse(time2);
            Date Date2 = format.parse(time1);
            long mills = Date1.getTime() - Date2.getTime();
            android.util.Log.v("Data1", "" + Date1.getTime());
            android.util.Log.v("Data2", "" + Date2.getTime());
            //	         int Hours = millis/(1000 * 60 * 60);
            days = (int) (mills / (1000 * 60 * 60 * 24));

            Calendar a = getCalendar(Date1);
            Calendar b = getCalendar(Date2);
            diff = b.get(Calendar.YEAR) - a.get(Calendar.YEAR);
            if (a.get(Calendar.MONTH) > b.get(Calendar.MONTH) ||
                    (a.get(Calendar.MONTH) == b.get(Calendar.MONTH) && a.get(Calendar.DATE) > b.get(Calendar.DATE))) {
                diff--;
            }

            android.util.Log.e("", "TIme difference " + mills + " " + days);
        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return diff;

    }

    private Calendar getCalendar(Date date) {
        Calendar cal = Calendar.getInstance(Locale.US);
        cal.setTime(date);
        return cal;
    }

}
