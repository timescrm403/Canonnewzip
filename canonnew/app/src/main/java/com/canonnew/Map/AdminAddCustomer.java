package com.canonnew.Map;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Html;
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
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.AreaModel;
import com.canonnew.model.BrandNameModel;
import com.canonnew.model.ContractSchemeModel;
import com.canonnew.model.ContractTypeModel;
import com.canonnew.model.GetModel;
import com.canonnew.model.JobData;
import com.canonnew.model.JobTypeModel;
import com.canonnew.model.MachineTypeModel;
import com.canonnew.model.StateModel;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class AdminAddCustomer extends AppCompatActivity implements AdapterView.OnItemSelectedListener, View.OnClickListener {

    EditText name1, mobile1, mail1, address1, city11, complaint, reading;
    Spinner spinner, spinner1, spinner2, spinner3, spinner9;
    LinearLayout linear, linear3;
    Retrofit mclient;
    Api mAPIInterface;
    AreaModel area;
    StateModel state;
    Button btl;
    JobTypeModel job;
    String name, area1, state1, mobile, statecode, areacode, address, mail, city, ssreading, appointment = "false", appointment1 = "false", appointment2 = "false";
    String machine11 = "", brand = "", modeltype = "", seno = "", date2;
    //CheckBox addcustomer;
    /*String senumber,machine,customerid,brandname,machinemodel,machineapp;
    static CustomerList customerlist=new CustomerList();

*/


    String cstartdate = "", cenddate = "", ccontractdate = "", contypeid = "null", cschemeid = "", servicecount = "", detail = "", serviceentry = "", contractid = "null", schemeid = "";


    static GetModel serviceList = new GetModel();
    private static TextView modelname;

    CheckBox addcustomer, jobregister, contract;
    Spinner spinner4, spinner5;
    EditText serialnumber;
    MachineTypeModel machineTypeModel;
    BrandNameModel brandNameModel;
    GetModel getModel;
    // public static String pos,value,customer;
    String senumber, machine, customerid, brandname, machinemodel, machineapp, jobtype1 = "", locationtype = "", maincomplaint = "", date = "", des = "";
    // static CustomerList customerlist=new CustomerList();
    //public AddMachinesActivity.HardwareFragment1 p;
    static String[] HardwareName;
    TextView date1;
    String jobLocation, jobtypee, complaint1, description;
    static String[] Servicename;
    static String[] ServiceCode;
    public AdminAddCustomer.ServiceFragment s;
    public FragmentManager fm;
    public static String Servicevalue;
    ImageView plus, plus1;

    private static final int REQUEST_CODE = 21;

    String zone = "", state11 = "",branchid="";

    LinearLayout linear4;
    TextView startdate, enddate, contractdate;
    Spinner cttype, ctscheme;
    ContractTypeModel contracttype;
    ContractSchemeModel scheme;
    EditText serviccount, servicmonth, details;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_add_customer);

         branchid = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

        linear4 = findViewById(R.id.linear4);
        startdate = findViewById(R.id.startdate);
        enddate = findViewById(R.id.enddate);
        contractdate = findViewById(R.id.contractdate);
        reading = findViewById(R.id.sreading);

        plus = findViewById(R.id.plus);
        plus1 = findViewById(R.id.plus11);

        linear = findViewById(R.id.linear2);
        linear3 = findViewById(R.id.linear3);
        name1 = findViewById(R.id.name1);
        mobile1 = findViewById(R.id.mobile1);
        date1 = findViewById(R.id.date1);
        mail1 = findViewById(R.id.mail1);
        address1 = findViewById(R.id.address1);
        complaint = findViewById(R.id.complaint);
        city11 = findViewById(R.id.city1);
        btl = findViewById(R.id.addcustomer);
        btl.setOnClickListener(this);


        modelname = findViewById(R.id.modelname);
        modelname.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fm = getSupportFragmentManager();
                s = new ServiceFragment();
                s.show(getSupportFragmentManager(), "Best Players");

            }
        });


        plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                zone = "Zoneadd";

                Intent intent = new Intent(AdminAddCustomer.this, AddZoneAreaActivity.class);
                intent.putExtra("Zone_1", zone);
                startActivityForResult(intent, REQUEST_CODE);
            }
        });


        plus1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                zone = "Stateadd";


                Intent intent1 = new Intent(AdminAddCustomer.this, AddZoneAreaActivity.class);
                intent1.putExtra("Zone_1", zone);
                startActivityForResult(intent1, REQUEST_CODE);
            }
        });


        final Calendar myCalendar = Calendar.getInstance();


        spinner = (Spinner) findViewById(R.id.spinner2);
        spinner.setOnItemSelectedListener(this);
        spinner1 = (Spinner) findViewById(R.id.spinner3);
        spinner1.setOnItemSelectedListener(this);

        jobregister = (CheckBox) findViewById(R.id.jobregister);
        addcustomer = (CheckBox) findViewById(R.id.addcustomermachine);
        serialnumber = (EditText) findViewById(R.id.snumber);

        contract = (CheckBox) findViewById(R.id.contract);
        cttype = (Spinner) findViewById(R.id.ctype);
        cttype.setOnItemSelectedListener(this);
        ctscheme = (Spinner) findViewById(R.id.cscheme);
        ctscheme.setOnItemSelectedListener(this);

        serviccount = findViewById(R.id.servicecount);
        servicmonth = findViewById(R.id.servicemonth);

        details = findViewById(R.id.detailscontract);


        spinner5 = (Spinner) findViewById(R.id.spinner5);
        spinner5.setOnItemSelectedListener(this);
        //spinner6 = (Spinner) findViewById(R.id.spinner6);
        // spinner6.setOnItemSelectedListener(this);
        spinner4 = (Spinner) findViewById(R.id.spinner4);
        spinner4.setOnItemSelectedListener(this);
        spinner2 = (Spinner) findViewById(R.id.spinner7);
        spinner2.setOnItemSelectedListener(this);
        spinner3 = (Spinner) findViewById(R.id.spinner8);
        spinner3.setOnItemSelectedListener(this);
        spinner9 = (Spinner) findViewById(R.id.spinner9);
        spinner9.setOnItemSelectedListener(this);
        Calendar c = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy");
        date2 = simpleDateFormat.format(c.getTime());


        getList();
        driverlist();
        getList1();
        getList2();
        getList3();
        //getList4();
        getLocation();
        getList5();
        getList6();
        getList7();
        getJobData();


        addcustomer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean checked = ((CheckBox) v).isChecked();
                // Check which checkbox was clicked
                if (checked) {
                    linear.setVisibility(View.VISIBLE);
                    appointment = "true";
                    contypeid = "null";
                    contractid = "null";
                    btl.setText("Update");

                    //Toast.makeText(getApplicationContext(),strCommittedTime,Toast.LENGTH_SHORT).show();


                } else {
                    linear.setVisibility(View.GONE);
                    appointment = "false";
                    contypeid = "null";
                    contractid = "null";
                    btl.setText("Add Customer");


                }
            }
        });
        jobregister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean checked = ((CheckBox) v).isChecked();
                // Check which checkbox was clicked
                if (checked) {
                    linear3.setVisibility(View.VISIBLE);
                    appointment1 = "true";
                    contypeid = "null";
                    contractid = "null";
                    btl.setText("Update");

                    //Toast.makeText(getApplicationContext(),strCommittedTime,Toast.LENGTH_SHORT).show();
                } else {
                    linear3.setVisibility(View.GONE);
                    contypeid = "null";
                    contractid = "null";
                    appointment1 = "false";
                    // btl.setText("Add Customer");
                }
            }
        });


        contract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean checked = ((CheckBox) v).isChecked();
                // Check which checkbox was clicked
                if (checked) {
                    linear4.setVisibility(View.VISIBLE);
                    appointment2 = "true";

                    btl.setText("Update");

                    //Toast.makeText(getApplicationContext(),strCommittedTime,Toast.LENGTH_SHORT).show();
                } else {
                    linear4.setVisibility(View.GONE);
                    appointment2 = "false";
                    contypeid = "null";
                    contractid = "null";
                    // btl.setText("Add Customer");
                }
            }
        });


        DatePickerDialog.OnDateSetListener date = new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                // TODO Auto-generated method stub
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "dd-MMM-yyyy"; //In which you need put here
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.UK);


                date1.setText(sdf.format(myCalendar.getTime()));
                date2 = date1.getText().toString();
            }

        };


        DatePickerDialog.OnDateSetListener startdate1 = new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                // TODO Auto-generated method stub
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "dd-MMM-yyyy"; //In which you need put here
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.UK);

                String hi = servicmonth.getText().toString();
                String hi1 = serviccount.getText().toString();

                Calendar myCalendar1 = Calendar.getInstance();
                myCalendar1.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                myCalendar1.add(Calendar.MONTH, Integer.parseInt(hi) * Integer.parseInt(hi1));
                myCalendar1.add(Calendar.DATE, -1);


                startdate.setText(sdf.format(myCalendar.getTime()));
                cstartdate = startdate.getText().toString();
                // startdate.setText(ccontractdate);

                // myCalendar1.add(Calendar.DAY_OF_MONTH,dayOfMonth);


                // ccontractdate = startdate.getText().toString();
                // cenddate = enddate.getText().toString();

                //cstartdate=startdate.getText().toString();


                detail = details.getText().toString();
                serviceentry = servicmonth.getText().toString();
                servicecount = serviccount.getText().toString();
                enddate.setText(sdf.format(myCalendar1.getTime()));
                cenddate = enddate.getText().toString();


                // startdate.setText(sdf.format(myCalendar.getTime()));
                // cstartdate=startdate.getText().toString();

                //  cstartdate = startdate.getText().toString();


                /*startdate.setText(sdf.format(myCalendar.getTime()));
                cstartdate = startdate.getText().toString();
                enddate.setText(sdf.format(myCalendar.getTime()));
                cenddate = enddate.getText().toString();
                contractdate.setText(sdf.format(myCalendar.getTime()));
                ccontractdate = contractdate.getText().toString();*/


            }

        };


        DatePickerDialog.OnDateSetListener enddate1 = new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                // TODO Auto-generated method stub
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "dd-MMM-yyyy"; //In which you need put here
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.UK);

               /* enddate.setText(sdf.format(myCalendar.getTime()));
                cenddate = enddate.getText().toString();*/


                /*startdate.setText(sdf.format(myCalendar.getTime()));
                cstartdate = startdate.getText().toString();
                enddate.setText(sdf.format(myCalendar.getTime()));
                cenddate = enddate.getText().toString();
                contractdate.setText(sdf.format(myCalendar.getTime()));
                ccontractdate = contractdate.getText().toString();*/


            }

        };


        DatePickerDialog.OnDateSetListener contractdate1 = new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                // TODO Auto-generated method stub
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                String myFormat = "dd-MMM-yyyy"; //In which you need put here
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.UK);


                contractdate.setText(sdf.format(myCalendar.getTime()));
                ccontractdate = contractdate.getText().toString();

/*                String hi=servicmonth.getText().toString();
                String hi1=serviccount.getText().toString();

                Calendar myCalendar1=Calendar.getInstance();
                myCalendar1.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                myCalendar1.add(Calendar.MONTH, Integer.parseInt(hi)*Integer.parseInt(hi1));
                myCalendar1.add(Calendar.DATE, -1);


                contractdate.setText(sdf.format(myCalendar.getTime()));
                ccontractdate = contractdate.getText().toString();
              // startdate.setText(ccontractdate);

                // myCalendar1.add(Calendar.DAY_OF_MONTH,dayOfMonth);


                // ccontractdate = startdate.getText().toString();
                // cenddate = enddate.getText().toString();

                cstartdate=startdate.getText().toString();



                detail=details.getText().toString();
                serviceentry=servicmonth.getText().toString();
                servicecount=serviccount.getText().toString();
                enddate.setText(sdf.format(myCalendar1.getTime()));
                cenddate=enddate.getText().toString();*/


                /*startdate.setText(sdf.format(myCalendar.getTime()));
                cstartdate = startdate.getText().toString();
                enddate.setText(sdf.format(myCalendar.getTime()));
                cenddate = enddate.getText().toString();
                contractdate.setText(sdf.format(myCalendar.getTime()));
                ccontractdate = contractdate.getText().toString();*/


            }

        };


        date1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(AdminAddCustomer.this, date, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });

        startdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(AdminAddCustomer.this, startdate1, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });


        contractdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(AdminAddCustomer.this, contractdate1, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });


    }


    public void driverlist() {
        // showLoadingDialog(AdminAddCustomer.this);
        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
        String branchid = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

        mAPIInterface.branchmodel("GetModels", id,branchid).enqueue(new Callback<GetModel>() {
            @Override
            public void onResponse(Call<GetModel> call, Response<GetModel> response) {
                // Toast.makeText(getContext(),response.body().getDrivers().get(0).getUsername().toString(),Toast.LENGTH_SHORT).show();
                hideLoading();
                try {
                    hideLoading();
                    if (response.body() != null) {
                        serviceList = response.body();
                        if (serviceList.getModels() != null && serviceList.getModels().size() > 0) {
                            Servicename = new String[serviceList.getModels().size()];
                            ServiceCode = new String[serviceList.getModels().size()];


                            for (int i = 0; i < serviceList.getModels().size(); i++) {
                                Servicename[i] = serviceList.getModels().get(i).getDescription();
                                // ServiceCode[i] = serviceList.getModels().get(i).getDescription();
                                //Toast.makeText(getContext(),response.body().getDrivers().get(0).getUsername().toString(),Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                } catch (Exception e) {
                    hideLoading();
                    e.printStackTrace();
                }

            }

            @Override
            public void onFailure(Call<GetModel> call, Throwable t) {
                hideLoading();
                Toast.makeText(getApplicationContext(), Html.fromHtml("<font color='#e3f2fd' ><b>" + "Could Not Able To Login. Try Again! " + "</b></font>"), Toast.LENGTH_LONG).show();

            }
        });

    }

    public static class ServiceFragment extends DialogFragment {

        Button btn;
        ListView lv;
        SearchView sv;
        ArrayAdapter<String> adapter;
        ArrayAdapter<String> adapter1;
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
                adapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_list_item_1, Servicename);
                // adapter1 = new ArrayAdapter<String>(getContext(), android.R.layout.simple_list_item_1,ServiceCode);

                lv.setAdapter(adapter);
            } catch (Exception e) {
                e.printStackTrace();
            }

            lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapter, View v, int position, long arg3) {
                    Servicevalue = (String) adapter.getItemAtPosition(position);
                    modelname.setText(Servicevalue);
                    dismiss();

                }
            });


            //SEARCH
            sv.setQueryHint("Select Model Name..");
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
                    // adapter1.getFilter().filter(txt);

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
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 21) {
            try {
                if (resultCode == Activity.RESULT_OK) {

                    getList1();
                    getList();

                }
                if (resultCode == Activity.RESULT_CANCELED) {
                    Toast.makeText(getApplicationContext(), "cancelled", Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }


    }


    private void getList() {

        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
        String branchid = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

        mAPIInterface.getbranchArea("GetAreas", id,branchid).enqueue(new Callback<AreaModel>() {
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

        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
        String branchid = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

        mAPIInterface.getbranchState("GetStates", id,branchid).enqueue(new Callback<StateModel>() {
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


    private void getList3() {

        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
        String branchid = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

        mAPIInterface.branchbrandname("GetBrandNames", id,branchid).enqueue(new Callback<BrandNameModel>() {
            @Override
            public void onResponse(Call<BrandNameModel> call, Response<BrandNameModel> response) {
                //  hideLoading();

                if (response != null && response.body() != null) {
                    //   hideLoading();

                    brandNameModel = response.body();
                    loadSpinner4();
                }

            }

            @Override
            public void onFailure(Call<BrandNameModel> call, Throwable t) {
                // hideLoading();

            }
        });
    }

    private void getList2() {

        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
        String branchid = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyisFirstbranchid);

        mAPIInterface.branchmachinetype("GetMacineTypes", id,branchid).enqueue(new Callback<MachineTypeModel>() {
            @Override
            public void onResponse(Call<MachineTypeModel> call, Response<MachineTypeModel> response) {
                //  hideLoading();

                if (response != null && response.body() != null) {
                    //   hideLoading();

                    machineTypeModel = response.body();
                    loadSpinner3();
                }

            }

            @Override
            public void onFailure(Call<MachineTypeModel> call, Throwable t) {
                // hideLoading();

            }
        });
    }

   /* private void getList4() {

        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        mAPIInterface.model("GetModels").enqueue(new Callback<GetModel>() {
            @Override
            public void onResponse(Call<GetModel> call, Response<GetModel> response) {
                //  hideLoading();

                if (response != null && response.body() != null) {
                    //   hideLoading();

                    getModel = response.body();
                    loadSpinner5();
                }

            }

            @Override
            public void onFailure(Call<GetModel> call, Throwable t) {
                // hideLoading();

            }
        });
    }*/

    public void getLocation() {
        List<String> status = new ArrayList<String>();
        status.add("FieldJob");
        generateSpinner(status, spinner3);
    }

    private void
    getJobData() {
        try {
            showLoadingDialog(this);
            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<JobData> call = api.getbranchJobData(id,branchid);
            call.enqueue(new Callback<JobData>() {
                @Override
                public void onResponse(Call<JobData> call, Response<JobData> response) {
                    hideLoading();
                    try {
                        if (response != null) {
                            JobData jobData = response.body();
                            loadJobDatas(jobData);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    hideLoading();
                }

                @Override
                public void onFailure(Call<JobData> call, Throwable t) {
                    hideLoading();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadJobDatas(JobData jobData) {
        try {
            if (jobData != null) {
                if (jobData.getParts() != null) {
                    String[] items = new String[jobData.getParts().size()];
                    for (int i = 0; i < jobData.getParts().size(); i++) {
                        items[i] = jobData.getParts().get(i).getDescription();
                    }
                    generateSpinner1(items, spinner9);
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getList5() {
//String id="1085";
        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        mAPIInterface.getbranchJob("GetJobTypes", id,branchid).enqueue(new Callback<JobTypeModel>() {
            @Override
            public void onResponse(Call<JobTypeModel> call, Response<JobTypeModel> response) {
                //  hideLoading();

                if (response != null && response.body() != null) {
                    //   hideLoading();

                    job = response.body();
                    loadSpinner7();
                }

            }

            @Override
            public void onFailure(Call<JobTypeModel> call, Throwable t) {
                // hideLoading();

            }
        });
    }

    private void loadSpinner7() {

        if (job.getList() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();
            items.add("");
            for (int i = 0; i < job.getList().size(); i++) {
                items.add(job.getList().get(i).getJobType());
            }
            generateSpinner(items, spinner2);
        }

    }


    private void loadSpinner3() {

        if (machineTypeModel.getMacineTypeList() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();
            items.add("");
            for (int i = 0; i < machineTypeModel.getMacineTypeList().size(); i++) {
                items.add(machineTypeModel.getMacineTypeList().get(i).getMacDescription());
            }
            generateSpinner(items, spinner4);
        }

    }

    private void loadSpinner4() {

        if (brandNameModel.getBrandNames() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();
            items.add("");
            for (int i = 0; i < brandNameModel.getBrandNames().size(); i++) {
                items.add(brandNameModel.getBrandNames().get(i).getDescription());
            }
            generateSpinner(items, spinner5);
        }

    }









   /* private void loadSpinner5() {

        if (getModel.getModels() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();
            items.add("");
            for (int i = 0; i < getModel.getModels().size(); i++) {
                items.add(getModel.getModels().get(i).getDescription());
            }
            generateSpinner(items, spinner6);
        }

    }*/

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


    private void loadSpinner5() {

        if (contracttype.getContractTypes() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();

            for (int i = 0; i < contracttype.getContractTypes().size(); i++) {
                items.add(contracttype.getContractTypes().get(i).getConType());
            }
            generateSpinner(items, cttype);
        }

    }

    private void getList6() {
//String id="1085";
        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        mAPIInterface.getbranchcontracttype("GetContractTypes", id,branchid).enqueue(new Callback<ContractTypeModel>() {
            @Override
            public void onResponse(Call<ContractTypeModel> call, Response<ContractTypeModel> response) {
                //  hideLoading();

                if (response != null && response.body() != null) {
                    //   hideLoading();

                    contracttype = response.body();
                    loadSpinner5();
                }

            }

            @Override
            public void onFailure(Call<ContractTypeModel> call, Throwable t) {
                // hideLoading();

            }
        });
    }

    private void loadSpinner6() {

        if (scheme.getContractSchemes() != null) {
            // String[] items = new String[expense.getUnderLedgers().size()];
            List<String> items = new ArrayList<String>();

            for (int i = 0; i < scheme.getContractSchemes().size(); i++) {
                items.add(scheme.getContractSchemes().get(i).getConScheme());
            }
            generateSpinner(items, ctscheme);
        }

    }

    private void getList7() {
//String id="1085";
        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        mAPIInterface.getbranchscheme("GetContractSchemes", id,branchid).enqueue(new Callback<ContractSchemeModel>() {
            @Override
            public void onResponse(Call<ContractSchemeModel> call, Response<ContractSchemeModel> response) {
                //  hideLoading();

                if (response != null && response.body() != null) {
                    //   hideLoading();

                    scheme = response.body();
                    loadSpinner6();
                }

            }

            @Override
            public void onFailure(Call<ContractSchemeModel> call, Throwable t) {
                // hideLoading();

            }
        });
    }


    private void generateSpinner(List<String> items, Spinner spinner) {
        if (getApplicationContext() != null) {
            ArrayAdapter aa = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_item, items);
            aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinner.setAdapter(aa);
        }
    }

    private void generateSpinner1(String[] items, Spinner spinner) {
        ArrayAdapter aa = new ArrayAdapter(this, android.R.layout.simple_spinner_item, items);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        try {
            spinner.setAdapter(aa);
        } catch (Exception e) {
            e.printStackTrace();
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
            case R.id.addcustomer:


                if (appointment.equalsIgnoreCase("false") && appointment2.equalsIgnoreCase("false")) {
                    update();
                }
                if (appointment.equalsIgnoreCase("true") && appointment2.equalsIgnoreCase("false")) {
                    update1();

                }
              /*  if(appointment.equalsIgnoreCase("true")&&appointment2.equalsIgnoreCase("false")){
                    update2();
                }*/


                if (appointment.equalsIgnoreCase("true") && appointment2.equalsIgnoreCase("true")) {
                    update3();
                }






             /*   if(appointment.equalsIgnoreCase("false")&&appointment2.equalsIgnoreCase("false")){
                    Toast.makeText(getApplicationContext(),"Enter Machine Details And Contract Details",Toast.LENGTH_SHORT).show();
                }
                if(appointment.equalsIgnoreCase("true")&&appointment2.equalsIgnoreCase("true")){
                    // Toast.makeText(getApplicationContext(),"Enter Machine Details And Contract Details",Toast.LENGTH_SHORT).show();
                    update4();
                }

                if(appointment.equalsIgnoreCase("false")&&appointment2.equalsIgnoreCase("true")){
                    Toast.makeText(getApplicationContext(),"Enter Machine Details And Job Register",Toast.LENGTH_SHORT).show();
                    //update4();
                }*/

                if (appointment.equalsIgnoreCase("false") && appointment2.equalsIgnoreCase("true")) {
                    Toast.makeText(getApplicationContext(), "Enter Machine Details ", Toast.LENGTH_SHORT).show();
                    //update4();
                }



               /* if(appointment.equalsIgnoreCase("false")&&appointment1.equalsIgnoreCase("false")){
                    update();
                }
                if(appointment.equalsIgnoreCase("true")&&appointment1.equalsIgnoreCase("false")){
                    update1();

                }
                if(appointment.equalsIgnoreCase("true")&&appointment1.equalsIgnoreCase("true")){
                    update2();
                }
                if(appointment.equalsIgnoreCase("false")&&appointment1.equalsIgnoreCase("true")){
                    Toast.makeText(getApplicationContext(),"Enter Machine Details",Toast.LENGTH_SHORT).show();
                }*/
        }

    }


    public boolean thirdvalidate() {

        boolean valid = true;

        name = name1.getText().toString();
        mobile = mobile1.getText().toString();
        address = address1.getText().toString();
        mail = mail1.getText().toString();
        city = city11.getText().toString();
        area1 = spinner.getSelectedItem().toString();
        state1 = spinner1.getSelectedItem().toString();


        ssreading = reading.getText().toString();


        jobLocation = spinner3.getSelectedItem().toString();
        jobtypee = spinner2.getSelectedItem().toString();
        complaint1 = spinner9.getSelectedItem().toString();

        machineapp = spinner4.getSelectedItem().toString();
        brandname = spinner5.getSelectedItem().toString();
        machinemodel = modelname.getText().toString();

        senumber = serialnumber.getText().toString().trim();
        //customerid=pos;
        TextView errorText = (TextView) spinner.getSelectedView();
        TextView errorText1 = (TextView) spinner1.getSelectedView();
        TextView errorText4 = (TextView) spinner4.getSelectedView();
        TextView errorText5 = (TextView) spinner5.getSelectedView();
        //TextView errorText6 = (TextView)spinner6.getSelectedView();

        TextView errorText7 = (TextView) spinner2.getSelectedView();
        TextView errorText8 = (TextView) spinner3.getSelectedView();
        //TextView errorText9 = (TextView)spinner9.getSelectedView();


        if (name.isEmpty()) {
            name1.setError("Enter customername");
            valid = false;
        } else {
            name1.setError(null);
        }
        if (mobile.isEmpty()) {
            mobile1.setError("Enter Mobile Number");
            valid = false;
        } else {
            mobile1.setError(null);
        }

        if (TextUtils.isEmpty(area1)) {
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select Area");
            valid = false;
        } else {
            errorText.setError(null);

        }

        if (TextUtils.isEmpty(state1)) {
            errorText1.setError("");
            errorText1.setTextColor(Color.RED);//just to highlight that this is an error
            errorText1.setText("Select State");
            valid = false;
        } else {
            errorText1.setError(null);

        }

        if (TextUtils.isEmpty(machineapp)) {
            errorText4.setError("");
            errorText4.setTextColor(Color.RED);//just to highlight that this is an error
            errorText4.setText("Select Value");
            valid = false;
        } else {
            errorText4.setError(null);

        }
        if (TextUtils.isEmpty(brandname)) {
            errorText5.setError("");
            errorText5.setTextColor(Color.RED);//just to highlight that this is an error
            errorText5.setText("Select Value");
            valid = false;
        } else {
            errorText5.setError(null);

        }
        if (TextUtils.isEmpty(machinemodel)) {
            modelname.setError("");
            modelname.setTextColor(Color.RED);//just to highlight that this is an error
            modelname.setText("Select Value");
            valid = false;
        } else {
            modelname.setError(null);

        }

        return valid;
    }

    public boolean Secondvalidate() {

        boolean valid = true;
        name = name1.getText().toString();
        mobile = mobile1.getText().toString();
        address = address1.getText().toString();
        mail = mail1.getText().toString();
        city = city11.getText().toString();


        ssreading = reading.getText().toString();

        area1 = spinner.getSelectedItem().toString();
        state1 = spinner1.getSelectedItem().toString();
        TextView errorText = (TextView) spinner.getSelectedView();
        TextView errorText1 = (TextView) spinner1.getSelectedView();
        if (name.isEmpty()) {
            name1.setError("Enter customername");
            valid = false;
        } else {
            name1.setError(null);
        }
        if (mobile.isEmpty()) {
            mobile1.setError("Enter Mobile Number");
            valid = false;
        } else {
            mobile1.setError(null);
        }
        if (TextUtils.isEmpty(area1)) {
            errorText.setError("");
            errorText.setTextColor(Color.RED);//just to highlight that this is an error
            errorText.setText("Select area");
            valid = false;
        } else {
            errorText.setError(null);

        }

        if (TextUtils.isEmpty(state1)) {
            errorText1.setError("");
            errorText1.setTextColor(Color.RED);//just to highlight that this is an error
            errorText1.setText("Select state");
            valid = false;
        } else {
            errorText1.setError(null);

        }
        return valid;
    }

    public boolean Fourthvalidate() {

        boolean valid = true;
        mail = mail1.getText().toString();
        city = city11.getText().toString();
        jobLocation = spinner3.getSelectedItem().toString();
        jobtypee = spinner2.getSelectedItem().toString();
        complaint1 = spinner9.getSelectedItem().toString();
        description = complaint.getText().toString();

        TextView errorText10 = (TextView) spinner2.getSelectedView();
        TextView errorText11 = (TextView) spinner3.getSelectedView();
        TextView errorText9 = (TextView) spinner9.getSelectedView();

        if (TextUtils.isEmpty(jobLocation)) {
            errorText11.setError("");
            errorText11.setTextColor(Color.RED);//just to highlight that this is an error
            errorText11.setText("Select Location");
            valid = false;
        } else {
            errorText11.setError(null);

        }


        if (TextUtils.isEmpty(jobtypee)) {
            errorText10.setError("");
            errorText10.setTextColor(Color.RED);//just to highlight that this is an error
            errorText10.setText("Select jobtype");
            valid = false;
        } else {
            errorText10.setError(null);

        }

        name = name1.getText().toString();
        mobile = mobile1.getText().toString();
        address = address1.getText().toString();


        ssreading = reading.getText().toString();


        //customerid=pos;
        TextView errorText = (TextView) spinner.getSelectedView();
        TextView errorText1 = (TextView) spinner1.getSelectedView();
        TextView errorText4 = (TextView) spinner4.getSelectedView();
        TextView errorText5 = (TextView) spinner5.getSelectedView();
        //TextView errorText6 = (TextView)spinner6.getSelectedView();

        TextView errorText7 = (TextView) spinner2.getSelectedView();
        TextView errorText8 = (TextView) spinner3.getSelectedView();
        TextView errorText12 = (TextView) spinner9.getSelectedView();

        area1 = spinner.getSelectedItem().toString();
        state1 = spinner1.getSelectedItem().toString();

        jobLocation = spinner3.getSelectedItem().toString();
        jobtypee = spinner2.getSelectedItem().toString();
        complaint1 = spinner9.getSelectedItem().toString();

        machineapp = spinner4.getSelectedItem().toString();
        brandname = spinner5.getSelectedItem().toString();
        machinemodel = modelname.getText().toString();

        senumber = serialnumber.getText().toString().trim();

        if (name.isEmpty()) {
            name1.setError("Enter customername");
            valid = false;
        } else {
            name1.setError(null);
        }
        if (mobile.isEmpty()) {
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
        } else {
            errorText.setError(null);

        }

        if (TextUtils.isEmpty(state1)) {
            errorText1.setError("");
            errorText1.setTextColor(Color.RED);//just to highlight that this is an error
            errorText1.setText("Select Value");
            valid = false;
        } else {
            errorText1.setError(null);

        }

      /*  if (TextUtils.isEmpty(jobLocation)) {
            errorText8.setError("");
            errorText8.setTextColor(Color.RED);//just to highlight that this is an error
            errorText8.setText("Select Location");
            valid = false;
        }
        else {
            errorText8.setError(null);

        }


        if (TextUtils.isEmpty(jobtypee)) {
            errorText7.setError("");
            errorText7.setTextColor(Color.RED);//just to highlight that this is an error
            errorText7.setText("Select jobtype");
            valid = false;
        }
        else {
            errorText7.setError(null);

        }*/


        if (TextUtils.isEmpty(machineapp)) {
            errorText4.setError("");
            errorText4.setTextColor(Color.RED);//just to highlight that this is an error
            errorText4.setText("Select Value");
            valid = false;
        } else {
            errorText4.setError(null);

        }

        if (TextUtils.isEmpty(brandname)) {
            errorText5.setError("");
            errorText5.setTextColor(Color.RED);//just to highlight that this is an error
            errorText5.setText("Select Value");
            valid = false;
        } else {
            errorText5.setError(null);

        }
        if (TextUtils.isEmpty(machinemodel)) {
            modelname.setError("");
            modelname.setTextColor(Color.RED);//just to highlight that this is an error
            modelname.setText("Select Value");
            valid = false;
        } else {
            modelname.setError(null);

        }


        return valid;
    }

    public boolean Fifthvalidate() {

        boolean valid = true;
        mail = mail1.getText().toString();
        city = city11.getText().toString();
        contypeid = cttype.getSelectedItem().toString();
        cschemeid = ctscheme.getSelectedItem().toString();
        // complaint1=spinner9.getSelectedItem().toString();
        detail = details.getText().toString();
        description = complaint.getText().toString();

        cstartdate = startdate.getText().toString();


        ssreading = reading.getText().toString();


        TextView errorText12 = (TextView) cttype.getSelectedView();
        TextView errorText13 = (TextView) ctscheme.getSelectedView();
        TextView errorText9 = (TextView) spinner9.getSelectedView();


        if (TextUtils.isEmpty(contypeid)) {
            errorText12.setError("");
            errorText12.setTextColor(Color.RED);//just to highlight that this is an error
            errorText12.setText("Select Type");
            valid = false;
        } else {
            errorText12.setError(null);

        }


        if (TextUtils.isEmpty(cschemeid)) {
            errorText13.setError("");
            errorText13.setTextColor(Color.RED);//just to highlight that this is an error
            errorText13.setText("Select Scheme");
            valid = false;
        } else {
            errorText13.setError(null);

        }

        name = name1.getText().toString();
        mobile = mobile1.getText().toString();
        address = address1.getText().toString();
        //customerid=pos;
        TextView errorText = (TextView) spinner.getSelectedView();
        TextView errorText1 = (TextView) spinner1.getSelectedView();
        TextView errorText4 = (TextView) spinner4.getSelectedView();
        TextView errorText5 = (TextView) spinner5.getSelectedView();
        //TextView errorText6 = (TextView)spinner6.getSelectedView();

        TextView errorText7 = (TextView) spinner2.getSelectedView();
        TextView errorText8 = (TextView) spinner3.getSelectedView();
        //TextView errorText12 = (TextView)spinner9.getSelectedView();

        area1 = spinner.getSelectedItem().toString();
        state1 = spinner1.getSelectedItem().toString();

        jobLocation = spinner3.getSelectedItem().toString();
        jobtypee = spinner2.getSelectedItem().toString();
        complaint1 = spinner9.getSelectedItem().toString();

        machineapp = spinner4.getSelectedItem().toString();
        brandname = spinner5.getSelectedItem().toString();
        machinemodel = modelname.getText().toString();


        senumber = serialnumber.getText().toString().trim();


        detail = details.getText().toString();
        serviceentry = servicmonth.getText().toString();
        servicecount = serviccount.getText().toString();


        if (detail.isEmpty()) {
            details.setError("Enter Details");
            valid = false;
        } else {
            details.setError(null);
        }

        if (serviceentry.isEmpty()) {
            servicmonth.setError("Enter Month");
            valid = false;
        } else {
            servicmonth.setError(null);
        }


        if (servicecount.isEmpty()) {
            serviccount.setError("Enter Count");
            valid = false;
        } else {
            serviccount.setError(null);
        }


        if (name.isEmpty()) {
            name1.setError("Enter customername");
            valid = false;
        } else {
            name1.setError(null);
        }
        if (mobile.isEmpty()) {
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
        } else {
            errorText.setError(null);

        }

        if (TextUtils.isEmpty(state1)) {
            errorText1.setError("");
            errorText1.setTextColor(Color.RED);//just to highlight that this is an error
            errorText1.setText("Select Value");
            valid = false;
        } else {
            errorText1.setError(null);

        }
/*
        if (TextUtils.isEmpty(jobLocation)) {
            errorText8.setError("");
            errorText8.setTextColor(Color.RED);//just to highlight that this is an error
            errorText8.setText("Select Location");
            valid = false;
        }
        else {
            errorText8.setError(null);

        }


        if (TextUtils.isEmpty(jobtypee)) {
            errorText7.setError("");
            errorText7.setTextColor(Color.RED);//just to highlight that this is an error
            errorText7.setText("Select jobtype");
            valid = false;
        }
        else {
            errorText7.setError(null);

        }*/


        if (TextUtils.isEmpty(machineapp)) {
            errorText4.setError("");
            errorText4.setTextColor(Color.RED);//just to highlight that this is an error
            errorText4.setText("Select Value");
            valid = false;
        } else {
            errorText4.setError(null);

        }

        if (TextUtils.isEmpty(brandname)) {
            errorText5.setError("");
            errorText5.setTextColor(Color.RED);//just to highlight that this is an error
            errorText5.setText("Select Value");
            valid = false;
        } else {
            errorText5.setError(null);

        }
        if (TextUtils.isEmpty(machinemodel)) {
            modelname.setError("");
            modelname.setTextColor(Color.RED);//just to highlight that this is an error
            modelname.setText("Select Value");
            valid = false;
        } else {
            modelname.setError(null);

        }


        return valid;
    }

    public boolean Fourthvalidate1() {

        boolean valid = true;
        mail = mail1.getText().toString();
        city = city11.getText().toString();
        contypeid = cttype.getSelectedItem().toString();
        cschemeid = ctscheme.getSelectedItem().toString();
        cstartdate = startdate.getText().toString();
        //jobLocation=spinner3.getSelectedItem().toString();
        // jobtypee=spinner2.getSelectedItem().toString();
        //complaint1=spinner9.getSelectedItem().toString();
        //description=complaint.getText().toString();

        TextView errorText10 = (TextView) spinner2.getSelectedView();
        TextView errorText11 = (TextView) spinner3.getSelectedView();
        TextView errorText9 = (TextView) spinner9.getSelectedView();


        name = name1.getText().toString();
        mobile = mobile1.getText().toString();
        address = address1.getText().toString();
        //customerid=pos;
        TextView errorText = (TextView) spinner.getSelectedView();
        TextView errorText1 = (TextView) spinner1.getSelectedView();
        TextView errorText4 = (TextView) spinner4.getSelectedView();
        TextView errorText5 = (TextView) spinner5.getSelectedView();
        //TextView errorText6 = (TextView)spinner6.getSelectedView();

        TextView errorText7 = (TextView) spinner2.getSelectedView();
        TextView errorText8 = (TextView) cttype.getSelectedView();
        TextView errorText12 = (TextView) spinner9.getSelectedView();

        area1 = spinner.getSelectedItem().toString();
        state1 = spinner1.getSelectedItem().toString();


        TextView errorText13 = (TextView) ctscheme.getSelectedView();

        machineapp = spinner4.getSelectedItem().toString();
        brandname = spinner5.getSelectedItem().toString();
        machinemodel = modelname.getText().toString();

        senumber = serialnumber.getText().toString().trim();

        if (TextUtils.isEmpty(contypeid)) {
            errorText8.setError("");
            errorText8.setTextColor(Color.RED);//just to highlight that this is an error
            errorText8.setText("Select Type");
            valid = false;
        } else {
            errorText8.setError(null);

        }


        if (TextUtils.isEmpty(cschemeid)) {
            errorText13.setError("");
            errorText13.setTextColor(Color.RED);//just to highlight that this is an error
            errorText13.setText("Select Scheme");
            valid = false;
        } else {
            errorText13.setError(null);

        }

        if (name.isEmpty()) {
            name1.setError("Enter customername");
            valid = false;
        } else {
            name1.setError(null);
        }
        if (mobile.isEmpty()) {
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
        } else {
            errorText.setError(null);

        }

        if (TextUtils.isEmpty(state1)) {
            errorText1.setError("");
            errorText1.setTextColor(Color.RED);//just to highlight that this is an error
            errorText1.setText("Select Value");
            valid = false;
        } else {
            errorText1.setError(null);

        }


        if (TextUtils.isEmpty(machineapp)) {
            errorText4.setError("");
            errorText4.setTextColor(Color.RED);//just to highlight that this is an error
            errorText4.setText("Select Value");
            valid = false;
        } else {
            errorText4.setError(null);

        }

        if (TextUtils.isEmpty(brandname)) {
            errorText5.setError("");
            errorText5.setTextColor(Color.RED);//just to highlight that this is an error
            errorText5.setText("Select Value");
            valid = false;
        } else {
            errorText5.setError(null);

        }
        if (TextUtils.isEmpty(machinemodel)) {
            modelname.setError("");
            modelname.setTextColor(Color.RED);//just to highlight that this is an error
            modelname.setText("Select Value");
            valid = false;
        } else {
            modelname.setError(null);

        }


        return valid;
    }

    private void update() {


        if (!Secondvalidate()) {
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
            showLoadingDialog(this);

            mAPIInterface = mclient.create(Api.class);
            String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mAPIInterface.branchaddcustomers("AddCustomer", name, areacode, statecode, mobile, address, mail, city, machine11, brand, modeltype, seno, jobtype1, locationtype, maincomplaint, date, des, ssreading,
                    ccontractdate,
                    cstartdate, cenddate, contractid, schemeid, servicecount, serviceentry, detail, id,branchid).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                    try {
                        hideLoading();
                        hideLoading();

                        Toast.makeText(getApplicationContext(), "Updated", Toast.LENGTH_SHORT).show();
                        setResult(Activity.RESULT_OK);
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
    }

    private void update2() {
        showLoadingDialog(this);

        if (!Fourthvalidate()) {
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
            for (int i = 0; i < machineTypeModel.getMacineTypeList().size(); i++) {

                if (machineapp.equals(machineTypeModel.getMacineTypeList().get(i).getMacDescription())) {
                    machine = machineTypeModel.getMacineTypeList().get(i).getMacTypeId().toString();
                }
            }

            mAPIInterface = mclient.create(Api.class);
            String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mAPIInterface.addcustomers("AddCustomer", name, areacode, statecode, mobile, address, mail, city, machine, brandname, machinemodel, senumber, jobtypee, jobLocation, complaint1, date2, description, ssreading,
                    ccontractdate,
                    cstartdate, cenddate, contractid, schemeid, servicecount, serviceentry, detail, id).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                    try {
                        hideLoading();


                        Toast.makeText(getApplicationContext(), "Updated", Toast.LENGTH_SHORT).show();
                        setResult(Activity.RESULT_OK);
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
                    Toast.makeText(getApplicationContext(), "Please try again", Toast.LENGTH_SHORT).show();
                }
            });
        }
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


            for (int i = 0; i < machineTypeModel.getMacineTypeList().size(); i++) {

                if (machineapp.equals(machineTypeModel.getMacineTypeList().get(i).getMacDescription())) {
                    machine = machineTypeModel.getMacineTypeList().get(i).getMacTypeId().toString();
                }
            }
            // Toast.makeText(getApplicationContext(),machine,Toast.LENGTH_SHORT).show();
            showLoadingDialog(this);
            mclient = Client.getClient();
            mAPIInterface = mclient.create(Api.class);
            String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mAPIInterface.branchaddcustomers("AddCustomer", name, areacode, statecode, mobile, address, mail, city, machine, brandname, machinemodel, senumber, jobtypee, locationtype, maincomplaint, date, des, ssreading, ccontractdate,
                    cstartdate, cenddate, contractid, schemeid, servicecount, serviceentry, detail, id,branchid).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                    try {
                        hideLoading();
                        Toast.makeText(getApplicationContext(), "Updated", Toast.LENGTH_SHORT).show();
                        setResult(Activity.RESULT_OK);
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
                    Toast.makeText(getApplicationContext(), "Please try again", Toast.LENGTH_SHORT).show();
                }
            });
        }

    }


    private void update3() {


        if (!Fifthvalidate()) {
            return;
        } else {
            showLoadingDialog(this);


            for (int i = 0; i < contracttype.getContractTypes().size(); i++) {

                if (contypeid.equals(contracttype.getContractTypes().get(i).getConType())) {
                    contractid = contracttype.getContractTypes().get(i).getConTypeId().toString();
                }
            }


            for (int i = 0; i < scheme.getContractSchemes().size(); i++) {

                if (cschemeid.equals(scheme.getContractSchemes().get(i).getConScheme())) {
                    schemeid = scheme.getContractSchemes().get(i).getConSchemeId().toString();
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
            for (int i = 0; i < machineTypeModel.getMacineTypeList().size(); i++) {

                if (machineapp.equals(machineTypeModel.getMacineTypeList().get(i).getMacDescription())) {
                    machine = machineTypeModel.getMacineTypeList().get(i).getMacTypeId().toString();
                }
            }

            mAPIInterface = mclient.create(Api.class);
            String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mAPIInterface.branchaddcustomers("AddCustomer", name, areacode, statecode, mobile, address, mail, city, machine, brandname, machinemodel, senumber, jobtypee, jobLocation, complaint1, date2, description, ssreading, ccontractdate,
                    cstartdate, cenddate, contractid, schemeid, servicecount, serviceentry, detail, id,branchid).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                    try {
                        hideLoading();
                        // Toast.makeText(AdminAddCustomer.this, cenddate, Toast.LENGTH_SHORT).show();


                        Toast.makeText(getApplicationContext(), "Updated", Toast.LENGTH_SHORT).show();
                        setResult(Activity.RESULT_OK);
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
                    Toast.makeText(getApplicationContext(), "Please try again", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private void update4() {


        if (!Fourthvalidate1()) {
            return;
        } else {
            showLoadingDialog(this);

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
            for (int i = 0; i < machineTypeModel.getMacineTypeList().size(); i++) {

                if (machineapp.equals(machineTypeModel.getMacineTypeList().get(i).getMacDescription())) {
                    machine = machineTypeModel.getMacineTypeList().get(i).getMacTypeId().toString();
                }
            }

            mAPIInterface = mclient.create(Api.class);
            String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            mAPIInterface.addcustomers("AddCustomer", name, areacode, statecode, mobile, address, mail, city, machine, brandname, machinemodel, senumber, jobtypee, jobLocation, complaint1, date2, description, ssreading, ccontractdate,
                    cstartdate, cenddate, contractid, schemeid, servicecount, serviceentry, detail, id).enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                    try {
                        hideLoading();


                        Toast.makeText(getApplicationContext(), "Updated", Toast.LENGTH_SHORT).show();
                        setResult(Activity.RESULT_OK);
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
                    Toast.makeText(getApplicationContext(), "Please try again", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }


}