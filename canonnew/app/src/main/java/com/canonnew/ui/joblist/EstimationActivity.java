package com.canonnew.ui.joblist;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Intent;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.New.MasterModel;
import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.QuotationList;
import com.canonnew.model.TaxList;
import com.canonnew.ui.joblist.adapter.QuotationAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class EstimationActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener,OnImageClickListener {

    private WebView webView;
    private EditText edtModelName,edtRate,edtSubject;
    private EditText edt1,edt2,edt3,edt4,edt5,edt6,edt7,edt8;
    private String st1,st2,st3,st4,st5,st6,st7,st8,sSubject="";
    private Spinner gstSpinner,tax;
    private TextView txtQuantity,txtAdd,txtClear,txtWholeAmount;
    static TextView sDes;
    private String sModelname,sHsn,sRate,sQuantity,sGst,sTotalBasic,sTaxAmount,sTotalAmount,sMaster;
    private ImageView imgAdd,imgSub;
    public  int i;
    public QuotationAdapter quotationAdapter;
    private RecyclerView recyclerView;
    private TaxList taxList;
    private Retrofit mClient;
    private API mAPI;
    private static List<QuotationList> quotationList = new ArrayList<>();
    private Button btnAddQuotation;
    String Amount1,customerID,machineID;

    public static ArrayList<String> hdwlist = new ArrayList<>();
    static MasterModel hardwareList = new MasterModel();
    static String[] HardwareName;
    public FragmentManager fm;
    public HardwareFragment p;
    public static String pos = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estimation);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            customerID = bundle.getString("customerID");
            machineID = bundle.getString("MachineID");

        }

        init();
    }

    private void init() {

        mClient = RestAdapter.getInstance().getRetrofit();
        mAPI = mClient.create(API.class);

        tax = (Spinner) findViewById(R.id.spinTax);
        tax.setOnItemSelectedListener(this);
        gstSpinner = (Spinner) findViewById(R.id.gst_id);
        gstSpinner.setOnItemSelectedListener(this);
        txtQuantity = (TextView) findViewById(R.id.quantity_id);
        txtAdd = (TextView) findViewById(R.id.add_id);
        txtAdd.setOnClickListener(this);
        txtClear = (TextView) findViewById(R.id.clear_id);
        txtWholeAmount = (TextView) findViewById(R.id.wholeamount_id);
        txtClear.setOnClickListener(this);
        sDes = (TextView) findViewById(R.id.sDes);
        sDes.setOnClickListener(this);
        edtModelName = (EditText) findViewById(R.id.model_name_id);
        //edtHsn = (EditText) findViewById(R.id.hsn_id);
        edtRate = (EditText) findViewById(R.id.rate_id);
        imgAdd = (ImageView) findViewById(R.id.increment_btn);
        imgSub = (ImageView) findViewById(R.id.decrement_btn);
        imgAdd.setOnClickListener(this);
        imgSub.setOnClickListener(this);

        btnAddQuotation = (Button) findViewById(R.id.addQuotation_id);
        btnAddQuotation.setOnClickListener(this);

        edtSubject = (EditText) findViewById(R.id.subject_id);
        edt1 = (EditText) findViewById(R.id.ed1_id);
        edt2 = (EditText) findViewById(R.id.ed2_id);
        edt3 = (EditText) findViewById(R.id.ed3_id);
        edt4 = (EditText) findViewById(R.id.ed4_id);

        edt5 = (EditText) findViewById(R.id.ed5_id);
        edt6 = (EditText) findViewById(R.id.ed6_id);
        edt7 = (EditText) findViewById(R.id.ed7_id);
        edt8 = (EditText) findViewById(R.id.ed8_id);

        //loadSpinner();
        getTax();
        loadJobDatas();
        Load();
        quotationList.clear();

        recyclerView=(RecyclerView)findViewById(R.id.recyclerView);
        quotationAdapter = new QuotationAdapter(quotationList,this,null,1);
        final LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(quotationAdapter);


        if (quotationList.size()>0){
            addTotal();

        }

    }

    private void Load() {

        if (Helper.isConnected(this)) {
            //showLoadingDialog(this);


            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            Call<MasterModel> call = api.getCustomers("GetMasterItems",id);
            call.enqueue(new Callback<MasterModel>() {
                @Override
                public void onResponse(Call<MasterModel> call, Response<MasterModel> response) {


                    try {
                        if (response.body() != null) {
                            hardwareList = response.body();


                            if (hardwareList.getMasterItems() != null && hardwareList.getMasterItems().size() > 0) {
                                HardwareName = new String[hardwareList.getMasterItems().size()];
                                //HardwareCode = new String[hardwareList.getMaterialDetails().size()];


                                for (int i = 0; i < hardwareList.getMasterItems().size(); i++) {
                                    HardwareName[i] = hardwareList.getMasterItems().get(i).getDescription();
                                    //HardwareCode[i] = hardwareList.getMaterialDetails().get(i).getMatCode();
                                }
                            }
                            hideLoading();
                            //fm = getFragmentManager();
                            //*p = new HardwareFragment();
                            //p.show(fm, "Best Players");*//*
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    hideLoading();


                }

                @Override
                public void onFailure(Call<MasterModel> call, Throwable t) {
                    hideLoading();
                    Toast.makeText(EstimationActivity.this, "Could not able to fetch  list, please try after some time.", Toast.LENGTH_LONG).show();
                }
            });
        } else {
            Helper.showAlert(this, "Internet is not connected");
        }


    }

    private void getTax(){

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            mAPI.getbranchTaxInfo("GetTaxInfo",id,branchid).enqueue(new Callback<TaxList>() {
                @Override
                public void onResponse(Call<TaxList> call, Response<TaxList> response) {
                    hideLoading();

                    if (response != null && response.body() != null) {
                        hideLoading();

                        taxList = response.body();
                        loadSpinner();
                    }

                }

                @Override
                public void onFailure(Call<TaxList> call, Throwable t) {
                    hideLoading();

                }
            });
        }else{
            Helper.showAlert(this, "Internet is not connected");
        }

    }

    private void loadJobDatas() {

        List<String> categories = new ArrayList<String>();
        categories.add("Include");
        categories.add("Exclude");
        //categories.add("Wallet");
       // categories.add("NEFT");
        //categories.add("Online Banking");

        generateSpinner(categories, tax);



    }

    public static class HardwareFragment extends DialogFragment {

        Button btn;
        ListView lv;
        SearchView sv;
        ArrayAdapter<String> adapter;
        ArrayAdapter<String> hardwarecodeadapter;
        String[] players = {"Lionel Messi", "Christiano Ronaldo", "Neymar", "Gareth Bale"};


        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            // TODO Auto-generated method stub
            View rootView = inflater.inflate(R.layout.clientlistview, null);

            //SET TITLE DIALOG TITLE
            // getDialog().setTitle("Best Players In The World");
            getDialog().setCancelable(false);

            //BUTTON,LISTVIEW,SEARCHVIEW INITIALIZATIONS
            lv = (ListView) rootView.findViewById(R.id.listView1);
            sv = (SearchView) rootView.findViewById(R.id.searchView1);
            btn = (Button) rootView.findViewById(R.id.dismiss);

            //CREATE AND SET ADAPTER TO LISTVIEW
            try {
                adapter = new ArrayAdapter<String>(getActivity(), android.R.layout.simple_list_item_1, HardwareName);
                lv.setAdapter(adapter);
            } catch (Exception e) {
                e.printStackTrace();
            }
            lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapter, View v, int position, long arg3) {
                    //pos = hardwareList.getMasterItems().get(position).getDescription();
                    //sDes.setText(pos);
                    pos = (String) adapter.getItemAtPosition(position);
                    sDes.setText(pos);
                    //checkduplicate(value, pos);
                    //getlist(value,pos);
                    dismiss();

                }
            });

            //SEARCH
            sv.setQueryHint("Select Spareparts..");
            sv.setOnQueryTextListener(new SearchView.OnQueryTextListener() {

                @Override
                public boolean onQueryTextSubmit(String txt) {
                    // TODO Auto-generated method stub
                    // Toast.makeText(getApplicationContext(),"Our word : "+txt,Toast.LENGTH_SHORT).show();
                    return false;
                }

                @Override
                public boolean onQueryTextChange(String txt) {
                    // TODO Auto-generated method stub

                    adapter.getFilter().filter(txt);
                    // String name= adapter.getFilter().toString();
                    // Toast.makeText(getApplicationContext(),"Our word : "+name,Toast.LENGTH_SHORT).show();
                    return false;
                }
            });


            //BUTTON
            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View arg0) {
                    // TODO Auto-generated method stub
                    dismiss();
                }
            });
            return rootView;
        }

    }

    @Override
    public void onClick(View v) {

        switch (v.getId()){

            case R.id.sDes:
                fm = getFragmentManager();
                p = new HardwareFragment();
                p.show(getSupportFragmentManager(), "Best Players");
                break;

            case R.id.add_id:
                addData();

                break;

            case R.id.clear_id:
                clear();
                break;

            case R.id.increment_btn:
                i++;
                txtQuantity.setText(String.valueOf(i));
                break;

            case R.id.decrement_btn:
                if (i>0){
                    i--;
                    txtQuantity.setText(String.valueOf(i));
                }
                break;

            case R.id.addQuotation_id:
                if (AppPreferences.getBooleanValue(EstimationActivity.this, PreferenceKeys.keyIsAdmin)) {
                    update();

                }else {
                    passDataBill();
                }

                break;


        }

    }


    private void loadSpinner(){

        if (taxList.getTaxInfo() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();
            items.add("");
            for (int i = 0; i < taxList.getTaxInfo().size(); i++) {
                items.add(taxList.getTaxInfo().get(i).getRate());
            }
            generateSpinner(items, gstSpinner);
        }

    }

    private void generateSpinner( List<String> items, Spinner spinner) {
        ArrayAdapter aa = new ArrayAdapter(this, android.R.layout.simple_spinner_item, items);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(aa);
    }

    private void clear() {
        i=0;
        txtQuantity.setText("0");
        edtModelName.setText("");
        //edtHsn.setText("");
        edtRate.setText("");
        loadSpinner();

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    public boolean validate(){
        boolean valid = true;

        sModelname = edtModelName.getText().toString();
        sModelname=sModelname.replace("'"," ");
        sModelname=sModelname.replace(","," ");
        sHsn = tax.getSelectedItem().toString();
        sMaster=sDes.getText().toString();
        sMaster=sMaster.replace("'"," ");
        sMaster=sMaster.replace(","," ");
        sRate = edtRate.getText().toString();
        sQuantity = txtQuantity.getText().toString();
        sGst=gstSpinner.getSelectedItem().toString();
        TextView errorText = (TextView)gstSpinner.getSelectedView();
        TextView errorText1 = (TextView)tax.getSelectedView();

        if (sMaster.isEmpty()||sMaster.equalsIgnoreCase("Select Description") ) {
            sDes.setError("Select Description");
            valid = false;
        } else {
            sDes.setError(null);
        }

        if (sModelname.isEmpty() ) {
            edtModelName.setError("Enter Description");
            valid = false;
        } else {
            edtModelName.setError(null);
        }

        /*if (sHsn.isEmpty() ) {
            edtHsn.setError("Enter Hsn");
            valid = false;
        } else {
            edtHsn.setError(null);
        }*/

        if (sRate.isEmpty() ) {
            edtRate.setError("Enter Price");
            valid = false;
        } else {
            edtRate.setError(null);
        }

        if (Integer.parseInt(sQuantity)<=0){
            txtQuantity.setError("Enter Quantity");
            valid = false;
        }
        else {
            txtQuantity.setError(null);
        }

        if (TextUtils.isEmpty(sGst)) {
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select Value");
            valid = false;
        }
        else {
            errorText.setError(null);

        }
        if (TextUtils.isEmpty(sHsn)) {
            errorText1.setError("");
            errorText1.setTextColor(Color.RED);//just to highlight that this is an error
            errorText1.setText("Select Tax");
            valid = false;
        }
        else {
            errorText.setError(null);

        }

        return valid;
    }

    private void addData() {
        if(!validate()){
            return;
        }
        else {
            if(sHsn.equalsIgnoreCase("Include")){
                //Toast.makeText(getApplicationContext(),"hi",Toast.LENGTH_SHORT).show();
                Double c=Double.parseDouble(sQuantity)*Double.parseDouble(sRate);

                sTotalBasic=String.format("%.2f", c);

                Double d=Double.parseDouble(sTotalBasic)*(Double.parseDouble(sGst)/100);

                sTaxAmount="0";

                Double e=Double.parseDouble(sTaxAmount)+Double.parseDouble(sTotalBasic);

                sTotalAmount=sTotalBasic;


                getClientId();
                clear();

            }else{
                Double c=Double.parseDouble(sQuantity)*Double.parseDouble(sRate);

                sTotalBasic=String.format("%.2f", c);

                Double d=Double.parseDouble(sTotalBasic)*(Double.parseDouble(sGst)/100);

                sTaxAmount=String.format("%.2f", d);

                Double e=Double.parseDouble(sTaxAmount)+Double.parseDouble(sTotalBasic);

                sTotalAmount=String.format("%.2f", e);


                getClientId();
                clear();
            }
            //sHsn,sRate,sQuantity,sGst,sTotalBasic,sTaxAmount,sTotalAmount;



        }


    }

    private  void getClientId() {
        String hi=sMaster+" "+sModelname;
        QuotationList quotationList1 = new QuotationList(hi,sHsn,sRate,sQuantity,sGst,sTotalBasic,sTaxAmount,sTotalAmount);
        quotationList.add(quotationList1);
        quotationAdapter.notifyDataSetChanged();
        Toast.makeText(getApplicationContext(),"Added",Toast.LENGTH_SHORT).show();
        addTotal();
    }

    private void addTotal(){
        double f=0;

        for (int i=0;i<quotationList.size();i++){
            f+=Double.valueOf(quotationList.get(i).gettotalAmount());
        }

        txtWholeAmount.setText(String.valueOf(Math.round(f)));

    }

    @Override
    public void onImageClick(String imageData, String imageCode) { }

    @Override
    public void onSumClick(int totalPrice) {
        addTotal();
    }

    @Override
    public void onSumDoubleClick(double totalprice) {

    }

    @Override
    public void onNextActivity(boolean onnextactivity) {

    }

    private void passDataBill() {

       /* if (quotationList.size()<0){
            Toast.makeText(getApplicationContext(),"Add quotations",Toast.LENGTH_SHORT).show();
            return;
        }*/
        Amount1=txtWholeAmount.getText().toString();

        st1=edt1.getText().toString();
        st2=edt2.getText().toString();
        st3=edt3.getText().toString();
        st4=edt4.getText().toString();

        st5=edt5.getText().toString();
        st6=edt6.getText().toString();
        st7=edt7.getText().toString();
        st8=edt8.getText().toString();

        sSubject=edtSubject.getText().toString();
        sSubject=sSubject.replace("'"," ");
        sSubject=sSubject.replace(","," ");

        sSubject=edtSubject.getText().toString();
        sSubject=sSubject.replace("'"," ");
        sSubject=sSubject.replace(","," ");
        if (sSubject.equalsIgnoreCase("")){
            edtSubject.setError("Enter Subject");
            return;
        }

        if (quotationList.size()==0){
            Toast.makeText(getApplicationContext(), "Add Details", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent returnIntent = new Intent();
        returnIntent.putParcelableArrayListExtra("mylist2", (ArrayList<QuotationList>) quotationList);
        returnIntent.putExtra("totAmount", Amount1);

        returnIntent.putExtra("sSubject", sSubject);

        returnIntent.putExtra("st1", st1);
        returnIntent.putExtra("st2", st2);
        returnIntent.putExtra("st3", st3);
        returnIntent.putExtra("st4", st4);

        returnIntent.putExtra("st5", st5);
        returnIntent.putExtra("st6", st6);
        returnIntent.putExtra("st7", st7);
        returnIntent.putExtra("st8", st8);

        setResult(Activity.RESULT_OK,returnIntent);
        finish();
    }

    private void update(){
        sSubject=edtSubject.getText().toString();
        sSubject=sSubject.replace("'"," ");
        sSubject=sSubject.replace(","," ");
        Amount1=txtWholeAmount.getText().toString();

        st1=edt1.getText().toString();
        st2=edt2.getText().toString();
        st3=edt3.getText().toString();
        st4=edt4.getText().toString();

        st5=edt5.getText().toString();
        st6=edt6.getText().toString();
        st7=edt7.getText().toString();
        st8=edt8.getText().toString();



        ArrayList<String> selectedItems=null;
        try {
            selectedItems = new ArrayList<String>();

            for (int i = 0; i < quotationList.size(); i++) {
                selectedItems.add(quotationList.get(i).getmodel()+","+quotationList.get(i).gethsn()+","+quotationList.get(i).getprice()+","+quotationList.get(i).getquantity()+","+quotationList.get(i).getgst()+","+quotationList.get(i).gettotalBasic()+","+quotationList.get(i).gettaxAmount()+","+quotationList.get(i).gettotalAmount());

            }
            selectedItems.size();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (sSubject.equalsIgnoreCase("")){
            edtSubject.setError("Enter Subject");
            return;
        }

        if (quotationList.size()==0){
            Toast.makeText(getApplicationContext(), "Add Details", Toast.LENGTH_SHORT).show();
            return;
        }


        if (Helper.isConnected(this)) {

            showLoadingDialog(this);

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            String branchid= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

            Call<ResponseBody> call = api.AdminbranchEstimateJob(AppPreferences.getStringValue(this, PreferenceKeys.keyAdminId),customerID,machineID,selectedItems,Amount1,sSubject,st1,st2,st3,st4,st5,st6,st7,st8,id,branchid);
            call.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    hideLoading();

                    if (response != null && response.body() != null) {

                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        if (Helper.isValidJSONFormat(responseMessage)) {
                            try {
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                if (jsonObject.has("ReOpen")) {
                                    Toast.makeText(EstimationActivity.this, "Repair Letter updated", Toast.LENGTH_LONG).show();
                                    // suggestionMailDialog();
                                    //setResult(RESULT_OK);
                                    finish();
                                } else {
                                    Toast.makeText(EstimationActivity.this, "Repair Letter couldn't updated", Toast.LENGTH_LONG).show();
                                }

                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }

                    } else {
                        Toast.makeText(EstimationActivity.this, "JOB status could not updated", Toast.LENGTH_LONG).show();

                    }
                    hideLoading();
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    Toast.makeText(EstimationActivity.this, "JOB status could not updated", Toast.LENGTH_LONG).show();
                }
            });


        } else {
            Helper.showAlert(this, "Internet is not connected");


        }

    }


}