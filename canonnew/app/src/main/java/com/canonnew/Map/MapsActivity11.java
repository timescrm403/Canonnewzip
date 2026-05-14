package com.canonnew.Map;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.FragmentActivity;
import androidx.core.content.ContextCompat;

import android.text.Html;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;


import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.PreferenceKeys;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

//import com.maduraiairsystems.R;


public class MapsActivity11 extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    Api mApi;
    Retrofit mclient;
    int j, k;
    TextView nameid;
    String empid,name="", designation = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps11);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
        MarkerOptions place1 = new MarkerOptions().position(new LatLng(27.658143, 85.3199503)).title("loc1");
        MarkerOptions place2 = new MarkerOptions().position(new LatLng(27.667419, 85.3208583)).title("loc1");
        empid = getIntent().getExtras().getString("empid");
        name = getIntent().getExtras().getString("name");
        designation = getIntent().getExtras().getString("designation");
        nameid=findViewById(R.id.nameid);
        nameid.setText(name);


    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            mMap.setMyLocationEnabled(true);
        }

       /* if(mMap!=null){

            mMap.setInfoWindowAdapter(new GoogleMap.InfoWindowAdapter() {
                @Override
                public View getInfoWindow(Marker marker) {
                    return null;
                }

                @Override
                public View getInfoContents(Marker marker) {
                    View row=getLayoutInflater().inflate(R.layout.snipet,null);
                    TextView t1=(TextView)row.findViewById(R.id.time);
                    TextView t2=(TextView)row.findViewById(R.id.address );

                    return row;
                }
            });


        }*/

        //String empid = "1034"; /*getIntent().getExtras().getString("empid");*/
        mclient = Client.getClient();
        mApi = mclient.create(Api.class);
        //Toast.makeText(getApplicationContext(),empid,Toast.LENGTH_SHORT).show();

        String id = AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        mApi.registerClient("GetTimeLine", empid, id).enqueue(new Callback<ShowModel>() {

            @Override
            public void onResponse(Call<ShowModel> call, Response<ShowModel> response) {


                try {
                    j = response.body().getList().size();
                    k = j;
                    int i;

                    for (i = 0; i < k - 1; i++) {
                        int a = k - 1;
                        int b = i;

                        String last1 = response.body().getList().get(i).getLatlan().toString();
                        String last2 = response.body().getList().get(i + 1).getLatlan().toString();
                        String time = response.body().getList().get(i).getTime().toString();
                        String time1 = response.body().getList().get(i + 1).getTime().toString();
                        String address2 = response.body().getList().get(i).getaddress().toString();
                        String address3 = response.body().getList().get(i + 1).getaddress().toString();
                        String[] latlong = last1.split(",");
                        String[] latlong1 = last2.split(",");


                        double latitude = Double.parseDouble(latlong[0]);
                        double longitude = Double.parseDouble(latlong[1]);
                        double latitude1 = Double.parseDouble(latlong1[0]);
                        double longitude1 = Double.parseDouble(latlong1[1]);

                        float zoomLevel1 = 14.0f;

                        LatLng location = new LatLng(latitude, longitude);
                        LatLng location1 = new LatLng(latitude1, longitude1);


                        mMap.addMarker(new MarkerOptions().position(location).snippet(time + "\n" + address2).icon(BitmapDescriptorFactory.fromResource(R.drawable.dot)));
                        mMap.addMarker(new MarkerOptions().position(location1).snippet(time1 + "\n" + address3).icon(BitmapDescriptorFactory.fromResource(R.drawable.dot)));
                        if (i == 0) {
                            mMap.addMarker(new MarkerOptions().position(location).snippet(time + "\n" + address2).icon(BitmapDescriptorFactory.fromResource(R.drawable.dots)));
                            mMap.addMarker(new MarkerOptions().position(location1).snippet(time1 + "\n" + address3).icon(BitmapDescriptorFactory.fromResource(R.drawable.dot)));
                        }
                        if (i == (k - 2)) {
                            mMap.addMarker(new MarkerOptions().position(location).snippet(time + "\n" + address2).icon(BitmapDescriptorFactory.fromResource(R.drawable.dot)));
                            mMap.addMarker(new MarkerOptions().position(location1).snippet(time1 + "\n" + address3).icon(BitmapDescriptorFactory.fromResource(R.drawable.dote)));
                        }

                        mMap.setInfoWindowAdapter(new GoogleMap.InfoWindowAdapter() {
                            @Override
                            public View getInfoWindow(Marker marker) {
                                return null;
                            }

                            @Override
                            public View getInfoContents(Marker marker) {
                                View row = getLayoutInflater().inflate(R.layout.snipet, null);

                                TextView t1 = (TextView) row.findViewById(R.id.time);
                                TextView t2 = (TextView) row.findViewById(R.id.address);
                                t1.setText(marker.getSnippet());
                                return row;
                            }
                        });
                        MarkerOptions place1 = new MarkerOptions().position(location);
                        MarkerOptions place2 = new MarkerOptions().position(location1);
                        Polyline line = mMap.addPolyline(new PolylineOptions()
                                .add(new LatLng(latitude, longitude), new LatLng(latitude1, longitude1))
                                .width(10)
                                .color(Color.BLUE));


                        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, zoomLevel1));

                    }
                } catch (NullPointerException e) {
                    e.printStackTrace();
                }
            }


            @Override
            public void onFailure(Call<ShowModel> call, Throwable t) {
                //hideLoading();
                Toast.makeText(getApplicationContext(), Html.fromHtml("<font color='#e3f2fd' ><b>" + "This " + designation + " is not logged on " + "</b></font>"), Toast.LENGTH_LONG).show();
                // bt.setEnabled(true);
            }
        });


    }

    protected Marker createMarker(double latitude, double longitude) {

        return mMap.addMarker(new MarkerOptions()
                .position(new LatLng(latitude, longitude))
                .anchor(0.5f, 0.5f));
    }
}