package edu.uiuc.cs427app;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import edu.uiuc.cs427app.activity.DetailsActivity;
import edu.uiuc.cs427app.model.CityModel;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.CityService;
import edu.uiuc.cs427app.services.UserService;


import java.util.Arrays;
import java.util.Collection;

/**
 * The class is a parameterized test class designed to verify
 * location-based features within the application. It ensures that mock location updates are reflected
 * accurately in the application's UI components.
 *
 * This test validates the following:
 * 1. Correct mock latitude and longitude values are displayed for a given city.
 * 2. City details are updated dynamically using mock data.
 * 3. UI elements such as the map fragment and city header are displayed correctly.
 */
@RunWith(Parameterized.class)
public class MockLocationTest {
    private final String initialCity;
    private final String expectedCity;
    private final float expectedLatitude;
    private final float expectedLongitude;

    /**
     * Constructor for the MockLocationTest class.
     *
     * @param initialCity The initial city for which the location is being tested.
     * @param expectedCity The expected city name after the mock location update.
     * @param expectedLatitude The expected latitude value for the city.
     * @param expectedLongitude The expected longitude value for the city.
     */
    public MockLocationTest(String initialCity, String expectedCity, float expectedLatitude, float expectedLongitude) {
        this.initialCity = initialCity;
        this.expectedCity = expectedCity;
        this.expectedLatitude = expectedLatitude;
        this.expectedLongitude = expectedLongitude;
    }

    /**
     * Provides test data for the parameterized tests.
     *
     * @return A collection of test data for the parameterized tests.
     */
    @Parameterized.Parameters
    public static Collection<Object[]> testData() {
        return Arrays.asList(new Object[][]{
                // Prepare City One with Different Location
                {"Chicago", "Champaign", 40.116421f, -88.243385f},
                // Prepare City Two with Different Location
                {"Boston", "New York", 40.712776f, -74.005974f}
        });
    }

    /**
     * This method is used to set up the test environment before executing the test cases.
     */
    @Before
    public void setUp() {
        UserService userService = UserService.getInstance();
        UserModel user = userService.getByUsername("admin");

        CityService cityService = CityService.getInstance();
        CityModel currCity = cityService.getCityByName(initialCity);
        CityModel mockCity = cityService.getCityByName(initialCity);
        mockCity.setLatitude(expectedLatitude);
        mockCity.setLongitude(expectedLongitude);

        cityService.deleteCity(currCity);
        cityService.addCity(mockCity);

        ActivityScenario.launch(new Intent(ApplicationProvider.getApplicationContext(), DetailsActivity.class)
                .putExtra("city", initialCity)
                .putExtra("username", "admin")
                .putExtra("userId", user.getUserId()));
    }


    /**
     * This method is used to test the location-related features of the application.
     */
    @Test
    public void testLocation() throws InterruptedException {
        //Click on Map button
        onView(withId(R.id.mapButton)).perform(click());

        Thread.sleep(8000);

        // Check that the map fragment is displayed
        onView(withId(R.id.map))
                .check(matches(isDisplayed()));

        // Check that the city is displayed in the UI
        onView(withId(R.id.header))
                .check(matches(withText(initialCity)));

        Thread.sleep(8000);

        // Check that the correct latitude and longitude are displayed in the UI
        onView(withId(R.id.latitude_value))
                .check(matches(withText(String.format("%.6f", expectedLatitude))));

        onView(withId(R.id.longitude_value))
                .check(matches(withText(String.format("%.6f", expectedLongitude))));
    }

}
