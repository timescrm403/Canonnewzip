package com.canonnew.Map;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Activity;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.ServiceDashboardModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class ServiceDashboard extends AppCompatActivity{
    TextView topen,tinprogress,tcomplete,tclosed;
    TextView wopen,winprogress,wcomplete,wclosed;
    TextView mopen,minprogress,mcomplete,mclosed;
    TextView treceipt,tpending,tinvoice;
    TextView wreceipt,wpending,winvoice;
    TextView mreceipt,mpending,minvoice;

    Api mApi;
    Retrofit mClient1;
    Toolbar t1;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        setContentView( R.layout.activity_service_dashboard );

        topen=(TextView)findViewById( R.id.topen );
        tinprogress=(TextView)findViewById( R.id.tinprog );
        tcomplete=(TextView)findViewById( R.id.tcomplete );
        tclosed=(TextView)findViewById( R.id.tclose );

        wopen=(TextView)findViewById( R.id.wopen );
        winprogress=(TextView)findViewById( R.id.winprog );
        wcomplete=(TextView)findViewById( R.id.wcomplete );
        wclosed=(TextView)findViewById( R.id.wclose );

        mopen=(TextView)findViewById( R.id.mopen );
        minprogress=(TextView)findViewById( R.id.minprog );
        mcomplete=(TextView)findViewById( R.id.mcomplete );
        mclosed=(TextView)findViewById( R.id.mclose );

        treceipt=(TextView)findViewById( R.id.tcra );
        tpending=(TextView)findViewById( R.id.tcpa );
        tinvoice=(TextView)findViewById( R.id.tcoa );

        wreceipt=(TextView)findViewById( R.id.wcra );
        wpending=(TextView)findViewById( R.id.wcpa );
        winvoice=(TextView)findViewById( R.id.wcoa );

        mreceipt=(TextView)findViewById( R.id.mcra );
        mpending=(TextView)findViewById( R.id.mcpa );
        minvoice=(TextView)findViewById( R.id.mcoa );

        t1 =  findViewById(R.id.toolbar);
        t1.setTitle("");
        setSupportActionBar(t1);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        update();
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
    private void update() {

        if (Helper.isConnected(this)) {
            //BaseAppcompatActivty.showLoadingDialog(this);
            //String empid="1";
            mClient1=Client.getClient();
            mApi=mClient1.create( Api.class );
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            mApi.branchdashboard("GetValuesDashBoard",id,branchid).enqueue( new Callback<ServiceDashboardModel>(){
                @Override
                public void onResponse(Call<ServiceDashboardModel> call,Response<ServiceDashboardModel> response) {

                    String topen1 = response.body().getDashBoardValues().get(0).getTOpenJobsCount().toString();
                    topen.setText(topen1);
                    String tinprogress1 = response.body().getDashBoardValues().get(0).getTInProgressJobsCount().toString();
                    tinprogress.setText(tinprogress1);
                    String tcomplete1 = response.body().getDashBoardValues().get(0).getTCompletedJobsCount().toString();
                    tcomplete.setText(tcomplete1);
                    String tclose = response.body().getDashBoardValues().get(0).getTClosedJobsCount().toString();
                    tclosed.setText(tclose);

                    String wopen1 = response.body().getDashBoardValues().get(0).getWOpenJobsCount().toString();
                    wopen.setText(wopen1);
                    String winprogress1 = response.body().getDashBoardValues().get(0).getWInProgressJobsCount().toString();
                    winprogress.setText(winprogress1);
                    String wcomplete1 = response.body().getDashBoardValues().get(0).getWCompletedJobsCount().toString();
                    wcomplete.setText(wcomplete1);
                    String wclose = response.body().getDashBoardValues().get(0).getWClosedJobsCount().toString();
                    wclosed.setText(wclose);

                    String mopen1 = response.body().getDashBoardValues().get(0).getMOpenJobsCount().toString();
                    mopen.setText(mopen1);
                    String minprogress1 = response.body().getDashBoardValues().get(0).getMInProgressJobsCount().toString();
                    minprogress.setText(minprogress1);
                    String mcomplete1 = response.body().getDashBoardValues().get(0).getMCompletedJobsCount().toString();
                    mcomplete.setText(mcomplete1);
                    String mclose = response.body().getDashBoardValues().get(0).getMClosedJobsCount().toString();
                    mclosed.setText(mclose);

                    String treceipt1 = response.body().getDashBoardValues().get(0).getTReceiptAmount().toString();
                    treceipt.setText(treceipt1);
                    String tpendinga = response.body().getDashBoardValues().get(0).getTPendingAmount().toString();
                    tpending.setText(tpendinga);
                    String tinvoice1 = response.body().getDashBoardValues().get(0).getTOutStandingAmount().toString();
                    tinvoice.setText(tinvoice1);

                    String wreceipt1 = response.body().getDashBoardValues().get(0).getWReceiptAmount().toString();
                    wreceipt.setText(wreceipt1);
                    String wpendinga = response.body().getDashBoardValues().get(0).getWPendingAmount().toString();
                    wpending.setText(wpendinga);
                    String winvoice1 = response.body().getDashBoardValues().get(0).getWOutStandingAmount().toString();
                    winvoice.setText(winvoice1);

                    String mreceipt1 = response.body().getDashBoardValues().get(0).getMReceiptAmount().toString();
                    mreceipt.setText(mreceipt1);
                    String mpendinga = response.body().getDashBoardValues().get(0).getMPendingAmount().toString();
                    mpending.setText(mpendinga);
                    String minvoice1 = response.body().getDashBoardValues().get(0).getMOutStandingAmount().toString();
                    minvoice.setText(minvoice1);



                }

                @Override
                public void onFailure(Call<ServiceDashboardModel> call,Throwable t) {
                    Toast.makeText( getApplicationContext(),"Try Again  Later",Toast.LENGTH_SHORT ).show();
                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }
}
