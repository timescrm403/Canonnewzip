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

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class SalesDashView extends AppCompatActivity {

    TextView topenlead,topen,tinprogress,tcompleted,tclosed,t;
    TextView wopenlead,wopen,winprogress,wcompleted,wclosed,w;
    TextView mopenlead,mopen,minprogress,mcompleted,mclosed,m;
    Retrofit mClient1;
    Api mApi;
    Toolbar t1;
    String id="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sales_dash_view);
        topenlead=(TextView)findViewById( R.id.topenlead);
        topen=(TextView)findViewById( R.id.topen );
        tinprogress=(TextView)findViewById( R.id.tinprog );
        tcompleted=(TextView)findViewById( R.id.tcomplete );
        tclosed=(TextView)findViewById( R.id.tclose );
        t=(TextView)findViewById( R.id.tcoa1 );
        wopenlead=(TextView)findViewById( R.id.wopenlead );
        wopen=(TextView)findViewById( R.id.wopen );
        winprogress=(TextView)findViewById( R.id.winprog );
        wcompleted=(TextView)findViewById( R.id.wcomplete );
        wclosed=(TextView)findViewById( R.id.wclose);
        w=(TextView)findViewById( R.id.tcoa2 );
        mopenlead=(TextView)findViewById( R.id.mopenlead );
        mopen=(TextView)findViewById( R.id.mopen );
        minprogress=(TextView)findViewById( R.id.minprog );
        mcompleted=(TextView)findViewById( R.id.mcomplete );
        mclosed=(TextView)findViewById( R.id.mclose );
        m=(TextView)findViewById( R.id.tcoa3 );
        t1 =  findViewById(R.id.toolbar);
        t1.setTitle("");
        setSupportActionBar(t1);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        salesDash1();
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
    private void salesDash1() {

        if (Helper.isConnected(this)) {
            mClient1= Client.getClient();
            mApi=mClient1.create( Api.class );
            String empid = getIntent().getExtras().getString("empid");
             id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            mApi.Salesdashbranchadmin("GetValuesSalesDashBoardExec",empid,id,branchid).enqueue( new Callback<SalesDashboardModel>(){
                @Override
                public void onResponse(Call<SalesDashboardModel> call, Response<SalesDashboardModel> response) {

                    topenlead.setText(response.body().getSalesDashBoardValues().get(0).gettOpenCount());
                    wopenlead.setText(response.body().getSalesDashBoardValues().get(0).getwOpenCount());
                    mopenlead.setText(response.body().getSalesDashBoardValues().get(0).getmOpenCount());
                    String cb = response.body().getSalesDashBoardValues().get(0).getTCallBackCount().toString();
                    topen.setText(cb);
                    String ip = response.body().getSalesDashBoardValues().get(0).getTInprogressCount().toString();
                    tinprogress.setText(ip);
                    String com = response.body().getSalesDashBoardValues().get(0).getTCompletedCount().toString();
                    tcompleted.setText(com);
                    String clo = response.body().getSalesDashBoardValues().get(0).getTClosedCount().toString();
                    tclosed.setText(clo);
                    String ni = response.body().getSalesDashBoardValues().get(0).getTNotInterestCount().toString();
                    t.setText(ni);

                    String wcb = response.body().getSalesDashBoardValues().get(0).getWCallBackCount().toString();
                    wopen.setText(wcb);
                    String wip = response.body().getSalesDashBoardValues().get(0).getWInprogressCount().toString();
                    winprogress.setText(wip);
                    String wcom = response.body().getSalesDashBoardValues().get(0).getWCompletedCount().toString();
                    wcompleted.setText(wcom);
                    String wclo = response.body().getSalesDashBoardValues().get(0).getWClosedCount().toString();
                    wclosed.setText(wclo);
                    String wni = response.body().getSalesDashBoardValues().get(0).getWNotInterestCount().toString();
                    w.setText(wni);

                    String mcb = response.body().getSalesDashBoardValues().get(0).getMCallBackCount().toString();
                    mopen.setText(mcb);
                    String mip = response.body().getSalesDashBoardValues().get(0).getMInprogressCount().toString();
                    minprogress.setText(mip);
                    String mcom = response.body().getSalesDashBoardValues().get(0).getMCompletedCount().toString();
                    mcompleted.setText(mcom);
                    String mclo = response.body().getSalesDashBoardValues().get(0).getMClosedCount().toString();
                    mclosed.setText(mclo);
                    String mni = response.body().getSalesDashBoardValues().get(0).getMNotInterestCount().toString();
                    m.setText(mni);










                }


                @Override
                public void onFailure(Call<SalesDashboardModel> call, Throwable t) {

                }
            } );
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }
    }
}
