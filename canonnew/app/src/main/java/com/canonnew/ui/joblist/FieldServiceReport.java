package com.canonnew.ui.joblist;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.app.TimePickerDialog;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Color;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import android.app.FragmentManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.RequiresApi;

import com.canonnew.LocationUpdatesService;
import com.canonnew.MainActivity;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Compressor;
import com.canonnew.helper.ImageMV;
import com.canonnew.helper.PreferenceKeys;
import com.google.android.material.textfield.TextInputEditText;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.cardview.widget.CardView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.canonnew.Map.Actiontaken;
import com.canonnew.Map.GetSignature;
import com.canonnew.R;
import com.canonnew.helper.Helper;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.model.DataList;
import com.canonnew.model.HardwareList;
import com.canonnew.model.NewInvoceList;
import com.canonnew.model.QuotationList;
import com.canonnew.model.Service;
import com.canonnew.ui.NewInvoiceAdapter;
import com.canonnew.ui.createjob.DatePickerFragment;
import com.canonnew.ui.joblist.adapter.ImageAdapter;
import com.canonnew.ui.joblist.adapter.QuotationAdapter;
import com.canonnew.ui.joblist.adapter.SimpleAdapter;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;
import static com.canonnew.ui.joblist.InvoiceActivity.selectionArray;
import static com.canonnew.ui.joblist.MapsActivity.MY_PERMISSIONS_REQUEST_LOCATION;

public  class FieldServiceReport extends AppCompatActivity implements View.OnClickListener,OnImageClickListener,AdapterView.OnItemSelectedListener {
    private  List<ImageMV> imagee = new ArrayList<>();
    private TextView CustomerDetails, txtobse, txtact, txtDGSET;
    private TextView EngineSerial,TypeOfService;
    private TextView EngineInfo;
    long i;
    private RadioGroup ServiceTypes;
    private TextView Description;
    private static TextView Observation;
    private EditText Operatinghrs, lir, hir, flr, lop, wt, lot, bv, sl, amp, vlt, freq, pf, kw, csitext, otherstext;
    private String lowidlerrpm, highidlerpm, fullloadrpm, lubeoilpressure, watertemp, lubeoiltemp, batteryvoltage, smokelevel, amperes, volts, frequency, powerfactor, kwt, others, csi = "none";
    private EditText et1, et2, et3, et4, et5, et6, et7, et8, et9, et10, et11, et12, et13, et14, et15, et16;
    private String st1, st2, st3, st4, st5, st6, st7, st8, st9, st10, st11, st12, st13, st14, st15, st16;
    private EditText ed1, ed2, ed3, ed4, ed5, ed6, ed7, ed8, ed9, ed10, ed11, ed12, ed13, ed14, ed15;
    private String sd1, sd2, sd3, sd4, sd5, sd6, sd7, sd8, sd9, sd10, sd11, sd12, sd13, sd14, sd15;
    private String cr1="0",cr2="0",cr3="0",cr4="0",cr5="0",cr6="0",mcm1="0",mcm2="0",mcm3="0",mcm4="0",act="0",mc="0";
    private EditText Techfeed, Editobse, Editact;
    private EditText Customerfeed;
    private static TextView Action;
    private static TextView Actioncode;
    private static TextView texServicecode;
    private RadioGroup Status;
    public String serviceType,machine111="Not Ok";
    private static String statusType, jobid, customerDetails, desc = "";
    private Button update, selecthardware;
    static HardwareList hardwareList = new HardwareList();
    static Service serviceList = new Service();
    static String[] HardwareName;
    String[] HardwareCode;
    static String[] Servicename;
    String[] ServiceCode;
    private String servicetype = "Warranty";
    private String statustype = "",rl="";
    public FragmentManager fm;
    Switch machinestatus1;
  //  public HardwareFragment p;
    //public ServiceFragment s;
    public static String value;
    public static String Spareparts;
    public static String Servicenm;
    public static String Servicevalue;
    public static String codevalue;
    public static String codevalue1;
    public static TextView Erase;
    public static TextView Erase0;
    public static ArrayList<String> hdwlist = new ArrayList<>();
    public static ArrayList<String> hdwcodelist = new ArrayList<>();
    public static ArrayList<String> svclist = new ArrayList<>();
    public static ArrayList<String> svccodelist = new ArrayList<>();
    private static List<NewInvoceList> newInvoceLists = new ArrayList<>();
    public String observation;
    public static String pos = "";
    static String pos1 = "";
    LinearLayout actionln_id;
    int Count = 0;
    ImageView action_id;
    int Countact = 0;
    Animation move, move1;
    LinearLayout l1, linearLayout,limage,linvoice,lsr,ler;
    private RadioButton rdbobs, rdbaction;
    CardView cardObs, cardAction;
    LinearLayout myView,ImageView,billView,myView3,crviw,mcmviw,atbtviw,creviw;
    boolean isUp;
    ImageView imageArrow, imageView, imageView2, imageView3, imageView4, imageView5;
    private static final int CAMERA_REQUEST = 1888;
    private static final int MY_PERMISSIONS_REQUEST_READ_EXTERNAL_STORAGE = 2;
    Bitmap photo;
    public int PIC_CODE = 0;
    private static final String TAG = FieldServiceReport.class.getSimpleName();
    private static final int REQUEST_CODE = 6384;
    private static final int REQUEST_CODE_ASK_PERMISSIONS = 124;
   // private ArrayList<Uri> arrayList;
    private Uri uri;
    Button timebt,crbt,mcmbt,atbt,crebt;
    public String filePath = "";
    public File file, file2, file3, file4;
    String m_username;
    String mCurrentPhotoPath;
    static final int REQUEST_TAKE_PHOTO = 1;
    File photoFile = null;
    HorizontalScrollView horizontalScrollView;
    Bitmap bitmap, bitmap2, bitmap3, bitmap4;
    String lan = "42.44";
    String lat = "51.56";
    File image, image2, imag3;
    GPSTracker gps;
    double latitude, longitude = 0.00;
    BitmapFactory.Options bmOptions;
    ByteArrayOutputStream bos;
    MultipartBody.Part fileToUpload;
    MultipartBody.Part fileToUpload2;
    MultipartBody.Part fileToUpload3;
    MultipartBody.Part fileToUpload4;
    private ImageView BtnImage,BtnInvoice,BtnSr,BtnEr;
    static final int REQUEST_Image_Activity = 1;
    static final int REQUEST_Invoice_Activity = 2;
    static final int REQUEST_Estimation_Activity = 3;
    static final int REQUEST_New_Invoice_Activity = 21;
    public ArrayList<String> arrayList=new ArrayList<String>();
    RecyclerView recyclerView,recyclerView1,recyclerView2,recyclerView3;
    public ImageAdapter mAdapter;
    public SimpleAdapter smAdapter;
    public QuotationAdapter quotationAdapter;
    Button btt;
    ArrayList<String> selectedItems=new ArrayList<String>();
    String strservicecode="";
    String actioncode="";
    String manobse="";
    String manact="";
    private static List<DataList> newDataListList = new ArrayList<>();
    EditText editestim;
    CardView cardEstim;
    TextView estimadd;
    LinearLayout estimlayout;
    private static List<DataList> EstimationList = new ArrayList<>();
    private static List<QuotationList> quotationList = new ArrayList<>();
    public NewInvoiceAdapter newInvoiceAdapter;
    String Etotal,estimstring="";
    TextView EtText;
    String codeposition="0",a,b;
    String Amount="";
    MultipartBody.Part[] surveyImagesParts;
    Spinner paymentSpinner,statusPaymentSpinner;
    LinearLayout CustomerReceipts,cheqlayout;
    String paytype;
    EditText refno,bankbranch,branch;
    EditText BillNo,PaidAmount,NewDescription,ChecqueNo,BlackA3,BlackA4,ColourA3,ColourA4,Clear,Fault,Location,Cause,Remedy,actt,Receipt;
    TextView TotalAmount,CheckDate,totaltime,timein,timeout,Total;
    TextView cred6;
    String strBillNo="",strPaidAmount="",strDescription="",strPaymentMode="",strPaymentStatus="",strChequeNo="",strChequeDate="",strrefno="",strbankbranch="",strbranch="";
    private String stt1,stt2,stt3,stt4,stt5,stt6,stt7,stt8,sSubject,ttin,ttout,tttot;
    static final int REQUEST_Signature_Activity = 112;
    private String amount1="0",amount2="0";
    RadioButton radioOpen;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_field_service_report);
        CustomerDetails = findViewById(R.id.cdetails);
        EngineSerial = findViewById(R.id.eserial);
        EngineInfo = findViewById(R.id.emodel);
        radioOpen = findViewById(R.id.radioOpen);

        gps = new GPSTracker(FieldServiceReport.this);
        // check if GPS enabled
        if (gps.canGetLocation()) {
            latitude = gps.getLatitude();
            longitude = gps.getLongitude();
            //n is for new line
            //Toast.makeText(getApplicationContext(), "Your Location is - \nLat: " + latitude + "\nLong: " + longitude, Toast.LENGTH_LONG).show();
        } else {
            // can't get location
            // GPS or Network is not enabled
            // Ask user to enable GPS/network in settings
            gps.showSettingsAlert();
        }

        ServiceTypes = (RadioGroup) findViewById(R.id.service_types);
        Status = (RadioGroup) findViewById(R.id.status_types);
        actionln_id=findViewById( R.id.actionln_id );
        action_id=findViewById( R.id.action_id );
        machinestatus1=findViewById(R.id.machinestatus);
        action_id.setOnClickListener( this );

        et1 = findViewById(R.id.id_1);
        et2 = findViewById(R.id.id_2);
        et3 = findViewById(R.id.id_3);
        et4 = findViewById(R.id.id_4);
        et5 = findViewById(R.id.id_5);
        et6 = findViewById(R.id.id_6);
        et7 = findViewById(R.id.id_7);
        et8 = findViewById(R.id.id_8);
        et9 = findViewById(R.id.id_9);
        et10 = findViewById(R.id.id_10);
        et11 = findViewById(R.id.id_11);
        cred6=findViewById(R.id.cred6);

        et12 = findViewById(R.id.id_12);
        et13 = findViewById(R.id.id_13);
        et14 = findViewById(R.id.id_14);
        et15 = findViewById(R.id.id_15);
        et16 = findViewById(R.id.id_16);

        ed1 = findViewById(R.id.iln);
        ed2 = findViewById(R.id.ilr);
        ed3 = findViewById(R.id.ily);
        ed4 = findViewById(R.id.ilb);
        ed5 = findViewById(R.id.ihz);
        ed6 = findViewById(R.id.ien);
        ed7 = findViewById(R.id.oln);
        ed8 = findViewById(R.id.olr);
        ed9 = findViewById(R.id.oly);
        ed10 = findViewById(R.id.olb);
        ed11 = findViewById(R.id.ohz);

        ed12 = findViewById(R.id.oen);
        ed13 = findViewById(R.id.linkvge);
        ed14 = findViewById(R.id.busvge);
        ed15 = findViewById(R.id.tol);
        btt=findViewById( R.id.btt );


        timein = findViewById(R.id.timein);
        timeout = findViewById(R.id.timeout);
        totaltime = findViewById(R.id.totaltime);


        BlackA3=findViewById( R.id.cred1);
        BlackA4=findViewById( R.id.cred2);
        ColourA3=findViewById( R.id.cred3);
        ColourA4=findViewById( R.id.cred4);
        Clear=findViewById( R.id.cred5);
        Total=findViewById( R.id.cred6);

        Fault=findViewById( R.id.mcmed1);
        Location=findViewById( R.id.mcmed2);
        Cause=findViewById( R.id.mcmed3);
        Remedy=findViewById( R.id.mcmed4);

        actt=findViewById( R.id.action1);
        Receipt=findViewById( R.id.recptno);



        txtact = findViewById(R.id.manact);
        txtact.setOnClickListener(this);
        txtobse = findViewById(R.id.manobse);
        txtobse.setOnClickListener(this);
        Editobse = findViewById(R.id.man_obse);
        Editact = findViewById(R.id.man_act);

        rdbobs = findViewById(R.id.radioObservatio);
        rdbaction = findViewById(R.id.radioAction);
        cardObs = findViewById(R.id.card_observation);
        cardAction = findViewById(R.id.card_actionTAken);
        myView = findViewById(R.id.my_view);
        myView3 = findViewById(R.id.my_view3);
        crviw = findViewById(R.id.crviw);
        mcmviw = findViewById(R.id.mcmviw);
        atbtviw = findViewById(R.id.atbtviw);
        timebt=findViewById( R.id.timebt );
        crbt=findViewById( R.id.crbt );
        mcmbt=findViewById( R.id.mcmbt );
        atbt=findViewById( R.id.atbt );
        actionln_id.setAlpha(Float.parseFloat("0.5"));
        action_id.setEnabled( false );
       // crebt=findViewById( R.id.crebt );
     //   creviw=findViewById( R.id.creviw );
        //feedBack = findViewById(R.id.feedBackLinear);
        txtDGSET = findViewById(R.id.id_dgset);
        imageArrow = findViewById(R.id.image_arrow);
       // imageView = findViewById(R.id.image_View);
       // imageView2 = findViewById(R.id.image_View2);
       // imageView3 = findViewById(R.id.image_View3);
       // imageView4 = findViewById(R.id.image_id_delete);
        //imageView5 = findViewById(R.id.image_View4);

       // horizontalScrollView = (HorizontalScrollView) findViewById(R.id.image_id_linearlayout);

        // initialize as invisible (could also do in xml)
        myView.setVisibility(View.GONE);
       // isUp = false;
        crviw.setVisibility(View.GONE);
        mcmviw.setVisibility(View.GONE);
        atbtviw.setVisibility(View.GONE);

        Description = findViewById(R.id.des);
        Observation = findViewById(R.id.obse);
        // Operatinghrs = findViewById(R.id.opt_hrs);
        Techfeed = findViewById(R.id.tech_feed);
        Customerfeed = findViewById(R.id.cus_feed);
        Action = findViewById(R.id.action);
        Actioncode = findViewById(R.id.actioncode);
        texServicecode = findViewById(R.id.service_code);
        Erase = (TextView) findViewById(R.id.erase);
        Erase0 = (TextView) findViewById(R.id.eraseo);
        totaltime = (TextView) findViewById(R.id.totaltime);
        //horizontalScrollView = (HorizontalScrollView) findViewById(R.id.horizontal_Scroll);

        findViewById(R.id.id_update).setOnClickListener(this);
        findViewById(R.id.choose_hardware).setOnClickListener(this);
        findViewById(R.id.choose_service).setOnClickListener(this);
       // findViewById(R.id.btn_takephoto).setOnClickListener(this);
       // imageView4.setOnClickListener(this);

        // l1 = (LinearLayout) findViewById(R.id.linear1);
        move = AnimationUtils.loadAnimation(this, R.anim.backmove);
        move1 = AnimationUtils.loadAnimation(this, R.anim.move);
        // l1.setAnimation(move);
        // l1.setAnimation(downtoup);

        BtnImage=(ImageView)findViewById(R.id.image_id);
        BtnImage.setOnClickListener(this);
        BtnInvoice=(ImageView)findViewById(R.id.invoice_id);
        BtnInvoice.setOnClickListener(this);
        BtnSr=(ImageView)findViewById(R.id.sr_id);
        BtnSr.setOnClickListener(this);

        BtnEr=(ImageView)findViewById(R.id.er_id);
        BtnEr.setOnClickListener(this);
        recyclerView=(RecyclerView)findViewById(R.id.Recyler_View);
        recyclerView1=(RecyclerView)findViewById(R.id.Recyler_View1);

        ImageView=(LinearLayout)findViewById(R.id.linearf5);
        ImageView.setOnClickListener(this);

        billView=(LinearLayout)findViewById(R.id.linearf6);
        billView.setOnClickListener(this);

        ImageView.setVisibility(View.GONE);
        billView.setVisibility(View.GONE);

        limage = findViewById(R.id.limage_id);
        linvoice = findViewById(R.id.linvoice_id);
        lsr = findViewById(R.id.lsr_id);
        ler = findViewById(R.id.ler_id);

        BtnEr.setEnabled(false);
        ler.setAlpha(Float.parseFloat("0.5"));
        BtnImage.setEnabled(false);
        limage.setAlpha(Float.parseFloat("0.5"));
        BtnInvoice.setEnabled(false);
        linvoice.setAlpha(Float.parseFloat("0.5"));
        BtnSr.setEnabled(false);
        lsr.setAlpha(Float.parseFloat("0.5"));

        editestim=findViewById(R.id.man_estim);
        cardEstim=findViewById(R.id.card_estimation);
        estimadd=findViewById(R.id.add_estim);
        estimadd.setOnClickListener(this);
        estimlayout=findViewById(R.id.linearfEr);
        estimlayout.setOnClickListener(this);

      /*  recyclerView2 = (RecyclerView) findViewById(R.id.Recyler_View3);
        recyclerView2.setNestedScrollingEnabled(false);
        smAdapter = new SimpleAdapter(getApplicationContext(),null,null,null,3,EstimationList,this);
        RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(getApplicationContext());
        recyclerView2.setLayoutManager(mLayoutManager);
        recyclerView2.setAdapter(smAdapter);*/

        recyclerView2=(RecyclerView)findViewById(R.id.Recyler_View3);
        recyclerView3=(RecyclerView)findViewById(R.id.Recyler_View2);

        EtText = findViewById(R.id.eamount);
        TypeOfService=(TextView)findViewById(R.id.typeofservice_id);

        jobid = getIntent().getExtras().getString("jobid");
        customerDetails = getIntent().getExtras().getString("cusDetails");
        desc = getIntent().getExtras().getString("description");
        rl = getIntent().getExtras().getString("rl");
        Description.setText(desc.toString());
        CustomerDetails.setText(customerDetails);
        if(rl.equalsIgnoreCase("yes")){
            radioOpen.setVisibility(View.GONE);
        }else {
            radioOpen.setVisibility(View.VISIBLE);
        }

       //recyclerView = (RecyclerView) findViewById(R.id.image_RecyclerView);
       //arrayList = new ArrayList<>();

        paymentSpinner = (Spinner) findViewById(R.id.spinner);
        paymentSpinner.setOnItemSelectedListener(this);
        statusPaymentSpinner = (Spinner) findViewById(R.id.spinner1);


        CustomerReceipts=(LinearLayout)findViewById(R.id.customer_receipts_entry);
        CustomerReceipts.setVisibility(View.GONE);
        cheqlayout=findViewById(R.id.cheqlayout);

        BillNo=findViewById(R.id.billno);
        PaidAmount=findViewById(R.id.pamount);
        TotalAmount=findViewById(R.id.totalamount_id);
        NewDescription=findViewById(R.id.description);
        ChecqueNo=findViewById(R.id.cheqno);
        refno=findViewById(R.id.refno);
        bankbranch=findViewById(R.id.bankbranch);
        branch=findViewById(R.id.branch);
        CheckDate=findViewById(R.id.cheqdate);
        CheckDate.setOnClickListener(this);
        btt.setOnClickListener( new View.OnClickListener(){
            @Override
            public void onClick(View v) {

                update1();

            }
        } );

        timein.setOnClickListener( new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Calendar mcurrentTime = Calendar.getInstance();
                int hour = mcurrentTime.get(Calendar.HOUR_OF_DAY);
                int minute = mcurrentTime.get( Calendar.MINUTE);
                TimePickerDialog mTimePicker;
                mTimePicker = new TimePickerDialog(FieldServiceReport.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker timePicker,int selectedHour,int selectedMinute) {
                        timein.setText( selectedHour + ":" + selectedMinute);
                        a=timein.getText().toString();
                    }
                }, hour, minute, true);//Yes 24 hour time
                mTimePicker.setTitle("Select Time");
                mTimePicker.show();

            }
        } );
        timeout.setOnClickListener( new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                Calendar mcurrentTime = Calendar.getInstance();
                int hour = mcurrentTime.get(Calendar.HOUR_OF_DAY);
                int minute = mcurrentTime.get( Calendar.MINUTE);
                TimePickerDialog mTimePicker;
                mTimePicker = new TimePickerDialog(FieldServiceReport.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker timePicker,int selectedHour,int selectedMinute) {
                        timeout.setText( selectedHour + ":" + selectedMinute);
                        b=timeout.getText().toString();
                        update();

                    }
                }, hour, minute, false);//Yes 24 hour time
                mTimePicker.setTitle("Select Time");
                mTimePicker.show();
               /* if(a!=null&&b!=null)
                {
                    update();
                }*/
            }
        } );
        machinestatus1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    machine111="Ok";
                    machinestatus1.setText("Machine Status(Ok)");
                }
                else {
                    machine111="Not Ok";
                    machinestatus1.setText("Machine Status(Not Ok)");
                }
            }
        });





/*totaltime.setOnClickListener( new View.OnClickListener(){
    @Override
    public void onClick(View v) {
        update();
    }
} );*/
        ServiceTypes.setOnCheckedChangeListener((group, checkedId) -> {
            switch (checkedId) {
                case R.id.radioWarranty:
                    // do operations specific to this selection
                    servicetype = "Warranty";
                    //Toast.makeText(getApplicationContext(), ""+servicetype, Toast.LENGTH_LONG).show();
                    break;
                case R.id.radioPaid:
                    // do operations specific to this selection

                    servicetype = "Paid";
                    // Toast.makeText(getApplicationContext(), ""+servicetype, Toast.LENGTH_LONG).show();
                    break;
                case R.id.radioAmc:
                    // do operations specific to this selection

                    servicetype = "AMC";
                    // Toast.makeText(getApplicationContext(), ""+servicetype, Toast.LENGTH_LONG).show();
                    break;


            }
        });

        Status.setOnCheckedChangeListener((group, checkedId) -> {
            switch (checkedId) {
                case R.id.radioOpen:
                    statustype = "2";
                    BtnEr.setEnabled(false);
                    ler.setAlpha(Float.parseFloat("0.5"));
                    BtnImage.setEnabled(false);
                    limage.setAlpha(Float.parseFloat("0.5"));
                    BtnInvoice.setEnabled(false);
                    action_id.setEnabled(false);
                    actionln_id.setAlpha(Float.parseFloat("0.5"));
                    linvoice.setAlpha(Float.parseFloat("0.5"));
                    BtnSr.setEnabled(false);
                    lsr.setAlpha(Float.parseFloat("0.5"));
                    //  Toast.makeText(getApplicationContext(), ""+statustype, Toast.LENGTH_LONG).show();
                    break;


                case R.id.radioCompleted:
                    statustype = "31";
                    BtnEr.setEnabled(false);
                    ler.setAlpha(Float.parseFloat("0.5"));
                    BtnImage.setEnabled(true);
                    limage.setAlpha(1);
                    action_id.setEnabled(true);
                    actionln_id.setAlpha(1);
                    BtnInvoice.setEnabled(true);
                    linvoice.setAlpha(1);
                    BtnSr.setEnabled(true);
                    lsr.setAlpha(1);
                    //  Toast.makeText(getApplicationContext(), ""+statustype, Toast.LENGTH_LONG).show();
                    break;

                case R.id.radioEstimate:
                    statustype = "13";
                    if(rl.equalsIgnoreCase("yes")){
                        BtnEr.setEnabled(true);
                        ler.setAlpha(1);
                    }else {
                        BtnEr.setEnabled(false);
                        ler.setAlpha(Float.parseFloat("0.5"));
                    }

                    BtnImage.setEnabled(false);
                    limage.setAlpha(Float.parseFloat("0.5"));
                    action_id.setEnabled(false);
                    actionln_id.setAlpha(Float.parseFloat("0.5"));
                    BtnInvoice.setEnabled(false);
                    linvoice.setAlpha(Float.parseFloat("0.5"));
                    BtnSr.setEnabled(false);
                    lsr.setAlpha(Float.parseFloat("0.5"));
                    // Toast.makeText(getApplicationContext(), ""+statustype, Toast.LENGTH_LONG).show();
                    break;

            }
        });

        rdbobs.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                cardObs.setVisibility(View.VISIBLE);
                cardObs.setAnimation(move);
                cardAction.setVisibility(View.GONE);
            }
        });

        rdbaction.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // cardObs.setAnimation(move);
                cardObs.setVisibility(View.GONE);
                cardAction.setVisibility(View.VISIBLE);
                // cardAction.setAnimation(move);

            }
        });

        getDetails();
    }

    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
    public void onSlideViewButtonClick(View view) {

        if (isUp) {
            slideDown(myView);
            //slideUp(feedBack);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                imageArrow.setBackgroundResource(R.drawable.ic_keyboard_arrow_up_black_24dp);
            }

            // myButton.setText("Slide up");
        } else {
            slideUp(myView);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                imageArrow.setBackgroundResource(R.drawable.ic_keyboard_arrow_down_black_24dp);
            }
            // myButton.setText("Slide down");
        }
        isUp = !isUp;
    }

    // slide the view from below itself to the current position
    public void slideUp(View view) {
       // view.setVisibility(View.VISIBLE);
        TranslateAnimation animate = new TranslateAnimation(
                0,                 // fromXDelta
                0,                 // toXDelta
                view.getHeight(),  // fromYDelta
                0);                // toYDelta
        animate.setDuration(400);
        animate.setFillAfter(true);
        view.startAnimation(animate);
    }

    // slide the view from its current position to below itself
    public void slideDown(View view) {
        //
        TranslateAnimation animate = new TranslateAnimation(
                0,                 // fromXDelta
                0,                 // toXDelta
                0,                 // fromYDelta
                view.getHeight()); // toYDelta
        animate.setDuration(400);
        animate.setFillAfter(true);
        view.startAnimation(animate);
        view.setVisibility(View.GONE);
    }

    private void getDetails() {

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<ResponseBody> register = api.getSerialModel("GetMachineSnoMNo", jobid,id);
            register.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    hideLoading();
                    if (response != null && response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        if (Helper.isValidJSONFormat(responseMessage)) {

                            try {
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                if (jsonObject.has("MachineDetails")) {
                                    JSONArray customerArray = jsonObject.getJSONArray("MachineDetails");
                                    if (customerArray.length() > 0) {
                                        JSONObject techObj = customerArray.getJSONObject(0);
                                        if (techObj.has("ModelName")) {
                                            String result = techObj.getString("ModelName");
                                            String type = techObj.getString("SerialNum");
                                            String jobType = techObj.getString("JobType");

                                            TypeOfService.setText(jobType);
                                            EngineSerial.setText(type);
                                            EngineInfo.setText(result);
                                        }

                                    }
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(FieldServiceReport.this, "Could not able to fetch Machine details");

                }
            });

        } else {
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.manobse:
                try {

                    Count++;
                    if (Count % 2 == 0) {
                        Editobse.setVisibility(View.GONE);

                    } else {
                        Editobse.setVisibility(View.VISIBLE);

                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                break;
            case R.id.manact:
                try {
                    Countact++;
                    if (Countact % 2 == 0) {
                        Editact.setVisibility(View.GONE);
                    } else {
                        Editact.setVisibility(View.VISIBLE);

                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case R.id.image_id:
                Intent intent = new Intent(FieldServiceReport.this, ImageActivity.class);
                startActivityForResult(intent, REQUEST_Image_Activity);
                break;
            case R.id.invoice_id:
                Intent intent1 = new Intent(FieldServiceReport.this, InvoiceActivity.class);
                intent1.putExtra("WARRANTY_STATUS", "AMC");
                startActivityForResult(intent1, REQUEST_Invoice_Activity);
                break;

            case R.id.action_id:
                    Intent intent2 = new Intent(FieldServiceReport.this, Actiontaken.class);
                    startActivityForResult(intent2, REQUEST_New_Invoice_Activity);
            break;
            case R.id.sr_id:
                if (myView.getVisibility() == View.VISIBLE) {
                    // Its visible
                    myView.setVisibility(View.GONE);
                } else {
                    // Either gone or invisible
                    myView.setVisibility(View.VISIBLE);
                }

                timebt.setOnClickListener( new View.OnClickListener(){
                    @Override
                    public void onClick(View v) {


                        if(myView3.getVisibility()==View.GONE)
                        {
                            myView3.setVisibility( View.VISIBLE );
                        }
                        else
                        {
                            myView3.setVisibility( View.GONE );
                        }

                    }
                } );
                crbt.setOnClickListener( new View.OnClickListener(){
                    @Override
                    public void onClick(View v) {


                        if(crviw.getVisibility()==View.GONE)
                        {
                            crviw.setVisibility( View.VISIBLE );
                        }
                        else
                        {
                            crviw.setVisibility( View.GONE );
                        }

                    }
                } );
                mcmbt.setOnClickListener( new View.OnClickListener(){
                    @Override
                    public void onClick(View v) {


                        if(mcmviw.getVisibility()==View.GONE)
                        {
                            mcmviw.setVisibility( View.VISIBLE );
                        }
                        else
                        {
                            mcmviw.setVisibility( View.GONE );
                        }

                    }
                } );
                atbt.setOnClickListener( new View.OnClickListener(){
                    @Override
                    public void onClick(View v) {


                        if(atbtviw.getVisibility()==View.GONE)
                        {
                            atbtviw.setVisibility( View.VISIBLE );
                        }
                        else
                        {
                            atbtviw.setVisibility( View.GONE );
                        }

                    }
                } );

                break;

            case R.id.er_id:


                Intent intent3 = new Intent(FieldServiceReport.this, EstimationActivity.class);
                startActivityForResult(intent3, REQUEST_Estimation_Activity);
                break;
            case R.id.add_estim:
                try {
                    estimstring=editestim.getText().toString();
                    if (estimstring.equals("")){
                        Toast.makeText(FieldServiceReport.this, "Enter Valid Details", Toast.LENGTH_LONG).show();
                        return;

                    }
                    estimlayout.setVisibility(View.VISIBLE);
                    getEstimId(estimstring,codeposition,"2");
                    editestim.setText("");

                } catch (Exception e) {
                    e.printStackTrace();
                }

                break;


            case R.id.id_update:
                gps = new GPSTracker(FieldServiceReport.this);
                if(checkLocationPermission())  {
                    if (gps.canGetLocation()) {

                        if (statustype.equals("")){
                            Toast.makeText(getApplicationContext(), "Please Select Status", Toast.LENGTH_LONG).show();
                            return;

                        }else{
                            if (statustype.equals("13")){
                                updateReopen();
                            }
                            else {
                                try {
                                    updateComplete();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    } else {
                        gps.showSettingsAlert();
                    }
                }



                break;
            case R.id.cheqdate:
                DialogFragment newFragment = new DatePickerFragment(CheckDate);
                newFragment.show(getSupportFragmentManager(), "datePicker");
                break;



        }
    }

    @Override
    protected void onResume() {
        gps = new GPSTracker(this);
        super.onResume();
    }

    public boolean checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this,
                ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                    ACCESS_FINE_LOCATION)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.
                new AlertDialog.Builder(this)
                        .setTitle(R.string.title_location_permission)
                        .setMessage(R.string.text_location_permission)
                        .setPositiveButton("ok", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                //Prompt the user once explanation has been shown
                                ActivityCompat.requestPermissions(FieldServiceReport.this,
                                        new String[]{ACCESS_FINE_LOCATION},
                                        MY_PERMISSIONS_REQUEST_LOCATION);
                            }
                        })
                        .create()
                        .show();
            } else {
                // No explanation needed, we can request the permission.
                ActivityCompat.requestPermissions(this,
                        new String[]{ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);
            }
            return false;
        } else {
            return true;
        }
    }

    private void detailsDialog() {

        android.app.AlertDialog.Builder dialogBuilder = new android.app.AlertDialog.Builder(this);
        LayoutInflater inflater = this.getLayoutInflater();
        final View dialogView = inflater.inflate(R.layout.custom_details_dialog, null);
        dialogBuilder.setView(dialogView);

        final TextInputEditText dnm = (TextInputEditText) dialogView.findViewById(R.id.dname);
        final TextInputEditText dmob = (TextInputEditText) dialogView.findViewById(R.id.dmobile);




        dialogBuilder.setTitle("Request OTP");
        dialogBuilder.setCancelable(false);
        //dialogBuilder.setMessage("Enter text below");
        dialogBuilder.setPositiveButton("Submit", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {
                String getname = dnm.getText().toString();
                String getmobileNo = dmob.getText().toString();

                sendforOtprequest(dialog, getname, getmobileNo);
                //do something with edt.getText().toString();
            }
        });
        dialogBuilder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {
                //pass
                dialog.dismiss();
            }
        });

        android.app.AlertDialog b = dialogBuilder.create();
        b.show();
    }

    private void suggestionDialog(){

        final String[] value1=getApplicationContext().getResources().getStringArray(R.array.page_status);

        AlertDialog.Builder builder=new AlertDialog.Builder(FieldServiceReport.this)
                .setTitle("Complete the Job Using");
        // .setMessage("Are you sure you want to delete this entry?");

        builder.setSingleChoiceItems(R.array.page_status, -1, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                selectionArray=value1[which];

            }
        });

        builder.setPositiveButton("ok", new DialogInterface.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(getApplicationContext(),""+selectionArray,Toast.LENGTH_SHORT).show();
                if (selectionArray.equals("OTP")){
                    detailsDialog();

                }
                else {
                    Intent intent=new Intent(FieldServiceReport.this,GetSignature.class);
                    intent.putExtra("JOB_ID", jobid);
                    startActivityForResult(intent,REQUEST_Signature_Activity);
                   /* Intent returnIntent1 = new Intent();
                    setResult( Activity.RESULT_OK,returnIntent1);
                    finish();*/

                }

            }
        });

        builder.setNegativeButton("cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

            }
        });

        AlertDialog alertDialog1 = builder.create();
        alertDialog1.show();
        alertDialog1.setCanceledOnTouchOutside(false);
        alertDialog1.setCancelable(false);

    }
    private void sendforOtprequest(DialogInterface dialog, String getname, String getmobileNo) {
        if (Helper.isConnected(this)) {
            showLoadingDialog(this);

            API api1 = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<ResponseBody> register = api1.RequestOTP("UpdateFieldPerson", jobid, getmobileNo, getname,id);
            register.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    hideLoading();
                    if (response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        try {
                            //JSONArray jsonArray = new JSONArray(responseMessage);
                            JSONObject jsonObject = new JSONObject(responseMessage);
                            //JSONObject techObj = jsonArray.getJSONObject(0);
                            if (jsonObject.has("Status")) {
                                String result = jsonObject.getString("Status");
                                if (result.equals("true")) {
                                    dialog.dismiss();
                                    showdialog();

                                } else {
                                    Toast.makeText(FieldServiceReport.this, "Please try again", Toast.LENGTH_LONG).show();

                                }


                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    } else {
                        Toast.makeText(FieldServiceReport.this, "Please try again", Toast.LENGTH_LONG).show();
                    }

                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    dialog.dismiss();
                    hideLoading();
                    Helper.showAlert(FieldServiceReport.this, "Could not able to verify, try again");

                }
            });

        } else {
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void showdialog() {

        android.app.AlertDialog.Builder dialogBuilder = new android.app.AlertDialog.Builder(this);
        LayoutInflater inflater = this.getLayoutInflater();
        final View dialogView = inflater.inflate(R.layout.custom_dialog, null);
        dialogBuilder.setView(dialogView);

        final EditText edt = (EditText) dialogView.findViewById(R.id.mobile_id);



        dialogBuilder.setTitle("Enter OTP");
        dialogBuilder.setCancelable(false);

        dialogBuilder.setPositiveButton("submit", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {
                String getNo = edt.getText().toString();
                if (TextUtils.isEmpty(getNo)) {
                    edt.setError("Enter OTP");
                    return;
                }
                sendOtp(getNo);
                //suggestionMailDialog();
                sendMail();
                /*Intent returnIntent = new Intent();
                setResult( Activity.RESULT_OK,returnIntent);
                finish();*/

                //do something with edt.getText().toString();
            }
        });
        dialogBuilder.setNegativeButton("Resend Otp", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {
                //pass
                resendOtp();
            }
        });
        dialogBuilder.setNeutralButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {
                //pass
                //resendOtp();
                dialog.dismiss();
            }
        });
        android.app.AlertDialog b = dialogBuilder.create();
        b.show();

    }

    private void resendOtp() {

        if (Helper.isConnected(this)) {
            showLoadingDialog(this);

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<ResponseBody> register = api.resendOTP("RegenerateOTP", jobid,id);
            register.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    hideLoading();
                    try {
                        if (response != null) {
                            Toast.makeText(FieldServiceReport.this, "Otp Resended", Toast.LENGTH_LONG).show();
                            showdialog();

                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(FieldServiceReport.this, "Could not able to verify, try again");
                }
            });

        } else {
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void sendOtp(String getNo) {
        if (Helper.isConnected(this)) {
            showLoadingDialog(this);

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<ResponseBody> register = api.verifyOTP("VerifyOTP", jobid, getNo,id);
            register.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    hideLoading();
                    if (response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        try {
                            //JSONArray jsonArray = new JSONArray(responseMessage);
                            JSONObject jsonObject = new JSONObject(responseMessage);
                            //JSONObject techObj = jsonArray.getJSONObject(0);
                            if (jsonObject.has("Info")) {
                                String result = jsonObject.getString("Info");
                                if (result.equals("true")) {
                                    Toast.makeText(FieldServiceReport.this, "JOB status updated", Toast.LENGTH_LONG).show();

                                   // setResult(RESULT_OK);
                                   // finish();

                                } else {
                                    Toast.makeText(FieldServiceReport.this, "Please Enter Correct Otp", Toast.LENGTH_LONG).show();

                                }


                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    } else {
                        Toast.makeText(FieldServiceReport.this, "Please try again", Toast.LENGTH_LONG).show();
                    }

                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    hideLoading();
                    Helper.showAlert(FieldServiceReport.this, "Could not able to verify, try again");

                }
            });

        } else {
            Helper.showAlert(this, "Internet is not connected");
        }
    }

    private void updateComplete() throws IOException {

        String description = null;
        String tech_feed = null;
        String cus_feed = null;
        String typeOfService= null;
        ArrayList<String> selectedItems1= new ArrayList<>();
        ArrayList<String> selectedItems2= new ArrayList<>();
        ArrayList<String> selectedItems3= new ArrayList<>();
        try {
            description = Description.getText().toString().trim();
            description=description.replace("'"," ");
            description=description.replace(","," ");
            //   observation = Observation.getText().toString().trim();
            // String operating_hrs = Operatinghrs.getText().toString().trim();
            tech_feed = Techfeed.getText().toString().trim();
            tech_feed=tech_feed.replace("'"," ");
            tech_feed=tech_feed.replace(","," ");
            cus_feed = Customerfeed.getText().toString().trim();
            cus_feed=cus_feed.replace("'"," ");
            cus_feed=cus_feed.replace(","," ");
            //  String manobse = Editobse.getText().toString().trim();
            // String manact = Editact.getText().toString().trim();
            // String action = Action.getText().toString().trim();
            // actioncode = Actioncode.getText().toString().trim();
            //String strservicecode = texServicecode.getText().toString().trim();
            typeOfService = TypeOfService.getText().toString().trim();

            st1 = et1.getText().toString().trim();
            st2 = et2.getText().toString().trim();
            st3 = et3.getText().toString().trim();
            st4 = et4.getText().toString().trim();
            st5 = et5.getText().toString().trim();

            st6 = et6.getText().toString().trim();
            st7 = et7.getText().toString().trim();
            st8 = et8.getText().toString().trim();
            st9 = et9.getText().toString().trim();
            st10 = et10.getText().toString().trim();
            st11 = et11.getText().toString().trim();

            st12 = et12.getText().toString().trim();
            st13 = et13.getText().toString().trim();
            st14 = et14.getText().toString().trim();
            st15 = et15.getText().toString().trim();
            st16 = et16.getText().toString().trim();


            sd1 = ed1.getText().toString().trim();
            sd2 = ed2.getText().toString().trim();
            sd3 = ed3.getText().toString().trim();
            sd4 = ed4.getText().toString().trim();
            sd5 = ed5.getText().toString().trim();

            sd6 = ed6.getText().toString().trim();
            sd7 = ed7.getText().toString().trim();
            sd8 = ed8.getText().toString().trim();
            sd9 = ed9.getText().toString().trim();
            sd10 = ed10.getText().toString().trim();
            sd11 = ed11.getText().toString().trim();

            sd12 = ed12.getText().toString().trim();
            sd13 = ed13.getText().toString().trim();
            sd14 = ed14.getText().toString().trim();
            sd15 = ed15.getText().toString().trim();


            ttin = timein.getText().toString().trim();
            ttout = timeout.getText().toString().trim();
            tttot = totaltime.getText().toString().trim();


            cr1 = BlackA3.getText().toString().trim();
            cr2 = BlackA4.getText().toString().trim();
            cr3 = ColourA3.getText().toString().trim();
            cr4 = ColourA4.getText().toString().trim();
            cr5 = Clear.getText().toString().trim();
            //cr6= Total.getText().toString().trim();




            mcm1 = Fault.getText().toString().trim();
            mcm2 = Location.getText().toString().trim();
            mcm3 = Cause.getText().toString().trim();
            mcm4 = Remedy.getText().toString().trim();

            act = actt.getText().toString().trim();
            act=act.replace("'"," ");
            act=act.replace(","," ");
            mc = Receipt.getText().toString().trim();




            String Error1 = "Please Select Observation";
            String Error2 = "Please Select Action";

            strBillNo=BillNo.getText().toString();
            strBillNo=strBillNo.replace("'"," ");
            strBillNo=strBillNo.replace(","," ");
            strPaidAmount=PaidAmount.getText().toString();
            strPaidAmount=strPaidAmount.replace("'"," ");
            strPaidAmount=strPaidAmount.replace(","," ");
            strDescription=BillNo.getText().toString();
            strDescription=strDescription.replace("'"," ");
            strDescription=strDescription.replace(","," ");

            strPaymentMode=paymentSpinner.getSelectedItem().toString();
            strPaymentStatus=statusPaymentSpinner.getSelectedItem().toString();

            strChequeNo=ChecqueNo.getText().toString();
            strChequeNo=strChequeNo.replace("'"," ");
            strChequeNo=strChequeNo.replace(","," ");
            strChequeDate=CheckDate.getText().toString();
            strbankbranch=bankbranch.getText().toString();
            strbankbranch=strbankbranch.replace("'"," ");
            strbankbranch=strbankbranch.replace(","," ");
            strbranch=branch.getText().toString();
            strbranch=strbranch.replace("'"," ");
            strbranch=strbranch.replace(","," ");
            strrefno=refno.getText().toString();
            strrefno=strrefno.replace("'"," ");
            strrefno=strrefno.replace(","," ");
            //Toast.makeText(getApplicationContext(), strPaymentMode, Toast.LENGTH_SHORT).show();

            if (!Amount.equalsIgnoreCase(""))
            {

                if (strPaidAmount.equalsIgnoreCase("")){
                    PaidAmount.setError("Enter Amount");
                    return;
                }

                if (Integer.parseInt(Amount)>=0){

                    if (Integer.parseInt(strPaidAmount)>Integer.parseInt(Amount)) {
                        Toast.makeText(getApplicationContext(), "Please Enter Valid Amount", Toast.LENGTH_LONG).show();
                        PaidAmount.setText("");
                        PaidAmount.setError("Enter Valid Amount");
                        return;

                    }

                }

                if (strBillNo.equalsIgnoreCase("")){
                    BillNo.setError("Enter Bill No");
                    return;
                }
                if (strPaymentMode.equalsIgnoreCase("")){
                    TextView errorText = (TextView)paymentSpinner.getSelectedView();
                    errorText.setError("");
                    errorText.setTextColor(Color.RED);//just to highlight that this is an error
                    errorText.setText("");
                    return;

                }
                if (strPaymentStatus.equalsIgnoreCase("")){
                    TextView errorText = (TextView)statusPaymentSpinner.getSelectedView();
                    errorText.setError("");
                    errorText.setTextColor(Color.RED);//just to highlight that this is an error
                    errorText.setText("");
                    return;

                }




            }



            //return;

                /*if (!statustype.equals("2")) {
                    if (TextUtils.isEmpty(operating_hrs)) {
                        Operatinghrs.setError("Please Enter Operating hours");
                        return;
                    }

               *//* if (TextUtils.isEmpty(tech_feed)) {
                    Techfeed.setError("Please Enter Technician Feedback");
                    return;
                }
                if (TextUtils.isEmpty(cus_feed)) {
                    Customerfeed.setError("Please Enter Customer Feedback");
                    return;
                }*//*

                    if (TextUtils.isEmpty(observation)) {
                        Observation.setError(Error1);
                        Observation.setHint(Error1);
                        return;
                    } else {
                        Observation.setError(null);
                    }

                    if (TextUtils.isEmpty(action)) {
                        Action.setError(Error2);
                        Action.setHint(Error2);
                        return;
                    } else {
                        Action.setError(null);
                    }
                }*/
               /* if (TextUtils.isEmpty(actioncode)) {
                    Action.setError("Please Select Action");
                    return;
                }*/

            /*for (int i = 0; i < newDataListList.size(); i++) {
                if (newDataListList.get(i).isSelected()) {
                    newDataListList.get(i).setBillable("1");
                }
                else {
                    newDataListList.get(i).setBillable("0");
                }
            }*/



        } catch (Exception e) {
            e.printStackTrace();
        }
        if (strPaymentMode.equalsIgnoreCase("Cheque")){

            if (strChequeNo.equalsIgnoreCase("")){
                ChecqueNo.setError("Enter Cheque No");
                return;
            }
            if (strChequeDate.equalsIgnoreCase("")){
                CheckDate.setError("Enter Check Date");
                return;
            }
            if (strbankbranch.equalsIgnoreCase("")){
                bankbranch.setError("Enter Bank Name");
                return;
            }

            if (strbranch.equalsIgnoreCase("")){
                branch.setError("Enter Branch");
                return;
            }

        }
        if (strPaymentMode.equalsIgnoreCase("NEFT")){

            if (strrefno.equalsIgnoreCase("")){
                refno.setError("Enter Ref No");
                return;
            }

        }

        if (description.equalsIgnoreCase("")){
            Description.setError("Enter Description");
            return;
        }
        if (tech_feed.equalsIgnoreCase("")){
            Techfeed.setError("Enter Tech feedback");
            return;
        }
        if (cus_feed.equalsIgnoreCase("")){
            Customerfeed.setError("Enter Customer feedback");
            return;
        }
        selectedItems1.clear();
        if(newDataListList.size()<=0){
            selectedItems1.add("");
        }else{
            for (int i = 0; i < newDataListList.size(); i++) {
                selectedItems1.add(newDataListList.get(i).getTitle()+","+newDataListList.get(i).getPrice()+","+newDataListList.get(i).getQuantity()+","+newDataListList.get(i).getItotal()+","+newDataListList.get(i).getFlag()+","+newDataListList.get(i).getBillable());

            }
            selectedItems1.size();
        }
        selectedItems2.clear();
        try {

            for (int i1 = 0; i1 < newInvoceLists.size(); i1++) {
                if (newInvoceLists.get(i1).getActionType().equals("Need to Change")){
                    selectedItems2.add(newInvoceLists.get(i1).getActionType()+","+
                            newInvoceLists.get(i1).getTitle()+","+
                            newInvoceLists.get(i1).getPrice()+","+
                            newInvoceLists.get(i1).getQuantity()+","+
                            newInvoceLists.get(i1).getItotal()+","+
                            newInvoceLists.get(i1).getBillable()+","+
                            newInvoceLists.get(i1).getMeasurement());
                }
            }


        }
        catch (Exception e) {
            e.printStackTrace();
        }

        selectedItems3.clear();
        try {

            for (int i1 = 0; i1 < newInvoceLists.size(); i1++) {
                if (newInvoceLists.get(i1).getActionType().equals("Changed Parts")){
                    selectedItems3.add(newInvoceLists.get(i1).getActionType()+","+
                            newInvoceLists.get(i1).getTitle()+","+
                            newInvoceLists.get(i1).getPrice()+","+
                            newInvoceLists.get(i1).getQuantity()+","+
                            newInvoceLists.get(i1).getItotal()+","+
                            newInvoceLists.get(i1).getBillable()+","+
                            newInvoceLists.get(i1).getMeasurement());
                }
            }


        }
        catch (Exception e) {
            e.printStackTrace();
        }

          /*  for (int index = 0; index < arrayList.size(); index++) {
                Log.d(TAG, "requestUploadSurvey: survey image " + index + "  " + arrayList.get(index));
                File file = new File(arrayList.get(index));
                RequestBody surveyBody = RequestBody.create(MediaType.parse("image/*"), file);
                surveyImagesParts[index] = MultipartBody.Part.createFormData("Images", file.getName(), surveyBody);
            }*/



            if (Helper.isConnected(this)) {
                ProgressDialog progress = new ProgressDialog(FieldServiceReport.this);
                progress.setTitle("Updating");
                progress.setMessage("Please wait job is updating...");
                progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
                progress.show();
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

                surveyImagesParts = new MultipartBody.Part[arrayList.size()];

                for (int index = 0; index < arrayList.size(); index++) {
                    Log.d(TAG, "requestUploadSurvey: survey image " + index + "  " + arrayList.get(index));
                    File file = new File(arrayList.get(index));
                    File  compressFile = Compressor.getDefault(getApplicationContext()).compressToFile(file);
                    RequestBody surveyBody = RequestBody.create(MediaType.parse("image/*"), compressFile);
                    surveyImagesParts[index] = MultipartBody.Part.createFormData("Images", compressFile.getName(), surveyBody);
                }


                    /*for (int index = 0; index < arrayList.size(); index++) {
                        //   Log.d(TAG, "requestUploadSurvey: survey image " + index + "  " + surveyModel.getPicturesList().get(index).getImagePath());
                        //String uriString = arrayList.get(index).toString();
                        //  String path = (arrayList.get(index));
                        File file = null;

                        file = new File(arrayList.get(index));



                        bmOptions = new BitmapFactory.Options();
                        //   bmOptions.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getAbsolutePath(), bmOptions);
                        int photoW = bmOptions.outWidth;
                        int photoH = bmOptions.outHeight;

                        // Determine how much to scale down the image
                        //  int scaleFactor = Math.min(photoW/targetW, photoH/targetH);

                        // Decode the image file into a Bitmap sized to fill the View
                        bmOptions.inJustDecodeBounds = false;
                        //   bmOptions.inSampleSize = scaleFactor << 1;
                        bmOptions.inPurgeable = true;
                        bitmap = BitmapFactory.decodeFile(file.getAbsolutePath(), bmOptions);

                        bos = new ByteArrayOutputStream();
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 50*//*ignored for PNG*//*, bos);



                        RequestBody surveyBody = RequestBody.create(MediaType.parse("image/*"), bos.toByteArray());
                        surveyImagesParts[index] = MultipartBody.Part.createFormData("Images", file.getName(), surveyBody);

                        bitmap.recycle();
                        bitmap = null;
                        bmOptions = null;
                        bos.flush();
                    }*/


                    // RequestBody filename = RequestBody.create(MediaType.parse("text/plain"), file.getName());
                    RequestBody uid = RequestBody.create(MediaType.parse("text/plain"), jobid);
                    // RequestBody uid1 = RequestBody.create(MediaType.parse("text/plain"), operating_hrs);
                    RequestBody uid2 = RequestBody.create(MediaType.parse("text/plain"), typeOfService);
                    RequestBody uid3 = RequestBody.create(MediaType.parse("text/plain"), description);
                    RequestBody uid4 = RequestBody.create(MediaType.parse("text/plain"), strservicecode);
                    RequestBody uid5 = RequestBody.create(MediaType.parse("text/plain"), actioncode);
                    RequestBody uid6 = RequestBody.create(MediaType.parse("text/plain"), statustype);
                    RequestBody uid7 = RequestBody.create(MediaType.parse("text/plain"), tech_feed);
                    RequestBody uid8 = RequestBody.create(MediaType.parse("text/plain"), cus_feed);
                    RequestBody uid9 = RequestBody.create(MediaType.parse("text/plain"), String.valueOf(latitude));
                    RequestBody uid10 = RequestBody.create(MediaType.parse("text/plain"), String.valueOf(longitude));

                    RequestBody uid11 = RequestBody.create(MediaType.parse("text/plain"), id);
                    RequestBody uid12 = RequestBody.create(MediaType.parse("text/plain"), st2);
                    RequestBody uid13 = RequestBody.create(MediaType.parse("text/plain"), st3);
                    RequestBody uid14 = RequestBody.create(MediaType.parse("text/plain"), st4);
                    RequestBody uid15 = RequestBody.create(MediaType.parse("text/plain"), st5);

                    RequestBody uid16 = RequestBody.create(MediaType.parse("text/plain"), st6);
                    RequestBody uid17 = RequestBody.create(MediaType.parse("text/plain"), st7);
                    RequestBody uid18 = RequestBody.create(MediaType.parse("text/plain"), st8);
                    RequestBody uid19 = RequestBody.create(MediaType.parse("text/plain"), st9);
                    RequestBody uid20 = RequestBody.create(MediaType.parse("text/plain"), st10);

                    RequestBody uid21 = RequestBody.create(MediaType.parse("text/plain"), st11);
                    RequestBody uid22 = RequestBody.create(MediaType.parse("text/plain"), st12);
                    RequestBody uid23 = RequestBody.create(MediaType.parse("text/plain"), st13);
                    RequestBody uid24 = RequestBody.create(MediaType.parse("text/plain"), st14);
                    RequestBody uid25 = RequestBody.create(MediaType.parse("text/plain"), st15);
                    RequestBody uid26 = RequestBody.create(MediaType.parse("text/plain"), st16);

                    RequestBody uid27 = RequestBody.create(MediaType.parse("text/plain"), manobse);
                    RequestBody uid28 = RequestBody.create(MediaType.parse("text/plain"), manact);


                    RequestBody uId1 = RequestBody.create(MediaType.parse("text/plain"), sd1);
                    RequestBody uId2 = RequestBody.create(MediaType.parse("text/plain"), sd2);
                    RequestBody uId3 = RequestBody.create(MediaType.parse("text/plain"), sd3);
                    RequestBody uId4 = RequestBody.create(MediaType.parse("text/plain"), sd4);
                    RequestBody uId5 = RequestBody.create(MediaType.parse("text/plain"), sd5);
                    RequestBody uId6 = RequestBody.create(MediaType.parse("text/plain"), sd6);

                    RequestBody uId7 = RequestBody.create(MediaType.parse("text/plain"), sd7);
                    RequestBody uId8 = RequestBody.create(MediaType.parse("text/plain"), sd8);
                    RequestBody uId9 = RequestBody.create(MediaType.parse("text/plain"), sd9);
                    RequestBody uId10 = RequestBody.create(MediaType.parse("text/plain"), sd10);
                    RequestBody uId11 = RequestBody.create(MediaType.parse("text/plain"), sd11);
                    RequestBody uId12 = RequestBody.create(MediaType.parse("text/plain"), sd12);

                    RequestBody uId13 = RequestBody.create(MediaType.parse("text/plain"), sd13);
                    RequestBody uId14 = RequestBody.create(MediaType.parse("text/plain"), sd14);
                    RequestBody uId15 = RequestBody.create(MediaType.parse("text/plain"), sd15);

                    RequestBody uId16 = RequestBody.create(MediaType.parse("text/plain"), Amount);
                    RequestBody uId17 = RequestBody.create(MediaType.parse("text/plain"), strBillNo);
                    RequestBody uId18 = RequestBody.create(MediaType.parse("text/plain"), strPaidAmount);
                    RequestBody uId19 = RequestBody.create(MediaType.parse("text/plain"), strDescription);
                    RequestBody uId20 = RequestBody.create(MediaType.parse("text/plain"), strPaymentMode);
                    RequestBody uId21 = RequestBody.create(MediaType.parse("text/plain"), strPaymentStatus);
                    RequestBody uId22 = RequestBody.create(MediaType.parse("text/plain"), strChequeNo);
                    RequestBody uId23 = RequestBody.create(MediaType.parse("text/plain"), strChequeDate);


                    RequestBody uId24 = RequestBody.create(MediaType.parse("text/plain"), ttin);
                    RequestBody uId25 = RequestBody.create(MediaType.parse("text/plain"), ttout);
                    RequestBody uId26 = RequestBody.create(MediaType.parse("text/plain"), tttot);


                    RequestBody uId27 = RequestBody.create(MediaType.parse("text/plain"), cr1);
                    RequestBody uId28 = RequestBody.create(MediaType.parse("text/plain"), cr2);
                    RequestBody uId29 = RequestBody.create(MediaType.parse("text/plain"), cr3);
                    RequestBody uId30 = RequestBody.create(MediaType.parse("text/plain"), cr4);
                    RequestBody uId31 = RequestBody.create(MediaType.parse("text/plain"), cr5);
                    RequestBody uId32 = RequestBody.create(MediaType.parse("text/plain"), cr6);


                    RequestBody uId33 = RequestBody.create(MediaType.parse("text/plain"), mcm1);
                    RequestBody uId34 = RequestBody.create(MediaType.parse("text/plain"), mcm2);
                    RequestBody uId35 = RequestBody.create(MediaType.parse("text/plain"), mcm3);
                    RequestBody uId36 = RequestBody.create(MediaType.parse("text/plain"), mcm4);

                    RequestBody uId37 = RequestBody.create(MediaType.parse("text/plain"), act);
                    RequestBody uId38 = RequestBody.create(MediaType.parse("text/plain"), mc);
                    RequestBody uId39 = RequestBody.create(MediaType.parse("text/plain"), machine111);

                   RequestBody n15 = RequestBody.create(MediaType.parse("text/plain"), strbankbranch);
                   RequestBody n17 = RequestBody.create(MediaType.parse("text/plain"), strbranch);
                   RequestBody n16 = RequestBody.create(MediaType.parse("text/plain"), strrefno);

                // List<MultipartBody.Part> descriptionList = new ArrayList<>();
                  //  descriptionList.add(MultipartBody.Part.createFormData("billist", String.valueOf(selectedItems1)));

                    API api = RestAdapter.getInstance().getRetrofit().create(API.class);

                    Call<ResponseBody> call = api.uploadFile(surveyImagesParts, uid, uid2, uid3, uid4, uid5, uid6, uid7, uid8, uid9,
                            uid10,uId16,selectedItems1,selectedItems2,selectedItems3,
                            uId17,uId18,uId19,uId20,uId21,uId22,uId23,uId24,uId25,uId26,uId27,uId28,uId29,uId30,uId31,uId32,uId33,uId34,uId35,uId36,uId37,uId38,uId39,n15,n17,n16,uid11);
                    call.enqueue(new Callback<ResponseBody>() {
                        @Override
                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                            progress.dismiss();
                            try {
                                if (response != null && response.body() != null) {
                                    progress.dismiss();
                                    String responseMessage = Helper.fromStream(response.body().byteStream());
                                    if (Helper.isValidJSONFormat(responseMessage)) {
                                        try {
                                            JSONObject jsonObject = new JSONObject(responseMessage);
                                            if (jsonObject.has("ReOpen")) {
                                                newDataListList.clear();
                                                newInvoceLists.clear();
                                                Toast.makeText(FieldServiceReport.this, "JOB status updated", Toast.LENGTH_LONG).show();
                                                setResult(RESULT_OK);
                                                finish();
                                            } else {
                                               // detailsDialog();
                                                newDataListList.clear();
                                                newInvoceLists.clear();
                                               suggestionDialog();
                                                progress.dismiss();
                                            }

                                        } catch (JSONException e) {
                                            newDataListList.clear();
                                            newInvoceLists.clear();
                                            e.printStackTrace();
                                        }
                                    }
                                } else {
                                    newDataListList.clear();
                                    newInvoceLists.clear();
                                    Toast.makeText(FieldServiceReport.this, "JOB status could not updated", Toast.LENGTH_LONG).show();
                                    progress.dismiss();
                                }
                                progress.dismiss();
                            } catch (Exception e) {
                                newDataListList.clear();
                                newInvoceLists.clear();
                                e.printStackTrace();
                            }
                        }
                        @Override
                        public void onFailure(Call<ResponseBody> call, Throwable t) {
                            progress.dismiss();
                            newDataListList.clear();
                            newInvoceLists.clear();
                            Toast.makeText(FieldServiceReport.this, "JOB status could not updated", Toast.LENGTH_LONG).show();
                        }
                    });


            } else {
                Helper.showAlert(this, "Internet is not connected");
            }

    }

    private void update1() {

        cr1 = BlackA3.getText().toString().trim();
        cr2 = BlackA4.getText().toString().trim();
        cr3 = ColourA3.getText().toString().trim();
        cr4 = ColourA4.getText().toString().trim();

           if(cr1.equalsIgnoreCase( "" )){
               cr1="0";
           }

        if(cr2.equalsIgnoreCase( "" )){
            cr2="0";
        }
        if(cr3.equalsIgnoreCase( "" )){
            cr3="0";
        }
        if(cr4.equalsIgnoreCase( "" )){
            cr4="0";
        }



        i=Integer.parseInt( cr1 )+Integer.parseInt( cr2 )+Integer.parseInt( cr3 )+Integer.parseInt( cr4 );
        cr6 = Long.toString(i);
        btt.setText( cr6 );
    }

    private void updateReopen(){

        String tech_feed = null;
        String cus_feed = null;
        String typeOfService= null;
        ArrayList<String> selectedItems1= new ArrayList<>();
        ArrayList<String> selectedItems2= new ArrayList<>();
        ArrayList<String> selectedItems3= new ArrayList<>();

            //   observation = Observation.getText().toString().trim();
            // String operating_hrs = Operatinghrs.getText().toString().trim();
            tech_feed = Techfeed.getText().toString().trim();
            tech_feed=tech_feed.replace("'"," ");
            tech_feed=tech_feed.replace(","," ");
            cus_feed = Customerfeed.getText().toString().trim();
            cus_feed=cus_feed.replace("'"," ");
            cus_feed=cus_feed.replace(","," ");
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
        String description = Description.getText().toString().trim();
        description=description.replace("'"," ");
        description=description.replace(","," ");

        if (tech_feed.equalsIgnoreCase("")){
            Techfeed.setError("Enter Tech feedback");
            return;
        }
        if (cus_feed.equalsIgnoreCase("")){
            Customerfeed.setError("Enter Customer feedback");
            return;
        }
        if (Helper.isConnected(this)) {

            ProgressDialog progress = new ProgressDialog(FieldServiceReport.this);
            progress.setTitle("Updating");
            progress.setMessage("Please wait job is updating...");
            progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
            progress.show();
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            Call<ResponseBody> call = api.ReopenJobs( jobid,selectedItems,Etotal,sSubject,stt1,stt2,stt3,stt4,stt5,stt6,stt7,stt8,id,tech_feed,cus_feed);
            call.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    progress.dismiss();

                    if (response != null && response.body() != null) {

                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        if (Helper.isValidJSONFormat(responseMessage)) {
                            try {
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                if (jsonObject.has("ReOpen")) {
                                    quotationList.clear();
                                    Toast.makeText(FieldServiceReport.this, "JOB status updated", Toast.LENGTH_LONG).show();
                                    //suggestionMailDialog();
                                    //setResult(RESULT_OK);
                                   // finish();
                                    sendMail();
                                } else {
                                    Toast.makeText(FieldServiceReport.this, "JOB couldn't updated", Toast.LENGTH_LONG).show();
                                }

                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }

                    } else {
                        Toast.makeText(FieldServiceReport.this, "JOB status could not updated", Toast.LENGTH_LONG).show();
                    }
                    progress.dismiss();
                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    progress.dismiss();
                    Toast.makeText(FieldServiceReport.this, "JOB status could not updated", Toast.LENGTH_LONG).show();
                }
            });


        } else {
            Helper.showAlert(this, "Internet is not connected");


        }
    }

    private  void getEstimId(String selection,String codeposition,String flag) {
        DataList datalistValue = new DataList(selection,codeposition,"0", "0", "0",flag,"0");
        EstimationList.add(datalistValue);
        smAdapter.notifyDataSetChanged();

    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1) {
            try {
                if (resultCode == Activity.RESULT_OK){

                    imagee.clear();

                    arrayList = (ArrayList<String>) data.getSerializableExtra("mylist");
                    for (int i=0; i<arrayList.size();i++){
                        ImageMV hi=new ImageMV(arrayList.get(i));
                        imagee.add(hi);
                    }
                  //  Toast.makeText(FieldServiceReport.this, "Size :"+ arrayList.size(), Toast.LENGTH_LONG).show();
                    mAdapter = new ImageAdapter(getApplicationContext(),null,imagee,2,this);
                    final LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
                    layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
                    recyclerView.setLayoutManager(layoutManager);
                    recyclerView.setAdapter(mAdapter);
                    ImageView.setVisibility(View.VISIBLE);

                }
                if (resultCode == Activity.RESULT_CANCELED) {
                    Toast.makeText(FieldServiceReport.this, "cancelled", Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        if (requestCode == 2) {
            selectedItems=null;

            try {
                if (resultCode == Activity.RESULT_OK){
                    newDataListList = data.getParcelableArrayListExtra("mylist1");
                    strservicecode = (String) data.getSerializableExtra("txt3");
                    actioncode = (String) data.getSerializableExtra("txt4");
                    manobse = (String) data.getSerializableExtra("txt1");
                    manact = (String) data.getSerializableExtra("txt2");
                    amount1 = (String) data.getSerializableExtra("txt5");
                    if(amount1.isEmpty()){
                        amount1="0";
                    }
                   // Toast.makeText(getApplicationContext(), amount1, Toast.LENGTH_SHORT).show();
                    smAdapter = new SimpleAdapter(getApplicationContext(),null,null,newDataListList,2,null,null);
                    final LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
                    layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
                    recyclerView1.setLayoutManager(layoutManager);
                    recyclerView1.setAdapter(smAdapter);
                    billView.setVisibility(View.VISIBLE);
                    if(Integer.parseInt(amount1)>0){

                        CustomerReceipts.setVisibility(View.VISIBLE);
                    }else{

                        CustomerReceipts.setVisibility(View.GONE);
                    }

                    //Toast.makeText(FieldSerciceReport.this, "Size :"+ newDataListList.get(0).getTitle(), Toast.LENGTH_LONG).show();
                    // Toast.makeText(FieldSerciceReport.this, "Size :"+ strservicecode, Toast.LENGTH_LONG).show();
                    // Toast.makeText(FieldSerciceReport.this, "Size :"+ actioncode, Toast.LENGTH_LONG).show();
                    //Toast.makeText(FieldSerciceReport.this, "Size :"+ manobse, Toast.LENGTH_LONG).show();
                    //Toast.makeText(FieldSerciceReport.this, "Size :"+ manact, Toast.LENGTH_LONG).show();
                   // ;
                    doTotal();
                   /* if (!Amount.equals("")){
                        if (Integer.parseInt(Amount)>0){
                            CustomerReceipts.setVisibility(View.VISIBLE);
                            TotalAmount.setText(Amount);
                            loadJobDatas();
                        }
                    }
                    else {
                        CustomerReceipts.setVisibility(View.GONE);
                    }*/

                }
                if (resultCode == Activity.RESULT_CANCELED) {
                    Toast.makeText(FieldServiceReport.this, "cancelled", Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        if (requestCode == 3) {
           // selectedItems=null;

            try {
                if (resultCode == Activity.RESULT_OK){
                    estimlayout.setVisibility(View.VISIBLE);
                    quotationList = data.getParcelableArrayListExtra("mylist2");
                    Etotal = (String) data.getSerializableExtra("totAmount");

                    sSubject = (String) data.getSerializableExtra("sSubject");
                   /* stt1 = (String) data.getSerializableExtra("st1");
                    stt2 = (String) data.getSerializableExtra("st2");
                    stt3 = (String) data.getSerializableExtra("st3");
                    stt4= (String) data.getSerializableExtra("st4");

                    stt5 = (String) data.getSerializableExtra("st5");
                    stt6 = (String) data.getSerializableExtra("st6");
                    stt7 = (String) data.getSerializableExtra("st7");
                    stt8 = (String) data.getSerializableExtra("st8");*/
                    stt1 = "test";
                    stt2 = "test";
                    stt3 = "test";
                    stt4= "test";
                    stt5 = "test";
                    stt6 = "test";
                    stt7 = "test";
                    stt8 = "test";

                    EtText.setText(String.valueOf(Etotal));
                    quotationAdapter = new QuotationAdapter(null,null,quotationList,2);
                    final LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
                    layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
                    recyclerView3.setLayoutManager(layoutManager);
                    recyclerView3.setAdapter(quotationAdapter);
                    quotationAdapter.notifyDataSetChanged();

                    doTotal();
                    //Toast.makeText(FieldSerciceReport.this, "Size :"+ newDataListList.get(0).getTitle(), Toast.LENGTH_LONG).show();

                }
                if (resultCode == Activity.RESULT_CANCELED) {
                    Toast.makeText(FieldServiceReport.this, "cancelled", Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
        if (requestCode == 21) {

            try {
                if (resultCode == Activity.RESULT_OK){
                    newInvoceLists = data.getParcelableArrayListExtra("mylist1");
                    amount2 = (String) data.getSerializableExtra("txt5");
                  // Toast.makeText(getApplicationContext(), amount2, Toast.LENGTH_SHORT).show();
                    newInvoiceAdapter = new NewInvoiceAdapter(getApplicationContext(),null,this,newInvoceLists,null,2);
                    final LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
                    layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
                    recyclerView3.setLayoutManager(layoutManager);
                    recyclerView3.setAdapter(newInvoiceAdapter);
                   // Toast.makeText(getApplicationContext(), newInvoceLists.get(0).getTitle(), Toast.LENGTH_SHORT).show();
                    //Toast.makeText(getApplicationContext(), newInvoceLists.get(0).get(), Toast.LENGTH_SHORT).show();
                    if(Integer.parseInt(amount2)>0){
                        billView.setVisibility(View.VISIBLE);
                    }else{
                        billView.setVisibility(View.GONE);
                    }
                    newInvoiceAdapter.notifyDataSetChanged();

                    doTotal();


                    /*newInvoiceAdapter = new NewInvoiceAdapter(getApplicationContext(),null,this,null,ChangedLists,3);
                    final LinearLayoutManager layoutManager1 = new LinearLayoutManager(getApplicationContext());
                    layoutManager1.setOrientation(LinearLayoutManager.HORIZONTAL);
                    recyclerView21.setLayoutManager(layoutManager1);
                    recyclerView21.setAdapter(newInvoiceAdapter);
                    billView.setVisibility(View.VISIBLE);
                    newInvoiceAdapter.notifyDataSetChanged();*/


                }
                if (resultCode == Activity.RESULT_CANCELED) {
                    Toast.makeText(FieldServiceReport.this, "cancelled", Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        if (requestCode == 112) {
            try {
                if (resultCode == Activity.RESULT_OK){
                    //  setResult(Activity.RESULT_OK);
                    //  finish();
                   // suggestionMailDialog();
                    sendMail();
                }
                if (resultCode == Activity.RESULT_CANCELED) {
                    finish();
                    startActivity(getIntent());
                    Toast.makeText(FieldServiceReport.this, "cancelled", Toast.LENGTH_LONG).show();
                }
            } catch (Exception e) {
                finish();
                startActivity(getIntent());
                e.printStackTrace();
            }

        }
    }

    private void doTotal() {

        if(amount1.isEmpty())
        {
            amount1="0";
            Amount=String.valueOf(Integer.parseInt(amount1)+Integer.parseInt(amount2));
        }else {
            Amount = String.valueOf(Integer.parseInt(amount1) + Integer.parseInt(amount2));
            //  Toast.makeText(getApplicationContext(), "hi", Toast.LENGTH_SHORT).show();
        }
       // Toast.makeText(getApplicationContext(), Amount, Toast.LENGTH_SHORT).show();

        if (!Amount.equals("")){
            if (Integer.parseInt(Amount)>0){
                CustomerReceipts.setVisibility(View.VISIBLE);
                TotalAmount.setText(Amount);
                loadJobDatas();
            }else{
                CustomerReceipts.setVisibility(View.GONE);
            }
        }
        else {
            CustomerReceipts.setVisibility(View.GONE);
        }
    }
    private void showMessageOKCancel(DialogInterface.OnClickListener okListener) {

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(FieldServiceReport.this);
        final androidx.appcompat.app.AlertDialog dialog = builder.setMessage("You need to grant access to Read External Storage")
                .setPositiveButton("OK", okListener)
                .setNegativeButton("Cancel", null)
                .create();

        dialog.setOnShowListener(new DialogInterface.OnShowListener() {
            @Override
            public void onShow(DialogInterface arg0) {
                dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE).setTextColor(
                        ContextCompat.getColor(FieldServiceReport.this, android.R.color.holo_blue_light));
                dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_NEGATIVE).setTextColor(
                        ContextCompat.getColor(FieldServiceReport.this, android.R.color.holo_red_light));
            }
        });

        dialog.show();

    }


    @Override
    public void onImageClick(String imageData, String imageCode) {
    }

    @Override
    public void onSumClick(int totalPrice) {
       // EtText.setText(String.valueOf(totalPrice));
        //Etotal=String.valueOf(totalPrice);
    }

    @Override
    public void onSumDoubleClick(double totalprice) {

    }

    @Override
    public void onNextActivity(boolean onnextactivity) {

    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

        Spinner spinner = (Spinner) parent;
        if (spinner.getId() == R.id.spinner) {
            try {
                String item = parent.getItemAtPosition(position).toString();
                paytype = item.toString();
                if (paytype.equals("Cheque")) {
                    cheqlayout.setVisibility(View.VISIBLE);
                    refno.setVisibility(View.GONE);
                    CheckDate.setVisibility(View.VISIBLE);
                    ChecqueNo.setVisibility(View.VISIBLE);
                    bankbranch.setVisibility(View.VISIBLE);
                    branch.setVisibility(View.VISIBLE);
                }
                else if (paytype.equals("NEFT")) {
                    cheqlayout.setVisibility(View.VISIBLE);
                    refno.setVisibility(View.VISIBLE);
                    CheckDate.setVisibility(View.GONE);
                    ChecqueNo.setVisibility(View.GONE);
                    bankbranch.setVisibility(View.GONE);
                    branch.setVisibility(View.GONE);

                }else {
                    cheqlayout.setVisibility(View.GONE);
                }


            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }


    private void loadJobDatas() {

                List<String> categories = new ArrayList<String>();
                //categories.add("");
                categories.add("Cash");
                categories.add("Cheque");
                categories.add("Wallet");
                categories.add("NEFT");
                categories.add("Online Banking");

                generateSpinner(categories, paymentSpinner);

                List<String> status = new ArrayList<String>();
                status.add("");
                status.add("Paid");
                status.add("Outstanding");
                generateSpinner(status, statusPaymentSpinner);

    }


    private void generateSpinner( List<String> items, Spinner spinner) {
        ArrayAdapter aa = new ArrayAdapter(this,R.layout.spinner_item, items);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(aa);
    }

    private void suggestionMailDialog(){

       // final String[] value1=getApplicationContext().getResources().getStringArray(R.array.page_status);
        AlertDialog.Builder builder=new AlertDialog.Builder(FieldServiceReport.this)
                //.setTitle("Request Email")
                .setMessage("Do u want to send Mail to Customer?");


        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
            @Override
            public void onClick(DialogInterface dialog, int which) {
                //  Toast.makeText(getApplicationContext(),""+selectionArray,Toast.LENGTH_SHORT).show();

                sendMail();


            }
        });

        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(FieldServiceReport.this, "JOB status updated", Toast.LENGTH_LONG).show();
                setResult(RESULT_OK);
                finish();

            }
        });

        AlertDialog alertDialog1 = builder.create();
        alertDialog1.show();

    }

    private void sendMail() {

        if (Helper.isConnected(this)) {
            ProgressDialog progress = new ProgressDialog(FieldServiceReport.this);
            progress.setTitle("Sending Mail");
            progress.setMessage("Please wait while sending mail...");
            progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
            progress.show();

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<ResponseBody> register = api.getReport("SendReport", jobid,id);
            register.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    progress.dismiss();
                    if (response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        try {
                            //JSONArray jsonArray = new JSONArray(responseMessage);
                            JSONObject jsonObject = new JSONObject(responseMessage);
                            //JSONObject techObj = jsonArray.getJSONObject(0);
                            if (jsonObject.has("Info")){
                                String result = jsonObject.getString("Info");
                                if (result.equals("true")){
                                    Toast.makeText(FieldServiceReport.this, "Mail Sent Sucessfully", Toast.LENGTH_LONG).show();
                                    setResult(RESULT_OK);
                                    finish();

                                }
                                else{
                                    //Toast.makeText(FieldServiceReport.this, "Please Enter Correct Otp", Toast.LENGTH_LONG).show();
                                    sendNameMail();

                                }


                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    } else {
                        finish();
                        startActivity(getIntent());
                        Toast.makeText(FieldServiceReport.this, "Please try again", Toast.LENGTH_LONG).show();
                    }

                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {

                    progress.dismiss();
                    finish();
                    startActivity(getIntent());
                    Helper.showAlert(FieldServiceReport.this, "Could not able to send, try again");

                }
            });

        } else {
            Helper.showAlert(this, "Internet is not connected");
        }



    }

    private void sendNameMail(){

        android.app.AlertDialog.Builder dialogBuilder = new android.app.AlertDialog.Builder(this);
        LayoutInflater inflater = this.getLayoutInflater();
        final View dialogView = inflater.inflate(R.layout.custom_details_dialog, null);
        dialogBuilder.setView(dialogView);

        final TextInputEditText dnm = (TextInputEditText) dialogView.findViewById(R.id.dname);
        final TextInputEditText dmob = (TextInputEditText) dialogView.findViewById(R.id.dmobile);


        dnm.setHint("Enter MailId");
        dnm.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        dmob.setVisibility(View.GONE);


        dialogBuilder.setTitle("Send Mail");
        dialogBuilder.setCancelable(false);

        //dialogBuilder.setMessage("Enter text below");
        dialogBuilder.setPositiveButton("Submit", null );

        dialogBuilder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int whichButton) {
                //pass
                dialog.dismiss();
            }
        });
      /* dialogBuilder.setNeutralButton("Cancel", new DialogInterface.OnClickListener() {
           public void onClick(DialogInterface dialog, int whichButton) {
               //pass
               //resendOtp();
               dialog.dismiss();
           }
       });*/
        android.app.AlertDialog b = dialogBuilder.create();
        b.show();
        b.setCanceledOnTouchOutside(false);
        b.setCancelable(false);
        b.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String getname = dnm.getText().toString();


                if( getname.isEmpty()){
                    // dmob.setError("Enter Name");
                    Toast.makeText(FieldServiceReport.this, "Enter valid Email", Toast.LENGTH_LONG).show();
                }
                else{
                    updateSendEmail(getname);

                }

            }
        });



    }

    private void updateSendEmail(String getname){

        if (Helper.isConnected(this)) {
            ProgressDialog progress = new ProgressDialog(FieldServiceReport.this);
            progress.setTitle("Sending Mail");
            progress.setMessage("Please wait while sending mail...");
            progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
            progress.show();

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<ResponseBody> register = api.getReportEmail("SendReport",getname,jobid,id);
            register.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    progress.dismiss();
                    if (response.body() != null) {
                        String responseMessage = Helper.fromStream(response.body().byteStream());
                        try {
                            //JSONArray jsonArray = new JSONArray(responseMessage);
                            JSONObject jsonObject = new JSONObject(responseMessage);
                            //JSONObject techObj = jsonArray.getJSONObject(0);
                            if (jsonObject.has("Info")){
                                String result = jsonObject.getString("Info");
                                if (result.equals("true")){
                                    Toast.makeText(FieldServiceReport.this, "Mail Sent Sucessfully", Toast.LENGTH_LONG).show();
                                    setResult(RESULT_OK);
                                    finish();

                                }
                                else{
                                    Toast.makeText(FieldServiceReport.this, "Please try again", Toast.LENGTH_LONG).show();

                                }


                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    } else {
                        Toast.makeText(FieldServiceReport.this, "Please try again", Toast.LENGTH_LONG).show();
                    }

                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    progress.dismiss();
                    Helper.showAlert(FieldServiceReport.this, "Could not able to send, try again");

                }
            });

        } else {
            Helper.showAlert(this, "Internet is not connected");
        }

    }
    private void update() {
        SimpleDateFormat format = new SimpleDateFormat("HH:mm");

        Date d1 = null;
        Date d2 = null;

        try
        {
            d1 = format.parse(a);
            d2 = format.parse(b);

            //in milliseconds
            long diff = d2.getTime() - d1.getTime();
            long diffMinutes = diff / (60 * 1000) % 60;
            long diffHours = diff / (60 * 60 * 1000) % 24;
            Log.e("test",diffHours + " hours, ");
            String diff1 = diffHours+"hrs" + ":" + diffMinutes+"min"; // updated value every1 second
            totaltime.setText(diff1);
        }
        catch (Exception e)
        {
            // TODO: handle exception
        }

    }
    @Override
    public void onBackPressed() {
        setResult(Activity.RESULT_OK);
        finish();
    }
}

