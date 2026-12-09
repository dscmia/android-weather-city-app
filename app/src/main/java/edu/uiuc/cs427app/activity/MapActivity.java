package edu.uiuc.cs427app.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import edu.uiuc.cs427app.R;
import edu.uiuc.cs427app.model.CityModel;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.CityService;
import edu.uiuc.cs427app.services.UserService;
import edu.uiuc.cs427app.utils.ThemeHelper;

/**
 * Activity that displays a map with the specified city's location marked.
 * The map includes latitude and longitude information and allows users to interact with basic map controls.
 */
public class MapActivity extends AppCompatActivity implements OnMapReadyCallback {
    GoogleMap map;
    String city, username, userId;
    Double latitude, longitude;
    UserService userService = UserService.getInstance();
    CityService cityService = CityService.getInstance();
    ThemeHelper themeHelper;
    UserModel userModel;
    CityModel cityModel;
    TextView latValue;
    TextView lonValue;
    TextView cityName;

    /**
     * Initializes the activity, retrieves intent data, sets the theme, and prepares the map view.
     *
     * @param savedInstanceState A Bundle object containing the activity's previously saved state, if any.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        city = getIntent().getStringExtra("city");
        username = getIntent().getStringExtra("username");
        userId = getIntent().getStringExtra("userId");
        cityModel = cityService.getCityByName(city);
        latitude = cityModel.getLatitude();
        longitude = cityModel.getLongitude();
        themeHelper = new ThemeHelper(userId);
        setTheme(themeHelper.getTheme());
        setContentView(R.layout.activity_map);
        Button backButton = findViewById(R.id.buttonBack);
        backButton.setOnClickListener(view -> finish());
        latValue = (TextView) findViewById(R.id.latitude_value);
        lonValue = (TextView) findViewById(R.id.longitude_value);
        latValue.setText(String.format("%.6f", latitude));
        lonValue.setText(String.format("%.6f", longitude));
        cityName = (TextView) findViewById(R.id.header);
        cityName.setText(city);
        /**
         * This method is called when the map is ready.
         */
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }


    /**
     * Called when the Google Map is ready to be used. Adds a marker to the map and adjusts the camera.
     *
     * @param googleMap The GoogleMap instance ready for interaction.
     */
    @Override
    public void onMapReady(GoogleMap googleMap) {
        map = googleMap;
        map.getUiSettings().setZoomControlsEnabled(true); // Enable zoom controls
        LatLng latLng = new LatLng(latitude, longitude);
        map.addMarker(new MarkerOptions().position(latLng).title("Marker of " + city)); // Add a marker
        // Zoom in the camera and move to city
        map.moveCamera(CameraUpdateFactory.zoomTo(10)); // Zoom in
        map.moveCamera(CameraUpdateFactory.newLatLng(latLng)); // Move to city
    }



}
