package com.canonnew.Map;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Activity;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.SalesDashModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class AdminTechDashboard extends AppCompatActivity {

    TextView techname;
    String Empid,Empname;
    TextView topen,tinprogress,tcompleted,tclosed;
    TextView treceipt,tpending,ttotalinvoice;
    TextView wopen,winprogress,wcompleted,wclosed;
    TextView wreceipt,wpending,wtotalinvoice;
    TextView mopen,minprogress,mcompleted,mclosed;
    TextView mreceipt,mpending,mtotalinvoice;
    Retrofit mClient1;
    Api mApi;
    Toolbar t1;
    String id="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_tech_dashboard);

       // techname=findViewById(R.id.techname);
        Empid =  getIntent().getExtras().getString("empid");
        Empname =  getIntent().getExtras().getString("empname");
        //techname.setText(Empname);
        topen=(TextView)findViewById(R.id.topen);
        tinprogress=(TextView)findViewById(R.id.tinprog);
        tcompleted=(TextView)findViewById(R.id.tcomplete);
        tclosed=(TextView)findViewById(R.id.tclose);
        treceipt=(TextView)findViewById(R.id.tcra);
        tpending=(TextView)findViewById(R.id.tcpa);
        ttotalinvoice=(TextView)findViewById(R.id.tcoa);

        wopen=(TextView)findViewById(R.id.wopen);
        winprogress=(TextView)findViewById(R.id.winprog);
        wcompleted=(TextView)findViewById(R.id.wcomplete);
        wclosed=(TextView)findViewById(R.id.wclose);
        wreceipt=(TextView)findViewById(R.id.wcra);
        wpending=(TextView)findViewById(R.id.wcpa);
        wtotalinvoice=(TextView)findViewById(R.id.wcoa);
        mopen=(TextView)findViewById(R.id.mopen);
        minprogress=(TextView)findViewById(R.id.minprog);
        mcompleted=(TextView)findViewById(R.id.mcomplete);
        mclosed=(TextView)findViewById(R.id.mclose);
        mreceipt=(TextView)findViewById(R.id.mcra);
        mpending=(TextView)findViewById(R.id.mcpa);
        mtotalinvoice=(TextView)findViewById(R.id.mcoa);
        t1 =  findViewById(R.id.toolbar);
        t1.setTitle("");
        setSupportActionBar(t1);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        salesDash();
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch(item.getItemId()){
            case android.R.id.home:
                setResult(Activity.RESULT_OK);
                finish();
                break;

        }
        return true;
    }
    private void salesDash() {

        if (Helper.isConnected(this)) {
            mClient1= Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            mApi.salesdashbranch("GetValuesDashBoardTech",Empid,id,branchid).enqueue( new Callback<SalesDashModel>(){
                @Override
                public void onResponse(Call<SalesDashModel> call, Response<SalesDashModel> response) {


                    String t1open = response.body().getDashBoardValues().get(0).getTOpenJobsCount().toString();
                    topen.setText(t1open);
                    String t1inprog = response.body().getDashBoardValues().get(0).getTInProgressJobsCount().toString();
                    tinprogress.setText(t1inprog);
                    String t1complete = response.body().getDashBoardValues().get(0).getTCompletedJobsCount().toString();
                    tcompleted.setText(t1complete);
                    String t1close = response.body().getDashBoardValues().get(0).getTClosedJobsCount().toString();
                    tclosed.setText(t1close);

                    String t1cra = response.body().getDashBoardValues().get(0).getTReceiptAmount().toString();
                    treceipt.setText(t1cra);
                    String t1cpa = response.body().getDashBoardValues().get(0).getTPendingAmount().toString();
                    tpending.setText(t1cpa);
                    String invoice = response.body().getDashBoardValues().get(0).getTOutStandingAmount().toString();
                    ttotalinvoice.setText(invoice);

                    String w1open = response.body().getDashBoardValues().get(0).getWOpenJobsCount().toString();
                    wopen.setText(w1open);
                    String w1inprog = response.body().getDashBoardValues().get(0).getWInProgressJobsCount().toString();
                    winprogress.setText(w1inprog);
                    String w1complete = response.body().getDashBoardValues().get(0).getWCompletedJobsCount().toString();
                    wcompleted.setText(w1complete);
                    String w1close = response.body().getDashBoardValues().get(0).getWClosedJobsCount().toString();
                    wclosed.setText(w1close);

                    String w1cra = response.body().getDashBoardValues().get(0).getWReceiptAmount().toString();
                    wreceipt.setText(w1cra);
                    String w1cpa = response.body().getDashBoardValues().get(0).getWPendingAmount().toString();
                    wpending.setText(w1cpa);
                    String winvoice = response.body().getDashBoardValues().get(0).getWOutStandingAmount().toString();
                    wtotalinvoice.setText(winvoice);

                    String m1open = response.body().getDashBoardValues().get(0).getMOpenJobsCount().toString();
                    mopen.setText(m1open);
                    String minprog = response.body().getDashBoardValues().get(0).getMInProgressJobsCount().toString();
                    minprogress.setText(minprog);
                    String m1complete = response.body().getDashBoardValues().get(0).getMCompletedJobsCount().toString();
                    mcompleted.setText(m1complete);
                    String m1close = response.body().getDashBoardValues().get(0).getMClosedJobsCount().toString();
                    mclosed.setText(m1close);

                    String m1cra = response.body().getDashBoardValues().get(0).getMReceiptAmount().toString();
                    mreceipt.setText(m1cra);
                    String m1cpa = response.body().getDashBoardValues().get(0).getMPendingAmount().toString();
                    mpending.setText(m1cpa);
                    String minvoice = response.body().getDashBoardValues().get(0).getMOutStandingAmount().toString();
                    mtotalinvoice.setText(minvoice);


                }


                @Override
                public void onFailure(Call<SalesDashModel> call, Throwable t) {

                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }
}
