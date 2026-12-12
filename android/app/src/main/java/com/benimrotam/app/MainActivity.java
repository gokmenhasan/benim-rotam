cat << 'EOF' > android/app/src/main/java/com/benimrotam/app/MainActivity.java
package com.benimrotam.app;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import com.getcapacitor.BridgeActivity;
import com.equimaps.capacitor_background_geolocation.BackgroundGeolocation;

public class MainActivity extends BridgeActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        registerPlugin(BackgroundGeolocation.class);
    }
}
EOF
