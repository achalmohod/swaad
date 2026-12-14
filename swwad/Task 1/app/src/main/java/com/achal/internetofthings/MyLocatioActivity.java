package com.achal.internetofthings;

import androidx.fragment.app.FragmentActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.achal.internetofthings.databinding.ActivityMyLocationBinding;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.achal.internetofthings.databinding.ActivityMyLocationBinding;
import com.google.android.gms.maps.model.PolylineOptions;

public class MyLocatioActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private ActivityMyLocationBinding binding;
    Button location_Satelite, location_Normal, location_Terrain, location_Hybrid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMyLocationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
        location_Satelite = findViewById(R.id.location_Satelite);
        location_Normal = findViewById(R.id.location_Normal);
        location_Terrain = findViewById(R.id.location_Terrain);
        location_Hybrid = findViewById(R.id.location_Hybrid);
    }

    /**
     * Manipulates the map once available.
     * This callback is triggered when the map is ready to be used.
     * This is where we can add markers or lines, add listeners or move the camera. In this case,
     * we just add a marker near Sydney, Australia.
     * If Google Play services is not installed on the device, the user will be prompted to install
     * it inside the SupportMapFragment. This method will only be triggered once the user has
     * installed Google Play services and returned to the app.
     */
    @Override
    public void onMapReady(GoogleMap googleMap) {

        mMap = googleMap;
        mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);

        // Add a marker in Sydney and move the camera
        LatLng Achal = new LatLng(20.872179, 77.505356);

        //use animate camera
        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(Achal, 18), 5000, null);

        mMap.addMarker(new MarkerOptions().position(Achal).title("Marked on My Locathon"));


        LatLng amravati = new LatLng(20.927320, 77.748801);
        mMap.addMarker(new MarkerOptions().position(amravati).title("Amravati"));
        //add circle in location
        mMap.addCircle(new CircleOptions()
                .center(Achal)
                .fillColor(Color.parseColor("#508DCDF4"))
                .strokeWidth(Color.TRANSPARENT)
                .radius(50)
        );

        mMap.addPolyline(new PolylineOptions()
                .add(new LatLng(20.872179, 77.505356),
                        new LatLng(20.927320, 77.748801))
                .width(5).color(Color.BLUE).geodesic(true)
        );
        location_Satelite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
            }
        });
        location_Normal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
            }
        });
        location_Terrain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);
            }
        });
        location_Hybrid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID );
            }
        });
    }
}