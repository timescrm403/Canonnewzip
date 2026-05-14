package com.canonnew.ui.joblist;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import com.canonnew.R;
import com.canonnew.ui.joblist.techsales.TechSalesActivity;

public class TechStartActivity extends AppCompatActivity implements View.OnClickListener{
    LinearLayout Sales,Service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tech_start);
        Sales=(LinearLayout) findViewById(R.id.sales);
        Sales.setOnClickListener(this);
        Service=(LinearLayout) findViewById(R.id.service);
        Service.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch(v.getId()){
            case R.id.sales:
                Intent iC=new Intent(TechStartActivity.this, TechSalesActivity.class);
                startActivity(iC);
                break;
            case R.id.service:
                Intent iT=new Intent(TechStartActivity.this, TechnicianJobHomeActivity.class);
                startActivity(iT);
                break;
            default:
                break;
        }
    }


    public void onBackPressed() {
        showAlert();
    }

    private void showAlert() {
        DialogInterface.OnClickListener dialogClickListener = new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                switch (which) {
                    case DialogInterface.BUTTON_POSITIVE:
                        //Yes button clicked
                        //openHomeFrag();
                        finish();
                        break;
                    case DialogInterface.BUTTON_NEGATIVE:
                        //No button clicked
                        break;
                }
            }
        };
        AlertDialog.Builder builder = new AlertDialog.Builder(TechStartActivity.this);
        builder.setMessage("Do you want to exit application?").setPositiveButton("Yes", dialogClickListener).setIcon(R.drawable.cpplogo).setTitle("City Power Point")
                .setNegativeButton("No", dialogClickListener).show();
    }
}
