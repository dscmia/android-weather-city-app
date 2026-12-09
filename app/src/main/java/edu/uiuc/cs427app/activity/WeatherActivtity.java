package edu.uiuc.cs427app.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import edu.uiuc.cs427app.R;
import edu.uiuc.cs427app.model.CityModel;
import edu.uiuc.cs427app.services.CityService;
import edu.uiuc.cs427app.utils.ThemeHelper;

/**
 * Activity that displays weather information for a specified city.
 * Provides options to view additional information using an LLM or navigate back to the city details page.
 */
public class WeatherActivtity extends AppCompatActivity implements View.OnClickListener {
    String cityName;
    String username, userId; // The username of the user & the user id
    Double latitude, longitude;
    String key = "YOUR_OPENWEATHER_API_KEY";
    ThemeHelper themeHelper;

    TextView cityNameText, dateText, tempText, weatherText, humidityText, windText, timeText;

    JSONObject data = null;

    String llmPrompt = "";

    /**
     * Called when the activity is created. Initializes UI components, retrieves weather data,
     * and displays current date and time.
     *
     * @param savedInstanceState A Bundle object containing the activity's previously saved state, if any.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        cityName = getIntent().getStringExtra("city").toString();
        username = getIntent().getStringExtra("username").toString();
        userId = getIntent().getStringExtra("userId").toString();
        themeHelper = new ThemeHelper(userId);
        setTheme(themeHelper.getTheme());
        setContentView(R.layout.activity_weather);
        cityNameText = findViewById(R.id.cityName);
        dateText = findViewById(R.id.dateName);
        timeText = findViewById(R.id.timeName);
        tempText = findViewById(R.id.tempName);
        weatherText = findViewById(R.id.weatherName);
        humidityText = findViewById(R.id.humidityName);
        windText = findViewById(R.id.windName);
        Button backButton = findViewById(R.id.back_button);
        cityNameText.setText(cityName);
        backButton.setOnClickListener(this);
        Button llmButton = findViewById(R.id.llm_button);
        llmButton.setOnClickListener(this);
        CityModel city = CityService.getInstance().getCityByName(cityName);
        latitude = city.getLatitude();
        longitude = city.getLongitude();
        // Create a date format with the desired pattern
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
        // Get the current date from the Calendar instance
        String currentDate = dateFormat.format(Calendar.getInstance().getTime());
        String currentTime = timeFormat.format(Calendar.getInstance().getTime());
        dateText.setText(currentDate);
        timeText.setText(currentTime);
        getWeather();
    }

    /**
     * Handles click events for the back and LLM buttons.
     *
     * @param view The clicked View object.
     */
    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.back_button) {
            Intent intent = new Intent(this, DetailsActivity.class);
            intent.putExtra("city", cityName);
            intent.putExtra("username", username);
            intent.putExtra("userId", userId);
            startActivity(intent);
        } else if (view.getId() == R.id.llm_button) {
            Intent intent = new Intent(this, LLMActivity.class);
            intent.putExtra("city", cityName);
            intent.putExtra("username", username);
            intent.putExtra("userId", userId);
            // Create a prompt for the LLM
            llmPrompt = "The weather in " + cityName + " is " + weatherText.getText().toString() + " with a temperature of "
                    + tempText.getText().toString() + " and a humidity of " + humidityText.getText().toString()
                    + ". The wind speed is " + windText.getText().toString() + ".";
            intent.putExtra("prompt", llmPrompt);
            startActivity(intent);
        }

    }

    /**
     * Retrieves and displays weather information for the specified city using the OpenWeather API.
     * Runs on a separate thread to avoid blocking the main UI thread.
     */
    public void getWeather() {
        new Thread(() -> {
            try {
                URL url = new URL("https://api.openweathermap.org/data/2.5/weather?lat=" + latitude + "&lon=" + longitude + "&appid=" + key + "&units=imperial");
                Log.d("URL", url.toString());
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream())); // Read the response from the server
                StringBuilder json = new StringBuilder();
                String tmp;
                while ((tmp = reader.readLine()) != null) {
                    json.append(tmp).append("\n");
                }
                reader.close();
                data = new JSONObject(json.toString());

                if (data.getInt("cod") != 200) {
                    Log.e("OpenWeather", "Cancelled");
                    return;
                }

                // Update the UI on the main thread
                runOnUiThread(() -> {
                    try {
                        tempText.setText(data.getJSONObject("main").getString("temp") + "°F");
                        weatherText.setText(data.getJSONArray("weather").getJSONObject(0).getString("main"));
                        humidityText.setText(data.getJSONObject("main").getString("humidity") + "%");
                        windText.setText(data.getJSONObject("wind").getString("speed") + " mph");
                    } catch (Exception e) {
                        Log.e("OpenWeather", "Error updating UI: " + e.getMessage());
                    }
                });

            } catch (Exception e) {
                Log.e("OpenWeather", "Error fetching weather data", e);
            }
        }).start();
    }
}
