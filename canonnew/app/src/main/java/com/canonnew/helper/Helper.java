package com.canonnew.helper;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

import com.canonnew.R;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;



public class Helper {
    public static boolean isConnected(Context context) {
        boolean NetworkState = false;

        try {
            ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo networkInfo = cm.getActiveNetworkInfo();
            if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnected()) {
                if (networkInfo.isRoaming()) {
                    // Roaming
                }
                int netType = networkInfo.getType();
                if (netType == ConnectivityManager.TYPE_WIFI) {
                    NetworkState = networkInfo.isConnected();
                } else if (netType == ConnectivityManager.TYPE_MOBILE) {
                    NetworkState = networkInfo.isConnected();
                } else {
                    NetworkState = false;
                }
            } else {
                NetworkState = false;
            }
        } catch (Exception e) {
            NetworkState = true;
        }
        return NetworkState;
    }
   public static void showAlert(Context context, String alertString) {

      AlertDialog.Builder alertDialog = new AlertDialog.Builder(context, R.style.MyDialogAnimationTheme);
        alertDialog.setMessage(alertString);
        alertDialog.setCancelable(false);
        alertDialog.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        alertDialog.show();
    }

   /* public static void showAlert(Activity context, String alertString) {
        //public static void showAlert(Activity context) {
        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(context);
// ...Irrelevant code for customizing the buttons and title
        LayoutInflater inflater = context.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.nointernet, null);
        dialogBuilder.setView(dialogView);
       *//* EditText editText = (EditText) dialogView.findViewById(R.id.label_field);
        editText.setText("test label");*//*
        AlertDialog alertDialog = dialogBuilder.create();
        alertDialog.show();

    }*/

    /**
     * Convert response body from input stream to string to process
     *
     * @param in Response as inputstream
     * @return response as string
     */
    public static String fromStream(InputStream in) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        StringBuilder out = new StringBuilder();
        String line;
        try {
            while ((line = reader.readLine()) != null) {
                out.append(line);
                out.append("\r\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return out.toString();
    }

    /**
     * Check given response is valid JSON format or not
     *
     * @param response Webservice response converted as String
     * @return is Valid JSON format or not
     */
    public static boolean isValidJSONFormat(String response) {
        if (response.startsWith("{") || response.startsWith("["))
            return true;
        return false;
    }
}
