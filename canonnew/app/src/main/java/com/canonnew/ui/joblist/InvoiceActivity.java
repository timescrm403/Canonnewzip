package com.canonnew.ui.joblist;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.fragment.app.DialogFragment;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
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
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.DataList;
import com.canonnew.model.HardwareList;
import com.canonnew.model.Service;
import com.canonnew.ui.joblist.adapter.SimpleAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;
public class InvoiceActivity extends AppCompatActivity  implements View.OnClickListener,AdapterView.OnItemSelectedListener, OnImageClickListener {

    private ImageView BtnObservation,BtnAction,BtnType;
    public static ArrayList<String> hdwlist = new ArrayList<>();
    public static ArrayList<String> hdwcodelist = new ArrayList<>();
    public static ArrayList<String> svclist = new ArrayList<>();
    public static ArrayList<String> svccodelist = new ArrayList<>();
    // public HardwareFragment p;
    //  public ServiceFragment s;
    static HardwareList hardwareList = new HardwareList();
    static Service serviceList = new Service();
    static String[] HardwareName;
    String[] HardwareCode;
    static String[] Servicename;
    String[] ServiceCode;
    public static String value;
    public static String Spareparts;
    public static String Servicenm;
    public static String Servicevalue;
    public static String codevalue;
    public static String codevalue1;
    public static TextView Erase;
    public static TextView Erase0;
    public String observation;
    public static String pos = "";
    static String pos1 = "";
    public FragmentManager fm;
    public HardwareFragment p;
    public ServiceFragment s;
    private static TextView Action,Amount;
    private static TextView Actioncode;
    private static TextView texServicecode;
    public static TextView Observation;
    private static List<DataList> dataListList = new ArrayList<>();
    private static SimpleAdapter mAdapter;
    RecyclerView recyclerView;
    private LinearLayout linearLayout;
    public EditText editText1,editText2;
    public Button button;

    private static Context context;

    static String selectionArray;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_invoice);
        context=this;
        getSupportActionBar().hide();
        svclist.clear();
        hdwlist.clear();
        Load();
        init();


    }

    private void Load() {

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);


            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<HardwareList> call = api.getMaterials("GetMaterials",id);
            call.enqueue(new Callback<HardwareList>() {
                @Override
                public void onResponse(Call<HardwareList> call, Response<HardwareList> response) {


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
                            }
                            //fm = getFragmentManager();
                            //*p = new HardwareFragment();
                            //p.show(fm, "Best Players");*//*
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                }

                @Override
                public void onFailure(Call<HardwareList> call, Throwable t) {
                    hideLoading();
                    Toast.makeText(InvoiceActivity.this, "Could not able to fetch  list, please try after some time.", Toast.LENGTH_LONG).show();
                }
            });
        } else {
            Helper.showAlert(this, "Internet is not connected");
        }

        if (Helper.isConnected(this)) {

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<Service> call = api.getService("GetMasterServices",id);
            call.enqueue(new Callback<Service>() {
                @Override
                public void onResponse(Call<Service> call, Response<Service> response) {

                    if (response.body() != null) {
                        serviceList = response.body();
                        if (serviceList.getMasterServices() != null && serviceList.getMasterServices().size() > 0) {
                            Servicename = new String[serviceList.getMasterServices().size()];
                            ServiceCode = new String[serviceList.getMasterServices().size()];


                            for (int i = 0; i < serviceList.getMasterServices().size(); i++) {
                                Servicename[i] = serviceList.getMasterServices().get(i).getDescription();
                                ServiceCode[i] = serviceList.getMasterServices().get(i).getServiceCode();
                            }
                        }
                    }
                    // hideLoading();

                    hideLoading();


                }

                @Override
                public void onFailure(Call<Service> call, Throwable t) {
                    hideLoading();
                    Toast.makeText(InvoiceActivity.this, "Could not able to fetch service list, please try after some time.", Toast.LENGTH_LONG).show();
                }
            });
        } else {
            hideLoading();
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void init() {
        BtnObservation=(ImageView)findViewById(R.id.observation_id);
        BtnObservation.setOnClickListener(this);
        BtnAction=(ImageView)findViewById(R.id.action_id);
        BtnAction.setOnClickListener(this);
        BtnType=(ImageView)findViewById(R.id.type_id);
        BtnType.setOnClickListener(this);

        editText1=(EditText)findViewById(R.id.manobse_id);
        editText2=(EditText)findViewById(R.id.actiontext_id);

        button=(Button) findViewById(R.id.addBill_id);
        button.setOnClickListener(this);

        linearLayout=(LinearLayout) findViewById(R.id.typeview_id);

        Observation =(TextView) findViewById(R.id.obse);
        // Operatinghrs = findViewById(R.id.opt_hrs);
        Action = findViewById(R.id.action);
        Actioncode = findViewById(R.id.actioncode);
        Amount = findViewById(R.id.amount_id);
        texServicecode = findViewById(R.id.service_code);

        dataListList.clear();
        Spareparts="";
        codevalue="";
        codevalue1="";
        Servicenm="";
        svclist.clear();
        svccodelist.clear();
        hdwlist.clear();
        hdwcodelist.clear();
        recyclerView=(RecyclerView)findViewById(R.id.Recyler_View);
        mAdapter = new SimpleAdapter(getApplicationContext(),dataListList,this,null,1,null,null);
        RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(getApplicationContext());
        recyclerView.setLayoutManager(mLayoutManager);
        recyclerView.setAdapter(mAdapter);

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.addBill_id:
                passDataBill();
                break;
            case R.id.observation_id:
                fm = getFragmentManager();
                s = new ServiceFragment();
                s.show(getSupportFragmentManager(), "Best Players");
                break;
            case R.id.action_id:
                fm = getFragmentManager();
                p = new HardwareFragment();
                p.show(getSupportFragmentManager(), "Best Players");
                break;
            case R.id.type_id:
                BtnType.setVisibility(View.VISIBLE);
                if (linearLayout.getVisibility() == View.VISIBLE) {
                    // Its visible
                    linearLayout.setVisibility(View.GONE);
                } else {
                    // Either gone or invisible
                    linearLayout.setVisibility(View.VISIBLE);
                }
                break;


        }

    }



    @Override
    public void onImageClick(String imageData,String imageCode) {
        // Toast.makeText(getApplicationContext(), imageData, Toast.LENGTH_LONG).show();
        NewErase(imageData,imageCode);

    }

    @Override
    public void onSumClick(int totalPrice) {
        //  Toast.makeText(getApplicationContext(),"" + totalPrice,Toast.LENGTH_SHORT).show();
        Amount.setText(String.valueOf(totalPrice));

    }

    @Override
    public void onSumDoubleClick(double totalprice) {

    }

    @Override
    public void onNextActivity(boolean onnextactivity) {

    }


    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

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
                    checkduplicate(value, pos);
                    dismiss();
                    // alert(value);
                    // assuming string and if you want to get the value on click of list item
                    // do what you intend to do on click of listview row
                    // Toast.makeText(getApplicationContext(),"Our word : "+value,Toast.LENGTH_SHORT).show();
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
            if (!(hdwlist.size() == 0)) {
                for (int i = 0; i < hdwlist.size(); i++) {
                    if (hdwlist.get(i).equals(value)) {
                        Toast.makeText(context, "" + value + " Already added", Toast.LENGTH_LONG).show();
                        return;
                    }

                }
                for(int i=0;i<hardwareList.getMaterialDetails().size();i++){
                    if (hardwareList.getMaterialDetails().get(i).getDescription().equals(value)) {
                        pos =hardwareList.getMaterialDetails().get(i).getMatCode();
                        printdata(value, pos);
                       // Toast.makeText(context,pos,Toast.LENGTH_LONG).show();
                    }
                }

            } else {
                for(int i=0;i<hardwareList.getMaterialDetails().size();i++){
                    if (hardwareList.getMaterialDetails().get(i).getDescription().equals(value)) {
                        pos =hardwareList.getMaterialDetails().get(i).getMatCode();
                        printdata(value, pos);
                       // Toast.makeText(context,pos,Toast.LENGTH_LONG).show();
                    }
                }
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printdata(String value1, String codeposition) {
        if (value1.isEmpty()) {
            Toast.makeText(context, "Select Appropriate Sparepart", Toast.LENGTH_SHORT).show();
        } else {
            hdwlist.add(value1);
            suggestionDialog(value1,codeposition,"1");
            Toast.makeText(context, "" + value1 + " Added", Toast.LENGTH_SHORT).show();
            hdwcodelist.add(codeposition);
            StringBuilder builder = new StringBuilder();
            StringBuilder buildercode = new StringBuilder();
            for (String details : hdwlist) {
                builder.append(details + ",");
            }
            for (String detailscode : hdwcodelist) {
                buildercode.append(detailscode + ",");
            }

            Spareparts = builder.toString();
            if (Spareparts.length() > 1) {
                Action.setText(Spareparts.substring(0, Spareparts.length() - 1));
            } else {
                Action.setText(Spareparts);
            }
            codevalue = buildercode.toString();
            if (codevalue.length() > 1) {
                Actioncode.setText(codevalue.substring(0, codevalue.length() - 1));
            } else {
                Actioncode.setText(codevalue);
            }
        }
    }

    //@SuppressLint("ValidFragment")
    public static class ServiceFragment extends DialogFragment {

        Button btn;
        ListView lv;
        SearchView sv;
        ArrayAdapter<String> adapter;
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
            adapter = new ArrayAdapter<String>(getActivity(), android.R.layout.simple_list_item_1, Servicename);
            lv.setAdapter(adapter);

            lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapter, View v, int position, long arg3) {

                    pos1 = serviceList.getMasterServices().get(position).getServiceCode();
                    Servicevalue = (String) adapter.getItemAtPosition(position);
                    checkduplicateservice(Servicevalue, pos1);
                    dismiss();


                    // alert(value);

                    // assuming string and if you want to get the value on click of list item
                    // do what you intend to do on click of listview row
                    // Toast.makeText(getApplicationContext(),"Our word : "+value,Toast.LENGTH_SHORT).show();
                }
            });


            //SEARCH
            sv.setQueryHint("Select Service..");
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

    private static void checkduplicateservice(String service, String pos1) {
        try {
            if (!(svclist.size() == 0)) {
                for (int i = 0; i < svclist.size(); i++) {
                    if (svclist.get(i).equals(service)) {
                        Toast.makeText(context, "" + service + " Already added", Toast.LENGTH_LONG).show();
                        return;
                    }
                }
                for(int i=0;i<serviceList.getMasterServices().size();i++){
                    if (serviceList.getMasterServices().get(i).getDescription().equals(service)) {
                        String hi =serviceList.getMasterServices().get(i).getServiceCode();
                        printservicedata(service, hi);
                        //Toast.makeText(context,hi,Toast.LENGTH_LONG).show();
                    }
                }

            } else {
                for(int i=0;i<serviceList.getMasterServices().size();i++){
                    if (serviceList.getMasterServices().get(i).getDescription().equals(service)) {
                        String hi =serviceList.getMasterServices().get(i).getServiceCode();
                        printservicedata(service, hi);
                        //Toast.makeText(context,hi,Toast.LENGTH_LONG).show();
                    }
                }
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printservicedata(String service1, String codeposition1) {

        if (service1.isEmpty()) {
            Toast.makeText(context, "Select Appropriate Service", Toast.LENGTH_SHORT).show();
        } else {
            svclist.add(service1);

            suggestionDialog(service1, codeposition1, "0");

            Toast.makeText(context, "" + service1 + " Added", Toast.LENGTH_SHORT).show();
            svccodelist.add(codeposition1);
            StringBuilder builder = new StringBuilder();
            StringBuilder buildercode1 = new StringBuilder();
            for (String details : svclist) {
                builder.append(details + ",");
            }

            for (String detailscode1 : svccodelist) {
                buildercode1.append(detailscode1 + ",");
            }
            Servicenm = builder.toString();
            if (Servicenm.length() > 1) {
                Observation.setText(Servicenm.substring(0, Servicenm.length() - 1));
            } else {
                Observation.setText(Servicenm);
            }

            codevalue1 = buildercode1.toString();
            if (codevalue1.length() > 1) {
                texServicecode.setText(codevalue1.substring(0, codevalue1.length() - 1));
            } else {
                texServicecode.setText(codevalue1);
            }
        }


    }

    private void NewErase(String imageData, String imageCode){
        //  Toast.makeText(getApplicationContext(), "called", Toast.LENGTH_LONG).show();

        if (svclist.contains(imageData)) {

            if (svclist.size() < 1) {
                //Toast.makeText(InvoiceActivity.this, "Choose Service From List", Toast.LENGTH_SHORT).show();
            } else {
                svclist.size();
                svclist.remove(imageData);
                svclist.size();
                svccodelist.size();
                svccodelist.remove(imageCode);
                svccodelist.size();
                Observation.setText("");
                texServicecode.setText("");
                StringBuilder builder = new StringBuilder();
                StringBuilder buildercode1 = new StringBuilder();
                for (String details : svclist) {
                    builder.append(details + ",");
                }
                Servicenm = builder.toString();
                if (Servicenm.length() > 1) {
                    Observation.setText(Servicenm.substring(0, Servicenm.length() - 1));
                } else {
                    Observation.setText(Servicenm);
                }

                for (String detailscode1 : svccodelist) {
                    buildercode1.append(detailscode1 + ",");
                }

                codevalue1 = buildercode1.toString();
                if (codevalue1.length() > 1) {
                    texServicecode.setText(codevalue1.substring(0, codevalue1.length() - 1));
                } else {
                    texServicecode.setText(codevalue1);
                }


            }
        } else {

            if (hdwlist.size() < 1) {
                // Toast.makeText(FieldServiceReport.this, "Choose Spareparts From List", Toast.LENGTH_SHORT).show();
            } else {
                hdwlist.size();
                hdwlist.remove(imageData);
                hdwlist.size();
                hdwcodelist.size();
                hdwcodelist.remove(imageCode);
                hdwcodelist.size();
                Action.setText("");
                Actioncode.setText("");
                StringBuilder builder = new StringBuilder();
                StringBuilder buildercode = new StringBuilder();
                for (String details : hdwlist) {
                    builder.append(details + ",");
                }
                Spareparts = builder.toString();
                if (Spareparts.length() > 1) {
                    Action.setText(Spareparts.substring(0, Spareparts.length() - 1));
                } else {
                    Action.setText(Spareparts);
                }
                for (String detailscode : hdwcodelist) {
                    buildercode.append(detailscode + ",");
                }

                codevalue = buildercode.toString();
                if (codevalue.length() > 1) {
                    Actioncode.setText(codevalue.substring(0, codevalue.length() - 1));
                } else {
                    Actioncode.setText(codevalue);
                }
                //spareshow(Spareparts);


            }
        }
    }

    private void passDataBill() {

        String manobse=editText1.getText().toString();
        String manaction=editText2.getText().toString();
        String observationText= Observation.getText().toString();
        String texServicecodeText= (String) texServicecode.getText();
        String actionText= Action.getText().toString();
        String actionCodeText= (String) Actioncode.getText();

        String Amount1=Amount.getText().toString();

       /* ArrayList<String> selectedItems=null;
        try {
            selectedItems = new ArrayList<String>();

            for (int i = 0; i < dataListList.size(); i++) {
                selectedItems.add(dataListList.get(i).getTitle()+","+dataListList.get(i).getPrice()+","+dataListList.get(i).getQuantity()+","+dataListList.get(i).getItotal()+","+dataListList.get(i).getFlag());

            }
            selectedItems.size();
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Toast.makeText(getApplicationContext(),""+arrayList.size(),Toast.LENGTH_LONG).show();
        if (selectedItems.size()<1) {
            Toast.makeText(getApplicationContext(), "please add atleat one bill", Toast.LENGTH_LONG).show();
            return;
        }*/

        Intent returnIntent = new Intent();
        returnIntent.putParcelableArrayListExtra("mylist1", (ArrayList<DataList>) dataListList);
        returnIntent.putExtra("txt1", manobse);
        returnIntent.putExtra("txt2", manaction);
        returnIntent.putExtra("txt3", texServicecodeText);
        returnIntent.putExtra("txt4", actionCodeText);
        returnIntent.putExtra("txt5", Amount1);
        setResult(Activity.RESULT_OK,returnIntent);
        finish();
        //dataListList.clear();
    }


    private static void suggestionDialog(String selection, String codeposition,String flag){

        final String[] value1=context.getResources().getStringArray(R.array.billable_status);

        AlertDialog.Builder builder=new AlertDialog.Builder(context)
                .setTitle("Add To");
        builder.setCancelable(false);
        // .setMessage("Are you sure you want to delete this entry?");

        builder.setSingleChoiceItems(R.array.billable_status, -1, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                selectionArray=value1[which];

                if (selectionArray != null){
                    if (selectionArray.equals("Billable")){
                        // detailsDialog();
                        getClientId(selection,codeposition,flag,"1");
                        selectionArray=null;
                        dialog.dismiss();
                    }
                    else {
                        getClientId(selection,codeposition,flag,"0");
                        selectionArray=null;
                        dialog.dismiss();
                    }
                }
                else {
                    Toast.makeText(context, "Please Select ", Toast.LENGTH_LONG).show();
                    return;
                }

            }
        });




        AlertDialog alertDialog1 = builder.create();
        alertDialog1.setCanceledOnTouchOutside(false);
        alertDialog1.show();



    }

    private static void getClientId(String selection, String codeposition,String flag,String billable) {
        DataList datalistValue = new DataList(selection,codeposition, "0", "0", "0",flag,billable);
        dataListList.add(datalistValue);
        mAdapter.notifyDataSetChanged();
    }



}
