package com.canonnew.Map.TechSales;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.QuotationDetails;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class TechSalesEstimateViewActivity extends AppCompatActivity {

    private TextView txtCustomerDetails,txtCommitedOn,txtAllocatedTo,txtAllocatedToHeading;
    TextView txt1, txt2, txt3,txt4, txt5, txt6;
    String techId,strappointmentId,strCustomerDetails,strCommitedOn,strAllocatedTo;

    private QuotationDetails quotationDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tech_sales_estimate_view);

        strappointmentId= getIntent().getStringExtra("jobid");
        strCustomerDetails= getIntent().getStringExtra("customerInfo");
        strCommitedOn= getIntent().getStringExtra("committedon");
        strAllocatedTo= getIntent().getStringExtra("attendedby");

        txt1 = (TextView) findViewById(R.id.desript_id);
        txt2 = (TextView) findViewById(R.id.hsn_id);
        txt3 = (TextView) findViewById(R.id.qty_id);
        txt4 = (TextView) findViewById(R.id.rate_id);
        txt5 = (TextView) findViewById(R.id.tax_id);
        txt6 = (TextView) findViewById(R.id.total_id);

        txtCustomerDetails=findViewById(R.id.customer_info);
        txtCommitedOn=findViewById(R.id.committed_on);
        txtAllocatedTo=findViewById(R.id.Allocate_to);
        txtAllocatedToHeading=findViewById(R.id.Allocate_toHeading);

        txtCustomerDetails.setText(""+strCustomerDetails);
        txtCommitedOn.setText(""+strCommitedOn);
        //txtAllocatedTo.setText(""+strAllocatedTo);

        if (strAllocatedTo !=null && !strAllocatedTo.equals("")){
            txtAllocatedToHeading.setText("Attended By");
            txtAllocatedTo.setText(""+strAllocatedTo);

        }
        else {
            txtAllocatedToHeading.setVisibility(View.GONE);
            txtAllocatedTo.setVisibility(View.GONE);
        }
        getDetails();
    }

    private void getDetails() {
        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<QuotationDetails> call = api.getSalesQuotationDetails("GetAppoinmentQuoteDetails",strappointmentId,id);
            call.enqueue(new Callback<QuotationDetails>() {
                @Override
                public void onResponse(Call<QuotationDetails> call, Response<QuotationDetails> response) {


                    try {
                        if (response.body() != null) {
                            quotationDetails=response.body();
                            txt1.setText(quotationDetails.getOpenAppoinments().get(0).getDescription());
                            txt2.setText("Hsn : "+quotationDetails.getOpenAppoinments().get(0).getHSN());
                            txt3.setText("Quantity : "+quotationDetails.getOpenAppoinments().get(0).getQty());
                            txt4.setText("Price : "+quotationDetails.getOpenAppoinments().get(0).getRate());
                            txt5.setText("Tax : "+quotationDetails.getOpenAppoinments().get(0).getTax());
                            txt6.setText("Total : "+quotationDetails.getOpenAppoinments().get(0).getAmount());

                            hideLoading();

                        }
                        hideLoading();
                    } catch (Exception e) {
                        hideLoading();
                        e.printStackTrace();
                    }
                }
                @Override
                public void onFailure(Call<QuotationDetails> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(TechSalesEstimateViewActivity.this, "There Is No Data");
                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }
}
