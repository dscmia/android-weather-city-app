package edu.uiuc.cs427app.Weather;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static edu.uiuc.cs427app.Weather.TimeMatcher.timeWithToleranceCovered;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.json.JSONObject;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import edu.uiuc.cs427app.R;
import edu.uiuc.cs427app.activity.WeatherActivtity;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.UserService;

/**
 * This class contains UI tests for the display of weather features in the application.
 * It verifies the ability to deliver all weather information for a user selected city,
 * including interaction with the UI and backend services.
 *  *
 * The tests utilize Espresso for UI interactions and assertions,
 * the data are fetched from the open weather API to make sure the app always returns real world information.
 *
 * Note that for the timeText, since it's updated in real time, the assertion might be happening
 * a little bit later, which will result in a mismatch. A util class called TimeMatcher is created
 * to provide a 5 seconds difference between actual and expected time during the test.
 */
@RunWith(AndroidJUnit4.class)
@LargeTest
public class ChampaignWeatherTest {

    private String city;
    private String username = "admin";
    private String userId;
    private String expectedTime;
    private String expectedDate;
    private String expectedTemperature;
    private String expectedWeather;
    private String expectedHumidity;
    private String expectedWind;

    private static final String API_KEY = "YOUR_OPENWEATHER_API_KEY";
    private static final String CHAMPAIGN_LAT = "40.116421";
    private static final String CHAMPAIGN_LON = "-88.243385";

    /**
     * Set up the test environment by launching the {@link WeatherActivtity} with the
     * specified city, user name and user id.
     * Set the default city to be Champaign.
     * @throws Exception if an error occurs during the test.
     */
    @Before
    public void setUp() throws Exception {
        UserService userService = UserService.getInstance();
        UserModel user = userService.getByUsername(username);
        userId = user.getUserId();

        // Fetch real-world weather data for Champaign
        city = "Champaign";
        fetchWeatherData(CHAMPAIGN_LAT, CHAMPAIGN_LON);

        // Get real-time date and time
        fetchCurrentDateTime();

        // Launch the WeatherActivity with the test data
        ActivityScenario.launch(new Intent(ApplicationProvider.getApplicationContext(), WeatherActivtity.class)
                .putExtra("city", city)
                .putExtra("username", username)
                .putExtra("userId", userId));
    }

    /**
     * Fetch the real world weather data from open weather API.
     * @param latitude latitude of the given city.
     * @param longitude longitude of the given city.
     * @throws Exception if an error occurs during the test.
     */
    private void fetchWeatherData(String latitude, String longitude) throws Exception {
        String urlString = "https://api.openweathermap.org/data/2.5/weather?lat=" + latitude + "&lon=" + longitude
                + "&appid=" + API_KEY + "&units=imperial";
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            StringBuilder jsonBuilder = new StringBuilder();
            String tmp;
            while ((tmp = reader.readLine()) != null) {
                jsonBuilder.append(tmp);
            }
            JSONObject jsonData = new JSONObject(jsonBuilder.toString());

            // Parse JSON response to populate test data
            expectedTemperature = jsonData.getJSONObject("main").getString("temp") + "°F";
            expectedHumidity = jsonData.getJSONObject("main").getString("humidity") + "%";
            expectedWeather = jsonData.getJSONArray("weather").getJSONObject(0).getString("main");
            expectedWind = jsonData.getJSONObject("wind").getString("speed") + " mph";
        }
    }

    /**
     * Get current date and time from SimpleDateFormat and Calendar
     */
    private void fetchCurrentDateTime() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");

        Calendar calendar = Calendar.getInstance();
        expectedDate = dateFormat.format(calendar.getTime());
        expectedTime = timeFormat.format(calendar.getTime());
    }

    /**
     * Test the display of all weather features for the city Champaign,
     * this includes the name of the city, the current date and time,
     * the current temperature, weather, humidity, and wind.
     * @throws InterruptedException if an error occurs during the test.
     */
    @Test
    public void testWeatherChampaign() throws InterruptedException {
        // Validate city name
        onView(ViewMatchers.withId(R.id.cityName)).check(matches(withText(city)));
        // Validate real-time date and time
        onView(withId(R.id.dateName)).check(matches(withText(expectedDate)));
        onView(withId(R.id.timeName)).check(matches(timeWithToleranceCovered(expectedTime)));

        // Simulate wait for UI update (replace with IdlingResource in production)
        Thread.sleep(8000);

        // Validate weather information
        onView(withId(R.id.tempName)).check(matches(withText(expectedTemperature)));
        onView(withId(R.id.weatherName)).check(matches(withText(expectedWeather)));
        onView(withId(R.id.humidityName)).check(matches(withText(expectedHumidity)));
        onView(withId(R.id.windName)).check(matches(withText(expectedWind)));
    }
}
