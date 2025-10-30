package com.example.arbolgenealogico;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // --- Lugares familiares ---
        LatLng santaCruz = new LatLng(-17.7833, -63.1821);
        LatLng laPaz = new LatLng(-16.5000, -68.1193);
        LatLng sucre = new LatLng(-19.0333, -65.2627);
        LatLng cochabamba = new LatLng(-17.3895, -66.1568);
        LatLng buenosAires = new LatLng(-34.6037, -58.3816);
        LatLng santiago = new LatLng(-33.4489, -70.6693);
        LatLng maryland = new LatLng(39.0458, -76.6413);

        // --- Marcadores personalizados ---
        mMap.addMarker(new MarkerOptions()
                .position(santaCruz)
                .title("Yo - Santa Cruz, Bolivia")
                .snippet("Lugar actual de residencia")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));

        mMap.addMarker(new MarkerOptions()
                .position(laPaz)
                .title("Familia - La Paz, Bolivia")
                .snippet("Familia materna")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ORANGE)));

        mMap.addMarker(new MarkerOptions()
                .position(sucre)
                .title("Familia - Sucre, Bolivia")
                .snippet("Tios paternos")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));

        mMap.addMarker(new MarkerOptions()
                .position(cochabamba)
                .title("Familia - Cochabamba, Bolivia")
                .snippet("Tía materna")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));

        mMap.addMarker(new MarkerOptions()
                .position(buenosAires)
                .title("Familia - Buenos Aires, Argentina")
                .snippet("Tia materna")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));

        mMap.addMarker(new MarkerOptions()
                .position(santiago)
                .title("Familia - Santiago, Chile")
                .snippet("Tíos maternos")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_YELLOW)));

        mMap.addMarker(new MarkerOptions()
                .position(maryland)
                .title("Familia - Maryland, EE.UU.")
                .snippet("Tíos maternos")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE)));

        // --- Centrar el mapa ---
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(santaCruz, 3.8f));
    }
}