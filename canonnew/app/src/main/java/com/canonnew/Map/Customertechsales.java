package com.canonnew.Map;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.FragmentManager;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.AppointmentRegisterData;
import com.canonnew.model.AreaModel;
import com.canonnew.model.EnquiryDataList;
import com.canonnew.model.HardwareList;
import com.canonnew.model.StateModel;
import com.canonnew.ui.admin.AppointmentRegisterAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;


import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;


public class Customertechsales extends AppCompatActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener {
    TextView date1,date2,time1, txtQuantity, txtAdd, txtClear,detail;
    Spinner spinner, spinner1, spinner2, spinner3;
    Retrofit mclient;
    Api mAPIInterface;
    EnquiryDataList userlist;
    HardwareList userlist1;
    AreaModel area;
    StateModel state;
    ProductListAdapter adapter1;
    RecyclerView recycle;
    private Button btnAddQuotation;
    public int i;
    private ImageView imgAdd, imgSub;
    private RecyclerView recyclerView;
    private EditText txtsubDescription;
    CardView cd;
    public String strProduct,strsubdescription,strquantity,strProductId,strCommittedDate="",strCallDate="",strCommittedTime="",strEnquirform="",strEnquiryId,strdescription,customerID;
    public ArrayList<AppointmentRegisterData> appointmentDataList=new ArrayList();
    ArrayList<HardwareList.MaterialDetail>jobs;
    public String custname,mob,email,address11,area1,city1,state1,appointment="false",statecode,areacode,contactperson;
    EditText name1,mobile1,mail1,address1,city11,contact;
    public AppointmentRegisterAdapter adapter;

    static String[] HardwareName;
    String[] HardwareCode;
    public static String value = "";
    public static String pos = "";
    public FragmentManager fm;
    public HardwareFragment1 p;
    static HardwareList hardwareList = new HardwareList();
    private static TextView product, txtProductCode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customertechsales);
        recyclerView=(RecyclerView)findViewById(R.id.recyclerView);
        date1 = (TextView) findViewById(R.id.lblComittedDate);
        date2 = (TextView) findViewById(R.id.lblCallDate);
        time1 = (TextView) findViewById(R.id.lblComittedTime);

        product = (TextView) findViewById(R.id.product_id1);
        product.setOnClickListener(this);


        final Calendar myCalendar = Calendar.getInstance();
        spinner = (Spinner) findViewById(R.id.spinner2);
        spinner.setOnItemSelectedListener(this);
        spinner1 = (Spinner) findViewById(R.id.spinner3);
        spinner1.setOnItemSelectedListener(this);
        txtsubDescription = (EditText) findViewById(R.id.subdescription_id);
        spinner2 = (Spinner) findViewById(R.id.enquiryForm_id);
        spinner2.setOnItemSelectedListener(this);
       // spinner3 = (Spinner) findViewById(R.id.product_id);
        //spinner3.setOnItemSelectedListener(this);
        btnAddQuotation =  findViewById(R.id.btnappointment_id);
        btnAddQuotation.setOnClickListener(this);
        cd = (CardView) findViewById(R.id.top_view);
        txtQuantity = (TextView) findViewById(R.id.quantity_id);
        detail = (TextView) findViewById(R.id.invoice_id);
        txtAdd = (TextView) findViewById(R.id.add_id);
        txtAdd.setOnClickListener(this);
        txtClear = (TextView) findViewById(R.id.clear_id);
        txtClear.setOnClickListener(this);
        imgAdd = (ImageView) findViewById(R.id.increment_btn);
        imgSub = (ImageView) findViewById(R.id.decrement_btn);
        imgAdd.setOnClickListener(this);
        imgSub.setOnClickListener(this);
        name1=(EditText) findViewById(R.id.name1);
        mobile1=(EditText) findViewById(R.id.mobile1);
        mail1=(EditText) findViewById(R.id.mail1);
        city11=(EditText) findViewById(R.id.city1);
        address1=(EditText) findViewById(R.id.address1);
        contact=(EditText) findViewById(R.id.contact);
        SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MMM/yy", Locale.UK);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MMM/yy", Locale.UK);
        date1.setText(sdf1.format(myCalendar.getTime()));
        date2.setText(sdf.format(myCalendar.getTime()));
        time1.setText(new SimpleDateFormat("HH:mm", Locale.US).format(new Date()));
        strCommittedTime=time1.getText().toString();
        txtProductCode = (TextView) findViewById(R.id.productCode_id);
        getList();
        getList1();
        getList2();
        Load();
        cd.setVisibility(View.VISIBLE);
        detail.setVisibility(View.VISIBLE);
        appointment="true";
        btnAddQuotation.setText( "Add Appointment" );
       // getList3();
        adapter = new AppointmentRegisterAdapter(appointmentDataList);
        final LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
        Bundle bundle = getIntent().getExtras();

            customerID = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);


        DatePickerDialog.OnDateSetListener date = new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                // TODO Auto-generated method stub
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "dd/MMM/yy"; //In which you need put here
                SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MMM/yy", Locale.UK);
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.UK);
                date1.setText(sdf1.format(myCalendar.getTime()));
                strCommittedDate = sdf.format(myCalendar.getTime());
            }

        };
        date1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(Customertechsales.this, date, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });
        DatePickerDialog.OnDateSetListener date1 = new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                // TODO Auto-generated method stub
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "dd/MMM/yy"; //In which you need put here
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.UK);
                SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MMM/yy", Locale.UK);
                date2.setText(sdf1.format(myCalendar.getTime()));
                strCallDate = sdf.format(myCalendar.getTime());
            }

        };
        date2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(Customertechsales.this, date1, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });
        time1.setOnClickListener( new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Calendar mcurrentTime = Calendar.getInstance();
                int hour = mcurrentTime.get(Calendar.HOUR_OF_DAY);
                int minute = mcurrentTime.get( Calendar.MINUTE);
                TimePickerDialog mTimePicker;
                mTimePicker = new TimePickerDialog(Customertechsales.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker timePicker, int selectedHour, int selectedMinute) {
                        time1.setText( selectedHour + ":" + selectedMinute);
                        strCommittedTime=time1.getText().toString();
                    }
                }, hour, minute, true);//Yes 24 hour time
                mTimePicker.setTitle("Select Time");
                mTimePicker.show();

            }
        } );

        CheckBox chk = (CheckBox) findViewById(R.id.simpleCheckBox);
        chk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean checked = ((CheckBox) v).isChecked();
                // Check which checkbox was clicked
                if (checked) {
                    cd.setVisibility(View.VISIBLE);
                    detail.setVisibility(View.VISIBLE);
                    appointment="true";
                    btnAddQuotation.setText( "Add Appointment" );

                } else {
                    cd.setVisibility(View.GONE);
                    detail.setVisibility(View.GONE);
                    appointment="false";
                    btnAddQuotation.setText( "Add Customer" );
                }
            }
        });

    }

    private void getList() {

        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        mAPIInterface.getArea("GetAreas",id).enqueue(new Callback<AreaModel>() {
            @Override
            public void onResponse(Call<AreaModel> call, Response<AreaModel> response) {
                //  hideLoading();

                if (response != null && response.body() != null) {
                    //   hideLoading();

                    area = response.body();
                    loadSpinner();
                }

            }

            @Override
            public void onFailure(Call<AreaModel> call, Throwable t) {
                // hideLoading();

            }
        });
    }

    private void getList1() {
//String id="1085";
        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        mAPIInterface.getState("GetStates",id).enqueue(new Callback<StateModel>() {
            @Override
            public void onResponse(Call<StateModel> call, Response<StateModel> response) {
                //  hideLoading();

                if (response != null && response.body() != null) {
                    //   hideLoading();

                    state = response.body();
                    loadSpinner1();
                }

            }

            @Override
            public void onFailure(Call<StateModel> call, Throwable t) {
                // hideLoading();

            }
        });
    }

    private void getList2() {
//String id="1085";
        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        mAPIInterface.getEnquiryList("GetEnquiryFrom",id).enqueue(new Callback<EnquiryDataList>() {
            @Override
            public void onResponse(Call<EnquiryDataList> call, Response<EnquiryDataList> response) {
                //  hideLoading();

                if (response != null && response.body() != null) {
                    //   hideLoading();

                    userlist = response.body();
                    loadSpinner2();
                }

            }

            @Override
            public void onFailure(Call<EnquiryDataList> call, Throwable t) {
                // hideLoading();

            }
        });
    }


    private void loadSpinner() {

        if (area.getAreaList() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();
            items.add("");
            for (int i = 0; i < area.getAreaList().size(); i++) {
                items.add(area.getAreaList().get(i).getArea());
            }
            generateSpinner(items, spinner);
        }

    }

    private void loadSpinner1() {

        if (state.getStateList() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();
            items.add("");
            for (int i = 0; i < state.getStateList().size(); i++) {
                items.add(state.getStateList().get(i).getState());
            }
            generateSpinner(items, spinner1);
        }

    }

    private void loadSpinner2() {

        if (userlist.getEnquiryList() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();
            items.add("");
            for (int i = 0; i < userlist.getEnquiryList().size(); i++) {
                items.add(userlist.getEnquiryList().get(i).getCompanyName());
            }
            generateSpinner(items, spinner2);
        }

    }


    private void generateSpinner(List<String> items, Spinner spinner) {
        if (getApplicationContext() != null) {
            ArrayAdapter aa = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_item, items);
            aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinner.setAdapter(aa);
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.increment_btn:
                i++;
                txtQuantity.setText(String.valueOf(i));
                break;

            case R.id.decrement_btn:
                if (i > 0) {
                    i--;
                    txtQuantity.setText(String.valueOf(i));
                }
                break;

            case R.id.add_id:
                addData();
                clear();
                break;

            case R.id.clear_id:
                clear();
                break;


            case R.id.product_id1:
               // Toast.makeText(getApplicationContext(),"hi",Toast.LENGTH_SHORT).show();
              //  showdialog();
                fm = getFragmentManager();
                p = new Customertechsales.HardwareFragment1();
                p.show(getSupportFragmentManager(), "Best Players");
                break;



            case R.id.btnappointment_id:
/*
                if(appointment.equalsIgnoreCase("false")){

                    update1();
                }else {*/


                    update();

               // }
                break;
        }
    }
    public static class HardwareFragment1 extends DialogFragment {

        Button btn;
        ListView lv;
        SearchView sv;
        ArrayAdapter<String> adapter;



        @Override
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            // TODO Auto-generated method stub
            View rootView = inflater.inflate(R.layout.alert, null);

            //SET TITLE DIALOG TITLE
            // getDialog().setTitle("Best Players In The World");
            getDialog().setCancelable(false);

            //BUTTON,LISTVIEW,SEARCHVIEW INITIALIZATIONS
            lv = (ListView) rootView.findViewById(R.id.listView1);
            sv = (SearchView) rootView.findViewById(R.id.searchView1);
            btn = (Button) rootView.findViewById(R.id.dismiss);
            final String strProduct1 ;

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
                    pos = hardwareList.getMaterialDetails().get(position).getMatId();

                    value = (String) adapter.getItemAtPosition(position);
                    // checkduplicate(value, pos);
                    /// txtProduct,txtProductCode
                    product.setText(value);
                   //txtProductCode.setText("" + pos);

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
    private void Load() {

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);


            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<HardwareList> call = api.getMaterials("GetMaterials",id);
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
                    Toast.makeText(Customertechsales.this, "Could not able to fetch  list, please try after some time.", Toast.LENGTH_LONG).show();
                }
            });
        } else {
            Helper.showAlert(this, "Internet is not connected");
        }


    }
    private void showdialog() {

        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(Customertechsales.this);
        LayoutInflater inflater = this.getLayoutInflater();
        final View dialogView = inflater.inflate(R.layout.alert, null);
        dialogBuilder.setView(dialogView);
        recycle=dialogView.findViewById(R.id.recyclerView);


        getList3();
        dialogBuilder.setTitle("Select Product");
        //dialogBuilder.setMessage("Enter text below");
/*
        dialogBuilder.setPositiveButton("submit", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {





            }
        });
*/
        dialogBuilder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {
                //pass
            }
        });
        AlertDialog b = dialogBuilder.create();
        b.show();

    }
    private void getList3() {

        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        mAPIInterface.getMaterials("GetMaterials",id).enqueue(new Callback<HardwareList>() {
            @Override
            public void onResponse(Call<HardwareList> call, Response<HardwareList> response) {
                try{
                    if(response!=null){
                        HardwareList joblist=response.body();
                        jobs=new ArrayList<>();
                        if(joblist.getMaterialDetails()!=null){
                            jobs.addAll(joblist.getMaterialDetails());
                            show();
                        }


                    }
                }catch (Exception e){
                    e.printStackTrace();
                }


            }

            @Override
            public void onFailure(Call<HardwareList> call, Throwable t) {


            }
        });
    }
public void show(){
        LinearLayoutManager manager=new LinearLayoutManager(this);
    recycle.setLayoutManager(manager);
    recycle.setHasFixedSize(true);
    adapter1=new ProductListAdapter(getApplicationContext(),jobs);
    recycle.setAdapter(adapter1);
}

    private void clear() {
        i=0;
        txtQuantity.setText("0");
        txtsubDescription.setText("");

       // loadProduct();

    }

    private void addData() {

        if(!Firstvalidate()){
            return;
        }
        else {

           /* for (int i=0;i<userlist1.getMaterialDetails().size();i++){

                if (strProduct.equals(userlist1.getMaterialDetails().get(i).getDescription())){
                    strProductId=userlist1.getMaterialDetails().get(i).getMatId().toString();
                }
            }*/
            strProductId=pos;
            AppointmentRegisterData quotationList1 = new AppointmentRegisterData(strProduct,strProductId,strsubdescription,strquantity);
            appointmentDataList.add(quotationList1);
            adapter.notifyDataSetChanged();
            Toast.makeText(getApplicationContext(),"Added",Toast.LENGTH_SHORT).show();


        }
    }
    public boolean Firstvalidate(){

        boolean valid = true;
        strProduct =product.getText().toString();
      //  strProductCode = txtProductCode.getText().toString();
      //  strProduct=spinner3.getSelectedItem().toString();
      //  TextView errorText = (TextView)spinner3.getSelectedView();
        strsubdescription = txtsubDescription.getText().toString();
        strsubdescription=strsubdescription.replace("'"," ");
        strsubdescription=strsubdescription.replace(","," ");
        strquantity = txtQuantity.getText().toString();



        if (strsubdescription.isEmpty() ) {
            txtsubDescription.setError("Enter Description");
            valid = false;
        } else {
            txtsubDescription.setError(null);
        }

        if (Integer.parseInt(strquantity)<=0){
            txtQuantity.setError("Enter Quantity");
            valid = false;
        }
        else {
            txtQuantity.setError(null);
        }

      /*  if (TextUtils.isEmpty(strProduct)) {
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select Value");
            valid = false;
        }
        else {
            errorText.setError(null);

        }*/

        return valid;
    }

    public boolean Secondvalidate(){

        boolean valid = true;


        strEnquirform=spinner2.getSelectedItem().toString();
       // TextView errorText = (TextView)spinner2.getSelectedView();

        strCommittedDate = date1.getText().toString();
        strCallDate = date2.getText().toString();
        area1=spinner.getSelectedItem().toString();
        state1=spinner1.getSelectedItem().toString();



        /*if (strCommittedDate.isEmpty() ) {
            date1.setError("Enter Description");
            valid = false;
        } else {
            date1.setError(null);
        }*/

        /*if (strdescription.isEmpty() ) {
            txtDescription.setError("Enter Description");
            valid = false;
        } else {
            txtDescription.setError(null);
        }*/



       /* if (TextUtils.isEmpty(strEnquirform)) {
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select Value");
            valid = false;
        }
        else {
            errorText.setError(null);

        }
*/

        custname=name1.getText().toString();
        custname=custname.replace("'"," ");
        custname=custname.replace(","," ");
        mob=mobile1.getText().toString();
        email=mail1.getText().toString();
        email=email.replace("'"," ");
        email=email.replace(","," ");
        address11=address1.getText().toString();
        address11=address11.replace("'"," ");
        address11=address11.replace(","," ");
        city1=city11.getText().toString();
        city1=city1.replace("'"," ");
        city1=city1.replace(","," ");
        contactperson=contact.getText().toString();
        contactperson=contactperson.replace("'"," ");
        contactperson=contactperson.replace(","," ");

        TextView errorText2 = (TextView)spinner.getSelectedView();
        TextView errorText1 = (TextView)spinner1.getSelectedView();

        area1=spinner.getSelectedItem().toString();
        state1=spinner1.getSelectedItem().toString();



        if (strEnquirform.isEmpty() ) {
            strEnquirform="";

        }

        if (contactperson.isEmpty() ) {
            contact.setError("Enter customername");
            valid = false;
        } else {
            contact.setError(null);
        }

        if (custname.isEmpty() ) {
            name1.setError("Enter customername");
            valid = false;
        } else {
            name1.setError(null);
        }
        if (email.isEmpty() ) {
            mail1.setError("Enter customername");
            valid = false;
        } else {
            mail1.setError(null);
        }
        if (address11.isEmpty() ) {
            address1.setError("Enter customername");
            valid = false;
        } else {
            address1.setError(null);
        }

        if (city1.isEmpty() ) {
            city11.setError("Enter customername");
            valid = false;
        } else {
            city11.setError(null);
        }
        if (contactperson.isEmpty() ) {
            contact.setError("Enter customername");
            valid = false;
        } else {
            contact.setError(null);
        }
        if (mob.isEmpty() ) {
            mobile1.setError("Enter Mobile Number");
            valid = false;
        } else {
            mobile1.setError(null);
        }

        if (TextUtils.isEmpty(area1)) {
            errorText2.setError("");
            errorText2.setTextColor(Color.RED);//just to highlight that this is an error
            errorText2.setText("Select Value");
            valid = false;
        }
        else {
            errorText2.setError(null);

        }

        if (TextUtils.isEmpty(state1)) {
            errorText1.setError("");
            errorText1.setTextColor(Color.RED);//just to highlight that this is an error
            errorText1.setText("Select Value");
            valid = false;
        }
        else {

            errorText1.setError(null);

        }




        return valid;
    }
    public boolean thirdvalidate(){

        boolean valid = true;
        strEnquirform=spinner2.getSelectedItem().toString();
        // TextView errorText = (TextView)spinner2.getSelectedView();

        strCommittedDate = date1.getText().toString();
        strCallDate = date2.getText().toString();
        custname=name1.getText().toString();
        mob=mobile1.getText().toString();
        email=mail1.getText().toString();
        address11=address1.getText().toString();
        city1=city11.getText().toString();
        contactperson=contact.getText().toString();

        TextView errorText = (TextView)spinner.getSelectedView();
        TextView errorText1 = (TextView)spinner1.getSelectedView();

        area1=spinner.getSelectedItem().toString();
        state1=spinner1.getSelectedItem().toString();

        if (strEnquirform.isEmpty() ) {
            strEnquirform="";

        }
        if (custname.isEmpty() ) {
            name1.setError("Enter customername");
            valid = false;
        } else {
            name1.setError(null);
        }
        if (mob.isEmpty() ) {
            mobile1.setError("Enter Mobile Number");
            valid = false;
        } else {
            mobile1.setError(null);
        }

        if (TextUtils.isEmpty(area1)) {
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select Value");
            valid = false;
        }
        else {
            errorText.setError(null);

        }

        if (TextUtils.isEmpty(state1)) {
            errorText1.setError("");
            errorText1.setTextColor(Color.RED);//just to highlight that this is an error
            errorText1.setText("Select Value");
            valid = false;
        }
        else {
            errorText1.setError(null);

        }

        return valid;
    }

    private void update1() {

        if (!thirdvalidate()) {
            return;
        } else {

            for (int i = 0; i < area.getAreaList().size(); i++) {

                if (area1.equals(area.getAreaList().get(i).getArea())) {
                    areacode = area.getAreaList().get(i).getAreaCode().toString();
                }
            }
                for (int j = 0; j < state.getStateList().size(); j++) {

                    if (state1.equals(state.getStateList().get(j).getState())) {
                        statecode = state.getStateList().get(j).getStatecode().toString();
                    }
                }
            ArrayList<String> selectedItems=null;


            if (Helper.isConnected(this)) {
                    showLoadingDialog(this);
                    //String empid="1";
                    mclient = Client.getClient();
                    mAPIInterface = mclient.create(Api.class);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

                mAPIInterface.appointment("CreateAppointmentTech", custname,contactperson, mob, email, address11, areacode , statecode,city1, appointment,strEnquiryId,customerID,strCommittedDate,strCallDate,strCommittedTime,selectedItems,id).enqueue(new Callback<ResponseBody>() {
                        @Override
                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                            try {
                                hideLoading();
                                Toast.makeText(getApplicationContext(), "Customer Added", Toast.LENGTH_SHORT).show();
                                setResult( Activity.RESULT_OK);
                                finish();

                            } catch (Exception e) {
                                hideLoading();
                                e.printStackTrace();
                            }
                            hideLoading();
                        }

                        @Override
                        public void onFailure(Call<ResponseBody> call, Throwable t) {
                            hideLoading();
                            Toast.makeText(getApplicationContext(), "Appointment not Added", Toast.LENGTH_SHORT).show();
                        }
                    });

                }

                else {
                    Helper.showAlert(this, "Internet is not connected");
                }
            }
        }
    private void update() {

        if(!Secondvalidate()){
            Toast.makeText(Customertechsales.this, "Please enter all values", Toast.LENGTH_LONG).show();

            return;
            /*if(!thirdvalidate()){
                return;
            }*/
        }
        else {

            if(appointmentDataList.size()<=0){
                Toast.makeText(getApplicationContext(),"Add Products",Toast.LENGTH_SHORT).show();
                return;

            }

            for (int i=0;i<userlist.getEnquiryList().size();i++){

                if (strEnquirform.equals(userlist.getEnquiryList().get(i).getCompanyName())){
                    strEnquiryId=userlist.getEnquiryList().get(i).getEnquiryId().toString();
                }
            }
            for (int i = 0; i < area.getAreaList().size(); i++) {

                if (area1.equals(area.getAreaList().get(i).getArea())) {
                    areacode = area.getAreaList().get(i).getAreaCode().toString();
                }
            }
            for (int j = 0; j < state.getStateList().size(); j++) {

                if (state1.equals(state.getStateList().get(j).getState())) {
                    statecode = state.getStateList().get(j).getStatecode().toString();
                }
            }
            ArrayList<String> selectedItems=null;
            try {
                selectedItems = new ArrayList<String>();

                for (int i = 0; i < appointmentDataList.size(); i++) {
                    selectedItems.add(appointmentDataList.get(i).getProduct()+","+appointmentDataList.get(i).getProductId()+","+appointmentDataList.get(i).getDescription()+","+appointmentDataList.get(i).getQuantity());

                }
                selectedItems.size();
            } catch (Exception e) {
                e.printStackTrace();
            }


            if (Helper.isConnected(this)) {
                showLoadingDialog(this);
                //String empid="1";
                mclient = Client.getClient();
                mAPIInterface = mclient.create(Api.class);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

                mAPIInterface.appointment("CreateAppointmentTech", custname,contactperson, mob, email, address11, areacode , statecode,city1, appointment,strEnquiryId,customerID,strCommittedDate,strCallDate,strCommittedTime,selectedItems,id).enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                        try {
                            hideLoading();
                            Toast.makeText(getApplicationContext(), "Appointment Added", Toast.LENGTH_SHORT).show();
                            setResult( Activity.RESULT_OK);
                            finish();

                        } catch (Exception e) {
                            hideLoading();
                            e.printStackTrace();
                        }
                        hideLoading();
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        hideLoading();
                        Toast.makeText(getApplicationContext(), "Appointment not Added", Toast.LENGTH_SHORT).show();
                    }
                });

            }

            else {
                Helper.showAlert(this, "Internet is not connected");
            }

        }
    }
    }

