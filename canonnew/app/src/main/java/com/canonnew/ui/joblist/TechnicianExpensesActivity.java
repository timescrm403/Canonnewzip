package com.canonnew.ui.joblist;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.graphics.Color;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.Amount;
import com.canonnew.model.ExpensesListTech;
import com.canonnew.model.TechnicianExpenseList;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class TechnicianExpensesActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener  {

    private  TextView Empname,Date,AdvAmount,Availablebalance,expensetitle;
    private  Spinner TransactionType,AdvanceExpenses;
    private  EditText Amount,Description;
    private  Button Update;
    String date,advAmount;
    private  List<TechnicianExpenseList> technicianExpenseLists = new ArrayList<>();
    TechnicianExpenseAdapter mdapter;
    RecyclerView recyclerView;
    LinearLayout linearAdvanceExpenses;
    private ExpensesListTech expensesListTech;
    private Amount amountlist;
    public String ExpenseId ="",strCommittedDate,expdescription;
    final Calendar myCalendar = Calendar.getInstance();
    EditText des;
    Toolbar t1;
    //String expdescription;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_technician_expenses);
        //expdescription=description.getText().toString();

        init();
    }

    private void init() {

        Empname=(TextView)findViewById(R.id.empname);
        Date=(TextView)findViewById(R.id.date_id);
        AdvAmount=(TextView)findViewById(R.id.advanceamount);
        Availablebalance=(TextView)findViewById(R.id.availablebalance);

        TransactionType=(Spinner) findViewById(R.id.transactiontype);
        AdvanceExpenses=(Spinner)findViewById(R.id.advanceexpenses);
        TransactionType.setOnItemSelectedListener(this);
        AdvanceExpenses.setOnItemSelectedListener(this);

        t1 =  findViewById(R.id.toolbar);
        t1.setTitle("");
        setSupportActionBar(t1);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);

        Update=(Button) findViewById(R.id.update_id);
        Update.setOnClickListener(this);
        final Calendar c = Calendar.getInstance();

        expensetitle=(TextView)findViewById(R.id.expensetitle);
        des=findViewById(R.id.description);

        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
        date = df.format(c.getTime());

        if (AppPreferences.getBooleanValue(TechnicianExpensesActivity.this, PreferenceKeys.keyisSales)){
            expensetitle.setText("Sales Expense");
        }
        else {
            expensetitle.setText(" Service Expense");

        }

        Empname.setText(AppPreferences.getStringValue(this, PreferenceKeys.keyIsName));
        Date.setText(date);
        strCommittedDate=Date.getText().toString();



        DatePickerDialog.OnDateSetListener date = new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                // TODO Auto-generated method stub
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "MM/dd/yy"; //In which you need put here
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.UK);
                Date.setText(sdf.format(myCalendar.getTime()));
                strCommittedDate = Date.getText().toString();
            }

        };
        Date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(TechnicianExpensesActivity.this, date, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });



        getdata();

        linearAdvanceExpenses=(LinearLayout)findViewById(R.id.linearAdvanceExpenses);
        linearAdvanceExpenses.setVisibility(View.GONE);

        recyclerView=(RecyclerView)findViewById(R.id.Recyler_View);
       // recyclerView.setOnScrollListener(MyScrollListener);
        mdapter = new TechnicianExpenseAdapter(technicianExpenseLists);
        final LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(mdapter);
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

    private void loadSpinner(){

        List<String> items = new ArrayList<String>();
        items.add("");
        items.add("Debitor");
        items.add("Creditor");
        generateSpinner(items, TransactionType);


        if (expensesListTech != null) {

            if (expensesListTech.getExpensesList().get(0).getAdvanceExpenses() != null) {
                // String[] items = new String[admin.getTechnicationList().size()];
                List<String> items1 = new ArrayList<String>();
                items1.add("");
                for (int i = 0; i < expensesListTech.getExpensesList().size(); i++) {
                    items1.add(expensesListTech.getExpensesList().get(i).getAdvanceExpenses());

                }
                generateSpinner(items1, AdvanceExpenses);
            }
        }


    }

    private void generateSpinner( List<String> items, Spinner spinner) {
        ArrayAdapter<String> aa = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, items) {

                @Override
                public boolean isEnabled ( int position){
                if (position == 6) {
                    // Disable the second item from Spinner
                    return false;
                } else {
                    return true;
                }
            }

                @Override
                public View getDropDownView ( int position, View convertView,
                    ViewGroup parent){
                View view = super.getDropDownView(position, convertView, parent);
                TextView tv = (TextView) view;
                if (position == 6) {
                    // Set the disable item text color

                    tv.setTextColor(Color.GRAY);



                } else {
                    tv.setTextColor(Color.BLACK);
                }
                return view;
            }


                    };

        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(aa);
    }

    private void getdata() {

        if (Helper.isConnected(TechnicianExpensesActivity.this)) {
            showLoadingDialog(this);

            API api = RestAdapter.getInstance().getRetrofit().create(API.class);
            String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

            Call<ExpensesListTech> register = api.getAdvanceExpenseList("GetAdvanceExpensesList",id);
            register.enqueue(new Callback<ExpensesListTech>() {
                @Override
                public void onResponse(Call<ExpensesListTech> call, Response<ExpensesListTech> response) {
                    if (response.body()!=null){
                        expensesListTech=response.body();
                        loadSpinner();
                    }
                }

                @Override
                public void onFailure(Call<ExpensesListTech> call, Throwable t) {

                    Helper.showAlert(TechnicianExpensesActivity.this, "Could not able to fetch Machine details");

                }

            });

            API api1 = RestAdapter.getInstance().getRetrofit().create(API.class);

            Call<Amount> register1 = api1.getTechAdvanceAmount("GetTechAdvanceAmount",AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId),id);
            register1.enqueue(new Callback<Amount>() {
                @Override
                public void onResponse(Call<Amount> call, Response<Amount> response) {
                    hideLoading();
                    if (response.body()!=null){
                        amountlist=response.body();
                        if(amountlist.getAdvanceAmount().get(0).getTotalAmountInHand()==""){
                            AdvAmount.setText("0");
                        }
                        AdvAmount.setText(""+amountlist.getAdvanceAmount().get(0).getTotalAmountInHand());
                        //AdvAmount.setText("100");


                    }

                }

                @Override
                public void onFailure(Call<Amount> call, Throwable t) {
                    hideLoading();
                    AdvAmount.setText("0");
                    Helper.showAlert(TechnicianExpensesActivity.this, t.getMessage());

                }

            });


            hideLoading();


        } else {
            Helper.showAlert(TechnicianExpensesActivity.this, "Internet is not connected");
        }
    }


    private void update() {
        expdescription=des.getText().toString();
        expdescription=expdescription.replace("'"," ");
        expdescription=expdescription.replace("-"," ");
        String jobid="";

        if (validate()) {

            ArrayList<String> ExpenseList = new ArrayList<String>();

            for (int i=0;i<technicianExpenseLists.size();i++){
                ExpenseList.add(technicianExpenseLists.get(i).getexpenseId()+","+technicianExpenseLists.get(i).getamount());

            }

         //  Toast.makeText(getApplicationContext(),expdescription,Toast.LENGTH_LONG).show();


            if (Helper.isConnected(TechnicianExpensesActivity.this)) {

                showLoadingDialog(this);
                String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

                API api = RestAdapter.getInstance().getRetrofit().create(API.class);
                Call<ResponseBody> register = api.updateTechExpense(ExpenseList,AppPreferences.getStringValue(this, PreferenceKeys.keyEmpId),strCommittedDate,expdescription,jobid,id);
                register.enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        hideLoading();
                        Toast.makeText(TechnicianExpensesActivity.this, "Updated ", Toast.LENGTH_LONG).show();

                        if (response != null && response.body() != null) {

                            String responseMessage = Helper.fromStream(response.body().byteStream());
                            try {
                                //JSONArray jsonArray = new JSONArray(responseMessage);
                                JSONObject jsonObject = new JSONObject(responseMessage);
                                //JSONObject techObj = jsonArray.getJSONObject(0);
                                if (jsonObject.has("Info")) {
                                    String result = jsonObject.getString("Info");
                                    if (result.equals("true")) {
                                        hideLoading();

                                        Toast.makeText(TechnicianExpensesActivity.this, "Updated ", Toast.LENGTH_LONG).show();
                                        getdata();
                                        linearAdvanceExpenses.setVisibility(View.GONE);
                                        technicianExpenseLists.clear();
                                        mdapter.notifyDataSetChanged();


                                    } else {
                                        hideLoading();
                                        Toast.makeText(TechnicianExpensesActivity.this, "Please Try again", Toast.LENGTH_LONG).show();

                                    }

                                }
                            } catch (JSONException e) {
                                hideLoading();
                                e.printStackTrace();
                            }


                        }
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        hideLoading();
                        Helper.showAlert(TechnicianExpensesActivity.this, "Could not able to fetch Machine details");

                    }
                });


            } else {
                Helper.showAlert(TechnicianExpensesActivity.this, "Internet is not connected");
            }

        }



    }

    @Override
    public void onClick(View v) {

        switch (v.getId()){
            case R.id.update_id:
                int total=0;
                advAmount=AdvAmount.getText().toString();
                for (int i=0;i<technicianExpenseLists.size();i++){

                    total=total+Integer.parseInt(technicianExpenseLists.get(i).getamount());
                }
               // Toast.makeText(getApplicationContext(), String.valueOf(total), Toast.LENGTH_SHORT).show();
                if (technicianExpenseLists.size()<=0){
                    Toast.makeText(getApplicationContext(),"Choose Expense",Toast.LENGTH_SHORT).show();
                    return;
                }
                else if(Integer.parseInt(advAmount)<=0||total>Integer.parseInt(advAmount)) {
                    Toast.makeText(getApplicationContext(),"Enter Correct Price",Toast.LENGTH_SHORT).show();
                    return;
                   //Toast.makeText(getApplicationContext(),"Advance Amount is less than zero",Toast.LENGTH_SHORT).show();
                }else {
                    update();
                }

                 break;

            default:
                break;

        }



    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

        Spinner spinner = (Spinner) parent;

        if (spinner.getId() == R.id.transactiontype) {
            String title = parent.getItemAtPosition(position).toString();

            if (title.equals("")){
                return;
            }else {
                passdata(title);
            }

        }

        if (spinner.getId() == R.id.advanceexpenses) {

            String title = parent.getItemAtPosition(position).toString();

            if (title.equals("")){
                return;
            }else {
                passData1(title);
            }

        }

    }

    private void passdata(String title) {

        if (title.equals("Debitor")){
            linearAdvanceExpenses.setVisibility(View.VISIBLE);
            technicianExpenseLists.clear();
            mdapter.notifyDataSetChanged();

        }
        else {
            linearAdvanceExpenses.setVisibility(View.GONE);
            technicianExpenseLists.clear();
            mdapter.notifyDataSetChanged();
            passData1("Return Amount to Company");
        }


    }

    private void passData1(String title){

        ExpenseId="";

        if (!technicianExpenseLists.isEmpty()){

            for (int i=0;i<technicianExpenseLists.size();i++){
                if (technicianExpenseLists.get(i).title.equals(title)){
                    Toast.makeText(getApplicationContext(),"Already Added",Toast.LENGTH_LONG).show();
                    return;
                }
            }

            for (int i=0;i<expensesListTech.getExpensesList().size();i++){
                if (expensesListTech.getExpensesList().get(i).getAdvanceExpenses().equals(title)){
                    ExpenseId=expensesListTech.getExpensesList().get(i).getAdvExpId().toString();

                }
            }

                TechnicianExpenseList technicianExpenseList = new TechnicianExpenseList(title,"0","",ExpenseId);
                technicianExpenseLists.add(technicianExpenseList);
                mdapter.notifyDataSetChanged();
                recyclerView.scrollToPosition(mdapter.getItemCount() - 1);
                Toast.makeText(getApplicationContext(),"Added",Toast.LENGTH_LONG).show();


        }
        else {

            for (int i=0;i<expensesListTech.getExpensesList().size();i++){

                if (expensesListTech.getExpensesList().get(i).getAdvanceExpenses().equals(title)){
                    ExpenseId=expensesListTech.getExpensesList().get(i).getAdvExpId().toString();

                }
            }



            TechnicianExpenseList technicianExpenseList = new TechnicianExpenseList(title,"0","",ExpenseId);
            technicianExpenseLists.add(technicianExpenseList);
            mdapter.notifyDataSetChanged();
            recyclerView.scrollToPosition(mdapter.getItemCount() - 1);
            Toast.makeText(getApplicationContext(),"Added",Toast.LENGTH_LONG).show();
        }


    }

    public boolean validate(){



        for (int i=0;i<technicianExpenseLists.size();i++){

            if (technicianExpenseLists.get(i).getamount().equals("0") || technicianExpenseLists.get(i).getamount().equals("")){
                Toast.makeText(getApplicationContext(),"Enter Price",Toast.LENGTH_LONG).show();

                return false;
            }
            else {
                return true;
            }

        }
        return false;


    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    public class MyScrollListener implements AbsListView.OnScrollListener {

        @Override
        public void onScroll(AbsListView view, int firstVisibleItem,
                             int visibleItemCount, int totalItemCount) {
            // do nothing
        }

        @Override
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (SCROLL_STATE_TOUCH_SCROLL == scrollState) {
                View currentFocus = getCurrentFocus();
                if (currentFocus != null) {
                    currentFocus.clearFocus();
                }
            }
        }

    }

    public class TechnicianExpenseAdapter extends RecyclerView.Adapter<TechnicianExpensesActivity.TechnicianExpenseAdapter.MyViewHolder> {

        // private List<Movie> moviesList;
        private  List<TechnicianExpenseList> technicianExpenseLists = new ArrayList<>();

        public class MyViewHolder extends RecyclerView.ViewHolder {
            public TextView txt1;
            EditText edt1,edt2;
            ImageView img1;

            public MyViewHolder(View view) {
                super(view);
                txt1 = (TextView) view.findViewById(R.id.title);

                edt1=(EditText)view.findViewById(R.id.amount);


                img1=(ImageView)view.findViewById(R.id.remove_list);

                edt1.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        technicianExpenseLists.get(getAdapterPosition()).setamount(edt1.getText().toString());
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {
                    }
                });




            }
        }


        public TechnicianExpenseAdapter( List<TechnicianExpenseList> technicianExpenseLists) {
            this.technicianExpenseLists=technicianExpenseLists;

        }

        @Override
        public TechnicianExpensesActivity.TechnicianExpenseAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View itemView = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.technician_expense_list_row, parent, false);
            return new TechnicianExpensesActivity.TechnicianExpenseAdapter.MyViewHolder(itemView);
        }

        @Override
        public void onBindViewHolder(TechnicianExpensesActivity.TechnicianExpenseAdapter.MyViewHolder holder, int position) {
            holder.txt1.setText(technicianExpenseLists.get(position).gettitle());

            holder.edt1.setText(technicianExpenseLists.get(position).getamount());

            holder.img1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                   // onImageClickListener.onImageClick(dataListList.get(position).getTitle().toString(),dataListList.get(position).getCodePos());

                    technicianExpenseLists.remove(position);

                    holder.edt1.clearFocus();


                    notifyItemRemoved(position);


                    notifyItemRangeChanged(position,technicianExpenseLists.size());


                }
            });

        }

        @Override
        public int getItemCount() {

            return technicianExpenseLists.size();

        }

        @Override
        public int getItemViewType(int position) {
            return position;
        }

    }


}


/*@Override
 public boolean isEnabled(int position){
 if(position == 2)
 {
 //Disable the third item of spinner.
 return false;
 }
 else
 {
 return true;
 }
 }

 @Override
 public View getDropDownView(int position, View convertView,ViewGroup parent)
 {
 View spinnerview = super.getDropDownView(position, convertView, parent);

 TextView spinnertextview = (TextView) spinnerview;

 if(position == 2) {

 //Set the disable spinner item color fade .
 spinnertextview.setTextColor(Color.parseColor("#bcbcbb"));
 }
 else {

 spinnertextview.setTextColor(Color.WHITE);

 }
 return spinnerview;
 }
 };

 arrayadapter.setDropDownViewResource(R.layout.spinner_item_textview);

 spinner.setAdapter(arrayadapter);


 }*/


/*/*int totalPrice = 0;

        for (int i = 0; i<technicianExpenseLists.size(); i++)
        {
            totalPrice += Integer.parseInt(technicianExpenseLists.get(i).getamount());
        }

        if (totalPrice >Integer.parseInt(advAmount)){
            Toast.makeText(getApplicationContext(),"Enter Valid Amount",Toast.LENGTH_LONG).show();
            return;

        }*/

//String[] ExpenseList;*/