package com.canonnew.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import androidx.appcompat.app.AppCompatActivity;
import android.view.Window;
import android.view.WindowManager;

import com.canonnew.R;


public class BaseAppcompatActivty extends AppCompatActivity {

    private static ProgressDialog progressDialog;

    public static void showLoadingDialog(Context context) {
        progressDialog = new ProgressDialog(context);
        progressDialog.show();
        if (progressDialog.getWindow() != null) {
            progressDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }
        progressDialog.setContentView(R.layout.custom_loading);
        progressDialog.setIndeterminate(true);
        progressDialog.setCancelable(false);
        WindowManager.LayoutParams lp = progressDialog.getWindow().getAttributes();
        Window window = progressDialog.getWindow();
        lp.copyFrom(window.getAttributes());
        lp.width = WindowManager.LayoutParams.MATCH_PARENT;
        lp.height = WindowManager.LayoutParams.MATCH_PARENT;
        window.setAttributes(lp);
       // progressDialog.getWindow().setBackgroundDrawable(context.getResources().getDrawable(R.drawable.gradient_for_progress_bar_bg));
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.show();
    }

    public static void hideLoading(){
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }


}
