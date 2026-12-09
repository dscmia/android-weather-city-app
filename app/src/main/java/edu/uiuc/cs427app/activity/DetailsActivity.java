package edu.uiuc.cs427app.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import edu.uiuc.cs427app.R;
import edu.uiuc.cs427app.utils.ThemeHelper;
/**
 * Activity that displays details of a specific city, including weather information.
 * It provides options for viewing the city's location on a map, detailed weather data,
 * and navigation back to the main menu.
 */
public class DetailsActivity extends AppCompatActivity implements View.OnClickListener{
    String cityName;
    String username, userId; // The username of the user & the user id

    /**
     * Called when the activity is created. Initializes the UI, sets theme, and handles intent data.
     *
     * @param savedInstanceState A Bundle object containing the activity's previously saved state, if any.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Process the Intent payload that has opened this Activity and show the information accordingly
        cityName = getIntent().getStringExtra("city").toString();
        username = getIntent().getStringExtra("username").toString();
        userId = getIntent().getStringExtra("userId").toString();
        ThemeHelper themeHelper = new ThemeHelper(userId);
        setTheme(themeHelper.getTheme());
        setContentView(R.layout.activity_details);
        String welcome = "Welcome to the "+cityName;
        String cityWeatherInfo = "Detailed information about the weather of "+cityName;

        // Initializing the GUI elements
        TextView welcomeMessage = findViewById(R.id.welcomeText);
        TextView cityInfoMessage = findViewById(R.id.cityInfo);

        welcomeMessage.setText(welcome);
        cityInfoMessage.setText(cityWeatherInfo);
        // Get the weather information from a Service that connects to a weather server and show the results

        Button buttonMap = findViewById(R.id.mapButton);
        buttonMap.setOnClickListener(this);

        Button buttonWeather = findViewById(R.id.weatherButton);
        buttonWeather.setOnClickListener(this);

        Button buttonBack = findViewById(R.id.back_button);
        buttonBack.setOnClickListener(this);


    }

    /**
     * Handles click events for buttons within the activity.
     * Based on the button clicked, navigates to different activities.
     *
     * @param view The View object representing the clicked button.
     */
    @Override
    public void onClick(View view) {
        //Implement this (create an Intent that goes to a new Activity, which shows the map)
        if (view.getId() == R.id.mapButton) {
            Intent intent = new Intent(this, MapActivity.class);
            intent.putExtra("city", getIntent().getStringExtra("city").toString());
            intent.putExtra("username", username);
            intent.putExtra("userId", userId);
            startActivity(intent);
        }
        else if (view.getId() == R.id.weatherButton) {
            // Create an Intent to go to the WeatherActivity
            // Pass the city name to the WeatherActivity
            // Start the WeatherActivity
            Intent intent = new Intent(this, WeatherActivtity.class);
            intent.putExtra("city", getIntent().getStringExtra("city").toString());
            intent.putExtra("username", username);
            intent.putExtra("userId", userId);
            startActivity(intent);
        }
        else if (view.getId() == R.id.back_button) {
            // Create an Intent to go to the MainActivity
            // Pass the city name to the MainActivity
            // Start the MainActivity
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("city", cityName);
            intent.putExtra("username", username);
            intent.putExtra("userId", userId);
            startActivity(intent);
        }
    }
}

