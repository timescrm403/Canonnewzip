package com.canonnew.Map;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;

import androidx.fragment.app.DialogFragment;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.HardwareList;
import com.canonnew.model.NewInvoceList;
import com.canonnew.ui.NewInvoiceAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;


public class Actiontaken extends AppCompatActivity implements AdapterView.OnItemSelectedListener, View.OnClickListener, OnImageClickListener {

    /*product_id,service_id,spinner1_id,rate_id,measurement_id,decrement_btn,quantity_id,increment_btn,add_id,clear_id*/

    private TextView txtQuantity, txtAdd, txtClear, txtWholeAmount;
    private Spinner spinService, spinAction, spinMeasurement;
    private Button btnAddQuotation;
    private ImageView imgAdd, imgSub;
    private EditText edtRate;
    private LinearLayout priceLayout, hideFullLayout;
    public int i=0;
    private String strProduct, strService, strAction, strMeasurement, strQuantity, strPrice, strCheck, strProductCode, strCheck1;
    static HardwareList hardwareList = new HardwareList();
    static String[] HardwareName;
    String[] HardwareCode;
    private static TextView txtProduct, txtProductCode;
    public FragmentManager fm;
    public HardwareFragment p;

    public static String value = "";
    public static String pos = "", qty = "";

    String sTotalBasic;
    public RecyclerView recyclerView;
    public NewInvoiceAdapter mAdapter;

    private static List<NewInvoceList> dataListList = new ArrayList<>();
    private static Context context;

    String billable;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actiontaken);
        init();
        loadSpinner();

    }

    private void init() {
        dataListList.clear();
       context=this;
        spinService = (Spinner) findViewById(R.id.service_id);
        spinService.setOnItemSelectedListener(this);
        spinAction = (Spinner) findViewById(R.id.spinner1_id);
        spinAction.setOnItemSelectedListener(this);
        spinMeasurement = (Spinner) findViewById(R.id.measurement_id);
        spinMeasurement.setOnItemSelectedListener(this);

        txtQuantity = (TextView) findViewById(R.id.quantity_id);
        txtAdd = (TextView) findViewById(R.id.add_id);
        txtAdd.setOnClickListener(this);
        txtClear = (TextView) findViewById(R.id.clear_id);
        txtClear.setOnClickListener(this);

        txtWholeAmount = (TextView) findViewById(R.id.wholeamount_id);

        txtProduct = (TextView) findViewById(R.id.product_id);
        txtProduct.setOnClickListener(this);
        txtProductCode = (TextView) findViewById(R.id.productCode_id);


        edtRate = (EditText) findViewById(R.id.rate_id);
        imgAdd = (ImageView) findViewById(R.id.increment_btn);
        imgSub = (ImageView) findViewById(R.id.decrement_btn);
        imgAdd.setOnClickListener(this);
        imgSub.setOnClickListener(this);

        priceLayout = findViewById(R.id.price_layout_id);
        hideFullLayout = findViewById(R.id.hideFulllayout_id);


        btnAddQuotation = (Button) findViewById(R.id.addQuotation_id);
        btnAddQuotation.setOnClickListener(this);

        priceLayout.setVisibility(View.GONE);


        recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        mAdapter = new NewInvoiceAdapter(getApplicationContext(), dataListList, this, null, null, 1);
        RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(getApplicationContext());
        recyclerView.setLayoutManager(mLayoutManager);
        recyclerView.setAdapter(mAdapter);

    }

    private void Load(String empid) {

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);


            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
            //Toast.makeText(getApplicationContext(), id+" "+empid, Toast.LENGTH_SHORT).show();

            Call<HardwareList> call = api.getMaterialswithempid("GetMaterials", id,empid);
            call.enqueue(new Callback<HardwareList>() {
                @Override
                public void onResponse(Call<HardwareList> call, Response<HardwareList> response) {
                    hideLoading();

                    try {
                        if (response.body() != null) {
                            hardwareList = response.body();
                            if (hardwareList.getMaterialDetails() != null && hardwareList.getMaterialDetails().size() > 0) {
                                HardwareName = new String[hardwareList.getMaterialDetails().size()];
                                HardwareCode = new String[hardwareList.getMaterialDetails().size()];


                                for (int i = 0; i < hardwareList.getMaterialDetails().size(); i++) {
                                    HardwareName[i] = hardwareList.getMaterialDetails().get(i).getDescription();
                                    HardwareCode[i] = hardwareList.getMaterialDetails().get(i).getMatCode();
                                }
                            }else{
                                HardwareName=new String[0];
                            }



                            //fm = getFragmentManager();
                            //*p = new HardwareFragment();
                            //p.show(fm, "Best Players");*//*
                        }

                    } catch (Exception e) {
                        hideLoading();
                        e.printStackTrace();
                    }


                }

                @Override
                public void onFailure(Call<HardwareList> call, Throwable t) {
                    hideLoading();
                    Toast.makeText(Actiontaken.this, "Could not able to fetch  list, please try after some time.", Toast.LENGTH_LONG).show();
                }
            });
        } else {
            Helper.showAlert(this, "Internet is not connected");
        }


    }

    private void loadSpinner() {

        // String[] items = {" Debitor", "Creditor"};
        List<String> items = new ArrayList<String>();
        items.add("Select Service");
        items.add("Billable");
        items.add("Service");
        generateSpinner(items, spinService);

        List<String> items1 = new ArrayList<String>();
        items1.add("Select Action");
        items1.add("Need to Change");
        items1.add("Changed Parts");
        generateSpinner(items1, spinAction);

        List<String> items2 = new ArrayList<String>();
        items2.add("Select Measurement");
        items2.add("no");
        items2.add("feet");
        items2.add("length");
        items2.add("inch");
        generateSpinner(items2, spinMeasurement);

    }

    private void generateSpinner(List<String> items, Spinner spinner) {
        ArrayAdapter aa = new ArrayAdapter(this, android.R.layout.simple_spinner_item, items);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(aa);
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {

            case R.id.add_id:
                addData();
                // clear();
                // validate();
                break;

            case R.id.clear_id:
                clear();
                break;

            case R.id.increment_btn:
                strAction = spinAction.getSelectedItem().toString();
                TextView errorText1 = null;
                errorText1 = (TextView) spinAction.getSelectedView();
                if (strAction.equals("Select Action")) {

                    errorText1.setError("");
                    errorText1.setTextColor(Color.RED);//just to highlight that this is an error
                    errorText1.setText("Select Value");


                } else if (strAction.equals("Changed Parts"))
                {
                    if (i < Integer.parseInt(qty)) {
                        i++;
                        txtQuantity.setText(String.valueOf(i));
                    }
                    errorText1.setError(null);
                }else
                    {
                    errorText1.setError(null);
                    i++;
                    txtQuantity.setText(String.valueOf(i));
                    }

                break;

            case R.id.decrement_btn:
                if (i > 0) {
                    i--;
                    txtQuantity.setText(String.valueOf(i));
                }
                break;

            case R.id.addQuotation_id:
                passDataBill();
                break;

            case R.id.product_id:
                strAction = spinAction.getSelectedItem().toString();
                TextView errorText2 = null;
                errorText2 = (TextView) spinAction.getSelectedView();
                if (strAction.equals("Select Action")) {

                    errorText2.setError("");
                    errorText2.setTextColor(Color.RED);//just to highlight that this is an error
                    errorText2.setText("Select Value");


                } else if (strAction.equals("Changed Parts")){
                    fm = getFragmentManager();
                    p = new HardwareFragment();
                    p.show(getSupportFragmentManager(), "Best Players");
                    errorText2.setError(null);
                }else{
                    errorText2.setError(null);
                    fm = getFragmentManager();
                    p = new HardwareFragment();
                    p.show(getSupportFragmentManager(), "Best Players");
                }

                break;


        }

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

        Spinner spinner = (Spinner) parent;

        if (spinner.getId() == R.id.spinner1_id) {
            try {
                strCheck1 = parent.getItemAtPosition(position).toString();
                if (strCheck1.equals("Changed Parts")) {
                    // billable = "1";
                    priceLayout.setVisibility(View.VISIBLE);
                    hideFullLayout.setVisibility(View.VISIBLE);
                    i=0;
                    txtQuantity.setText(String.valueOf(i));
                    String empid = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
                    txtProduct.setText("");
                    txtProductCode.setText("");
                    Load(empid);

                } else if (strCheck1.equals("Need to Change")) {
                    billable = "0";
                    strPrice = "0";
                    sTotalBasic = "0";
                    priceLayout.setVisibility(View.GONE);
                    hideFullLayout.setVisibility(View.GONE);
                    i=0;
                    txtQuantity.setText(String.valueOf(i));
                    String empid = "";
                    txtProduct.setText("");
                    txtProductCode.setText("");
                    Load(empid);

                } else if (strCheck1.equals("Select Action")) {
                    txtProduct.setText("");
                    txtProductCode.setText("");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
            // Toast.makeText(getApplicationContext(), "" + client, Toast.LENGTH_SHORT).show();
            //do this
        } else if (spinner.getId() == R.id.service_id) {
            try {
                strCheck = parent.getItemAtPosition(position).toString();
                if (strCheck.equals("Billable")) {
                    billable = "1";
                    priceLayout.setVisibility(View.VISIBLE);

                } else if (strCheck.equals("Service")) {
                    billable = "0";
                    priceLayout.setVisibility(View.GONE);

                } else if (strCheck.equals("--Select--")) {


                }

            } catch (Exception e) {
                e.printStackTrace();
            }
            // Toast.makeText(getApplicationContext(), "" + client, Toast.LENGTH_SHORT).show();
            //do this
        }


    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    public boolean validate() {
        boolean valid = true;

        TextView errorText = null;
        TextView errorText1 = null;
        TextView errorText2 = null;


        strProduct = txtProduct.getText().toString();
        strPrice = edtRate.getText().toString();
        strQuantity = txtQuantity.getText().toString();
        strProductCode = txtProductCode.getText().toString();

        strService = spinService.getSelectedItem().toString();
        errorText = (TextView) spinService.getSelectedView();

        strAction = spinAction.getSelectedItem().toString();
        errorText1 = (TextView) spinAction.getSelectedView();

        strMeasurement = spinMeasurement.getSelectedItem().toString();
        errorText2 = (TextView) spinMeasurement.getSelectedView();


        if (strProduct.isEmpty()) {
            txtProduct.setError("Enter Description");
            valid = false;
        } else {
            txtProduct.setError(null);
        }

        if (strCheck1.equals("Changed Parts")) {
            if (strCheck.equals("Billable")) {
                if (strPrice.isEmpty()) {
                    edtRate.setError("Enter Hsn");
                    valid = false;
                } else {
                    edtRate.setError(null);
                }
            }
        }


        if (Integer.parseInt(strQuantity) <= 0) {
            txtQuantity.setError("Enter Quantity");
            valid = false;
        } else {
            txtQuantity.setError(null);
        }

        if (strCheck1.equals("Changed Parts")) {
            if (strService.equals("Select Service")) {
                errorText.setError("");
                errorText.setTextColor(Color.RED);//just to highlight that this is an error
                errorText.setText("Select Value");
                valid = false;
            } else {
                errorText.setError(null);

            }
        }

        if (strMeasurement.equals("Select Measurement")) {

            errorText2.setError("");
            errorText2.setTextColor(Color.RED);//just to highlight that this is an error
            errorText2.setText("Select Value");
            valid = false;
        } else {
            errorText2.setError(null);

        }
        if (strAction.equals("Select Action")) {

            errorText1.setError("");
            errorText1.setTextColor(Color.RED);//just to highlight that this is an error
            errorText1.setText("Select Value");
            valid = false;
        } else {
            errorText1.setError(null);

        }
        if (TextUtils.isEmpty(strAction)) {
            errorText1.setError("");
            errorText1.setTextColor(Color.RED);//just to highlight that this is an error
            errorText1.setText("Select Value");
            valid = false;
        } else {
            errorText1.setError(null);

        }

        if (TextUtils.isEmpty(strMeasurement)) {
            errorText2.setError("");
            errorText2.setTextColor(Color.RED);//just to highlight that this is an error
            errorText2.setText("Select Value");
            valid = false;
        } else {
            errorText2.setError(null);

        }


        return valid;
    }

    private void clear() {
        i = 0;
        txtQuantity.setText("0");
        txtProduct.setText("");
        txtProductCode.setText("");
        edtRate.setText("");
        loadSpinner();

    }

    private void addData() {
        if (!validate()) {
            return;
        } else {
            //sHsn,sRate,sQuantity,sGst,sTotalBasic,sTaxAmount,sTotalAmount;
            clear();


            try {
                double c = Integer.parseInt(strQuantity) * Double.valueOf(strPrice);

                sTotalBasic = String.format("%.2f", c);


            } catch (NumberFormatException e1) {
                e1.printStackTrace();
            }

            getClientId();

        }


    }

    private void getClientId() {

        if (billable.equals("1")) {
            NewInvoceList datalistValue = new NewInvoceList(strProduct, strProductCode, strPrice, strQuantity, sTotalBasic, billable, strMeasurement, strAction, qty);
            dataListList.add(datalistValue);
            mAdapter.notifyDataSetChanged();

            addTotal();
        } else {
            strPrice = "0";
            sTotalBasic = "0";

            NewInvoceList datalistValue = new NewInvoceList(strProduct, strProductCode, strPrice, strQuantity, sTotalBasic, billable, strMeasurement, strAction, qty);
            dataListList.add(datalistValue);
            mAdapter.notifyDataSetChanged();

            addTotal();
        }


    }

    @Override
    public void onImageClick(String imageData, String imageCode) {

    }

    @Override
    public void onSumClick(int totalPrice) {


    }

    @Override
    public void onSumDoubleClick(double totalprice) {
        addTotal();

    }

    @Override
    public void onNextActivity(boolean onnextactivity) {

    }

    //@SuppressLint("ValidFragment")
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
                    pos = hardwareList.getMaterialDetails().get(position).getMatCode();
                    value = (String) adapter.getItemAtPosition(position);
                    // checkduplicate(value, pos);
                    for (int i = 0; i < hardwareList.getMaterialDetails().size(); i++) {
                        if (hardwareList.getMaterialDetails().get(i).getDescription().equals(value)) {
                            pos = hardwareList.getMaterialDetails().get(i).getMatCode();
                            qty = hardwareList.getMaterialDetails().get(i).getQuantity();
                            checkduplicate(value,pos);
                            // Toast.makeText(context,pos,Toast.LENGTH_LONG).show();
                        }
                    }
                    /// txtProduct,txtProductCode

                    dismiss();
                    // alert(value);
                    // assuming string and if you want to get the value on click of list item
                    // do what you intend to do on click of listview row
                    // Toast.makeText(getContext(),"Our word : "+pos,Toast.LENGTH_SHORT).show();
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


    private static void checkduplicate(String value, String pos) {
        try {
            if (!(dataListList.size() == 0)) {
                for (int i = 0; i < dataListList.size(); i++) {
                    if (dataListList.get(i).getTitle().equals(value)) {
                        Toast.makeText(context, "" + value + " Already added", Toast.LENGTH_LONG).show();
                        return;
                    }

                }
                for(int i=0;i<hardwareList.getMaterialDetails().size();i++){
                    if (hardwareList.getMaterialDetails().get(i).getDescription().equals(value)) {
                        pos =hardwareList.getMaterialDetails().get(i).getMatCode();
                        if (value.contains(",") || value.contains("'")){
                            txtProduct.setText("Select Product");
                            txtProductCode.setText("");
                            Toast.makeText(context, "You can't add this material right now, Check with Master Materials in CRM (Don't use special characters in Master Materials like Comma's, Single Quotes)", Toast.LENGTH_SHORT).show();
                        }else{
                          //  Toast.makeText(context, "1", Toast.LENGTH_SHORT).show();
                            txtProduct.setText("" + value);
                            txtProductCode.setText("" + pos);
                        }
                        
                       //  Toast.makeText(context,dataListList.get(0).getTitle(),Toast.LENGTH_LONG).show();
                    }
                }

            } else {
                for(int i=0;i<hardwareList.getMaterialDetails().size();i++){
                    if (hardwareList.getMaterialDetails().get(i).getDescription().equals(value)) {
                        pos =hardwareList.getMaterialDetails().get(i).getMatCode();

                        if (value.contains(",") || value.contains("'")){
                            txtProduct.setText("Select Product");
                            txtProductCode.setText("");
                            Toast.makeText(context, "You can't add this material right now, Check with Master Materials in CRM (Don't use special characters in Master Materials like Comma's, Single Quotes)", Toast.LENGTH_SHORT).show();

                        }else{
                            //Toast.makeText(context, pos, Toast.LENGTH_SHORT).show();
                            txtProduct.setText("" + value);
                            txtProductCode.setText("" + pos);
                        }
                        // Toast.makeText(context,pos+"hello",Toast.LENGTH_LONG).show();
                    }
                }
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void addTotal() {
        Double f = 0.0;

        for (int i = 0; i < dataListList.size(); i++) {
            f += Double.valueOf(dataListList.get(i).getItotal());
        }

        // Math.round(f);

        txtWholeAmount.setText(String.valueOf(Math.round(f)));

    }

    private void passDataBill() {


        String Amount1 = txtWholeAmount.getText().toString();
        /*if (Amount1.equalsIgnoreCase("")){
            txtWholeAmount.setError("Enter Subject");
            return;
        }*/

        if (dataListList.size() == 0) {
            Toast.makeText(getApplicationContext(), "Add Details", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent returnIntent = new Intent();
        returnIntent.putParcelableArrayListExtra("mylist1", (ArrayList<NewInvoceList>) dataListList);
        returnIntent.putExtra("txt5", Amount1);
        setResult(Activity.RESULT_OK, returnIntent);
        finish();
        //dataListList.clear();
    }

}


