package com.benimrotam.app;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        // Arka plan GPS eklentisini baslat
        registerPlugin(com.equimaps.capacitor_background_geolocation.BackgroundGeolocationPlugin.class);
        EdgeToEdge.enable(this);
    }
}
