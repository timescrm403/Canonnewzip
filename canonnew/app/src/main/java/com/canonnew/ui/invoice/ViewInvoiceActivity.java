package com.canonnew.ui.invoice;

import android.os.Bundle;
import androidx.annotation.Nullable;

import com.canonnew.R;
import com.canonnew.ui.BaseAppcompatActivty;



public class ViewInvoiceActivity extends BaseAppcompatActivty {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_view_invoice);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null){
            String jobId = bundle.getString("jobId");

        }
    }
}
