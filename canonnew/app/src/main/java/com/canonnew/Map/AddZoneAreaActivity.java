package com.canonnew.Map;

import android.app.Activity;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.Helper;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.ZoneModel;

import org.json.JSONException;
import org.json.JSONObject;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

import static com.canonnew.ui.BaseAppcompatActivty.hideLoading;
import static com.canonnew.ui.BaseAppcompatActivty.showLoadingDialog;

public class AddZoneAreaActivity extends AppCompatActivity {

    static TextView zone;
    static String[] Servicename;
    static String[] ServiceCode;
    public ServiceFragment s;
    public FragmentManager fm;
    public static String Servicevalue;
    EditText area, state;
    Retrofit mclient;
    Api mAPIInterface;
    static ZoneModel serviceList = new ZoneModel();
    static String zonecode = "", companycode = "", name2 = "", contact2 = "";
    Button add, add1;
    String sarea = "", sstate = "";
    String hi = "";

    String zon11 = "", state11 = "";
    TextView zoneorstate;

    LinearLayout zlayout, zblayout, slayout, sblayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_zone_area);
        zonelist();

        state = findViewById(R.id.addstate);
        zoneorstate = findViewById(R.id.addzoneorstate);
        zlayout = findViewById(R.id.addzonelayout);
        zblayout = findViewById(R.id.addzonebutton);
        slayout = findViewById(R.id.addstatelayout);
        sblayout = findViewById(R.id.addstatebutton);
        zon11 = getIntent().getExtras().getString("Zone_1");
        // state11 = getIntent().getExtras().getString("State_1");
        // Toast.makeText(getApplicationContext(),state11,Toast.LENGTH_LONG).show();

        if (zon11.equalsIgnoreCase("Zoneadd") || zon11.equalsIgnoreCase("")) {
            zoneorstate.setText("Add Zone");
            // Toast.makeText(getApplicationContext(),strMachineId1,Toast.LENGTH_LONG).show();
            zlayout.setVisibility(View.VISIBLE);
            zblayout.setVisibility(View.VISIBLE);
            slayout.setVisibility(View.GONE);
            sblayout.setVisibility(View.GONE);

        } else {
            zlayout.setVisibility(View.GONE);
            zblayout.setVisibility(View.GONE);
            slayout.setVisibility(View.VISIBLE);
            sblayout.setVisibility(View.VISIBLE);
        }

        if (zon11.equalsIgnoreCase("Stateadd") || zon11.equalsIgnoreCase("")) {

            // Toast.makeText(getApplicationContext(),strMachineId1,Toast.LENGTH_LONG).show();
            zoneorstate.setText("Add State");

            zlayout.setVisibility(View.GONE);
            zblayout.setVisibility(View.GONE);
            slayout.setVisibility(View.VISIBLE);
            sblayout.setVisibility(View.VISIBLE);

        } else {
            zlayout.setVisibility(View.VISIBLE);
            zblayout.setVisibility(View.VISIBLE);
            slayout.setVisibility(View.GONE);
            sblayout.setVisibility(View.GONE);

        }
        add = findViewById(R.id.add);
        add1 = findViewById(R.id.add1);
        area = findViewById(R.id.area);
        zone = findViewById(R.id.zone);
        zone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fm = getSupportFragmentManager();
                s = new ServiceFragment();
                s.show(getSupportFragmentManager(), "Best Players");

            }
        });


        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Toast.makeText(AddZoneAreaActivity.this, "add", Toast.LENGTH_SHORT).show();

                sarea = area.getText().toString().trim();
                if (sarea.isEmpty()) {
                    area.setError("Please Enter area");
                    return;
                } else {
                    area.setError(null);
                }

                hi = zone.getText().toString().trim();
                if (hi.equalsIgnoreCase("") || hi.equalsIgnoreCase("Select Zone")) {
                    zone.setError("Please Select Zone");
                    return;
                } else {
                    zone.setError(null);
                }
                update();
            }
        });


        add1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Toast.makeText(AddZoneAreaActivity.this, "add", Toast.LENGTH_SHORT).show();
                sstate = state.getText().toString().trim();
                if (sstate.isEmpty()) {
                    state.setError("Please Enter State");
                    return;
                } else {
                    state.setError(null);
                }
                updatestate();
            }
        });
    }


    public void zonelist() {
        showLoadingDialog(AddZoneAreaActivity.this);
        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        mAPIInterface.getzones("GetZones", id).enqueue(new Callback<ZoneModel>() {
            @Override
            public void onResponse(Call<ZoneModel> call, Response<ZoneModel> response) {
                // Toast.makeText(getContext(),response.body().getDrivers().get(0).getUsername().toString(),Toast.LENGTH_SHORT).show();
                hideLoading();
                try {
                    if (response.body() != null) {
                        serviceList = response.body();
                        if (serviceList.getZones() != null && serviceList.getZones().size() > 0) {
                            Servicename = new String[serviceList.getZones().size()];
                            ServiceCode = new String[serviceList.getZones().size()];


                            for (int i = 0; i < serviceList.getZones().size(); i++) {
                                Servicename[i] = serviceList.getZones().get(i).getZone();
                                // ServiceCode[i] = serviceList.getModels().get(i).getDescription();
                                //Toast.makeText(getContext(),response.body().getDrivers().get(0).getUsername().toString(),Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }

            @Override
            public void onFailure(Call<ZoneModel> call, Throwable t) {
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
                    print(Servicevalue);

                    dismiss();

                }
            });


            //SEARCH
            sv.setQueryHint("Select Zone..");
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

    public static void print(String name) {
        for (int i = 0; i < serviceList.getZones().size(); i++) {
            if (serviceList.getZones().get(i).getZone().equals(name)) {
                // Toast.makeText(this, ""+clientLists.get(0).getMachineDetails().get(i).getQuotationId(), Toast.LENGTH_LONG).show();
                zonecode = serviceList.getZones().get(i).getZoneCode();

            }
        }
        zone.setText(name);

    }


    private void update() {

        sarea = area.getText().toString();
        //Toast.makeText(getApplicationContext(), sarea, Toast.LENGTH_SHORT).show();
        showLoadingDialog(this);
        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);
        mAPIInterface.addarea("AddArea", sarea, zonecode, id).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.body() != null) {
                    String responseMessage = Helper.fromStream(response.body().byteStream());
                    try {
                        //JSONArray jsonArray = new JSONArray(responseMessage);
                        JSONObject jsonObject = new JSONObject(responseMessage);
                        //JSONObject techObj = jsonArray.getJSONObject(0);
                        if (jsonObject.has("Info")) {
                            String result = jsonObject.getString("Info");
                            Toast.makeText(AddZoneAreaActivity.this, result, Toast.LENGTH_LONG).show();

                            if (result.equalsIgnoreCase("true")) {
                                hideLoading();
                                setResult(Activity.RESULT_OK);
                                finish();
                                Toast.makeText(AddZoneAreaActivity.this, "Updated", Toast.LENGTH_LONG).show();


                            } else {
                                hideLoading();
                                //  Toast.makeText(AddZoneAreaActivity.this, result, Toast.LENGTH_LONG).show();

                                Toast.makeText(AddZoneAreaActivity.this, "Already Exist", Toast.LENGTH_LONG).show();
                            }
                        }
                    } catch (JSONException e) {
                        hideLoading();
                        Toast.makeText(AddZoneAreaActivity.this, "Please try again", Toast.LENGTH_LONG).show();

                        e.printStackTrace();
                    }
                } else {
                    hideLoading();
                    Toast.makeText(AddZoneAreaActivity.this, "Please try again", Toast.LENGTH_LONG).show();
                }


            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                hideLoading();
                Toast.makeText(getApplicationContext(), "Please try again", Toast.LENGTH_SHORT).show();
            }
        });
    }


    private void updatestate() {


        sstate = state.getText().toString();
        //Toast.makeText(getApplicationContext(), sstate, Toast.LENGTH_SHORT).show();


        showLoadingDialog(this);
        mclient = Client.getClient();
        mAPIInterface = mclient.create(Api.class);
        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        mAPIInterface.updatestate("AddState", sstate, id).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.body() != null) {
                    String responseMessage = Helper.fromStream(response.body().byteStream());
                    try {
                        //JSONArray jsonArray = new JSONArray(responseMessage);
                        JSONObject jsonObject = new JSONObject(responseMessage);
                        //JSONObject techObj = jsonArray.getJSONObject(0);
                        if (jsonObject.has("Info")) {
                            String result = jsonObject.getString("Info");
                            Toast.makeText(AddZoneAreaActivity.this, result, Toast.LENGTH_LONG).show();

                            if (result.equalsIgnoreCase("true")) {
                                hideLoading();
                                setResult(Activity.RESULT_OK);
                                finish();
                                Toast.makeText(AddZoneAreaActivity.this, "Updated", Toast.LENGTH_LONG).show();


                            } else {
                                hideLoading();
                                //  Toast.makeText(AddZoneAreaActivity.this, result, Toast.LENGTH_LONG).show();

                                Toast.makeText(AddZoneAreaActivity.this, "Already Exist", Toast.LENGTH_LONG).show();
                            }
                        }
                    } catch (JSONException e) {
                        hideLoading();
                        Toast.makeText(AddZoneAreaActivity.this, "Please try again", Toast.LENGTH_LONG).show();

                        e.printStackTrace();
                    }
                } else {
                    hideLoading();
                    Toast.makeText(AddZoneAreaActivity.this, "Please try again", Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                hideLoading();
                Toast.makeText(getApplicationContext(), "Please try again", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
