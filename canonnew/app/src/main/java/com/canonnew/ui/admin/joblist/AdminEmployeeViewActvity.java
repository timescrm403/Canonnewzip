package com.canonnew.ui.admin.joblist;

import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.core.content.ContextCompat;
import android.os.Bundle;
import android.widget.Toast;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.GetTechniciansLocation;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.Manifest.permission.ACCESS_FINE_LOCATION;

public class AdminEmployeeViewActvity extends FragmentActivity implements OnMapReadyCallback,GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    public GoogleMap googleMap;
    Marker mCurrLocationMarker;
    private Double Latitude = 0.00;
    GoogleApiClient mGoogleApiClient;
    private Double Longitude = 0.00;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_employee_view_actvity);


        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.googleMap);
        mapFragment.getMapAsync(this);
        getAllTechnicians();
       /* googleMap = ((SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.googleMap));
        mapFragment.getMapAsync(this);*/

    }
    @Override
    public void onMapReady(GoogleMap googleMap1) {
        googleMap = googleMap1;
        googleMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);

        //Initialize Google Play Services
        if (android.os.Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(this, ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED) {

                googleMap.setMyLocationEnabled(true);
            }
        } else {

            googleMap.setMyLocationEnabled(true);
        }
    }

    /*  protected synchronized void buildGoogleApiClient() {
          mGoogleApiClient = new GoogleApiClient.Builder(this)
                  .addConnectionCallbacks(this)
                  .addOnConnectionFailedListener(this)
                  .addApi(LocationServices.API)
                  .build();
          mGoogleApiClient.connect();
      }
  */
    private void getAllTechnicians() {

        API api = RestAdapter.getInstance().getRetrofit().create(API.class);
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        Call<GetTechniciansLocation> call = api.getTechnicianLocations("GetTechLocations",id);
        call.enqueue(new Callback<GetTechniciansLocation>() {
            @Override
            public void onResponse(Call<GetTechniciansLocation> call, Response<GetTechniciansLocation> response) {
                try {
                    if (response.body() != null) {
                        response.body().getLocations();

                        for(int i=0;i<=response.body().getLocations().size();i++){
                            String name=response.body().getLocations().get(i).getEmpname().toString();
                            Latitude = Double.parseDouble(response.body().getLocations().get(i).getLatitude().toString());

                            Longitude = Double.parseDouble(response.body().getLocations().get(i).getLongitude().toString());
                            MarkerOptions marker = new MarkerOptions().position(new LatLng(Latitude, Longitude)).title(name);

                            marker.icon(BitmapDescriptorFactory
                                    .defaultMarker(BitmapDescriptorFactory.HUE_GREEN));

                            googleMap.addMarker(marker);
                            //  createMarker(Latitude, Longitude,name);
                           /* LatLng coordinate = new LatLng(Latitude, Longitude);

                            googleMap.setMapType(com.google.android.gms.maps.GoogleMap.MAP_TYPE_HYBRID);

                            googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(coordinate, 17));
                           // MarkerOptions marker = new MarkerOptions().position(new LatLng(Latitude, Longitude)).title(name);
                            MarkerOptions markerOptions = new MarkerOptions();
                            markerOptions.position(coordinate);
                            markerOptions.title(name);
                            markerOptions.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_MAGENTA));

                           // marker.icon(BitmapDescriptorFactory.fromResource(R.drawable.marker));

                           // googleMap.addMarker(markerOptions);
                            mCurrLocationMarker = googleMap.addMarker(markerOptions);
                            googleMap.setMaxZoomPreference(20);

                            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(coordinate, 17.0f));*/
                            //latitude= Double.valueOf(response.body().getLocations().get(i).getLatitude().toString());
                            // longitude= Double.valueOf(response.body().getLocations().get(i).getLongitude().toString());
                            // Toast.makeText(getApplicationContext(),name,Toast.LENGTH_SHORT).show();
                        }
                        Latitude = Double.parseDouble(response.body().getLocations().get(0).getLatitude().toString());

                        Longitude = Double.parseDouble(response.body().getLocations().get(0).getLongitude().toString());

                        LatLng coordinate = new LatLng(Latitude, Longitude);

                        googleMap.setMapType(com.google.android.gms.maps.GoogleMap.MAP_TYPE_HYBRID);

                        googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(coordinate, 17.0f));

                        googleMap.setMaxZoomPreference(20);

                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(Call<GetTechniciansLocation> call, Throwable t) {
                Toast.makeText(AdminEmployeeViewActvity.this, "Could not fetch Technicians Locations", Toast.LENGTH_SHORT).show();
            }
        });
    }


    /* @Override
   public void onMapReady(GoogleMap googleMap) {
        googleMap = googleMap;
        googleMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);

        //Initialize Google Play Services
        if (android.os.Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(this, ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED) {
                buildGoogleApiClient();
                googleMap.setMyLocationEnabled(true);
            }
        } else {
            buildGoogleApiClient();
            googleMap.setMyLocationEnabled(true);
        }
    }*/
    protected synchronized void buildGoogleApiClient() {
        mGoogleApiClient = new GoogleApiClient.Builder(this)
                .addConnectionCallbacks(this)
                .addOnConnectionFailedListener(this)
                .addApi(LocationServices.API)
                .build();
        mGoogleApiClient.connect();
    }

    @Override
    public void onConnected(@Nullable Bundle bundle) {

    }

    @Override
    public void onConnectionSuspended(int i) {

    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

    }
}