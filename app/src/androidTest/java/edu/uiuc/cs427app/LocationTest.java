package edu.uiuc.cs427app;

import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;

import org.junit.Before;
import org.junit.runners.Parameterized;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.Arrays;
import java.util.Collection;

import edu.uiuc.cs427app.activity.MapActivity;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.UserService;

/**
 * This test class verifies the functionality of the location-related features
 * in the application. It uses parameterized tests to ensure that the correct
 * latitude and longitude are displayed for a given city on the map.
 *
 * The class is designed to test the {@link edu.uiuc.cs427app.activity.MapActivity}
 * by simulating user interactions and validating the UI elements.
 *
 * Test Flow:
 *     1. Set up test parameters using the {@link Parameterized} test runner.
 *     2. Launch the {@link MapActivity} with a specified city and user.
 *     3. Verify that the map is displayed, the city name appears, and the correct
 *     latitude and longitude values are shown on the UI.
 */
@RunWith(Parameterized.class)
public class LocationTest {

    private final String city;
    private final float expectedLatitude;
    private final float expectedLongitude;

    /**
     * Constructor for the LocationTest class.
     *
     * @param city The city for which the location is being tested.
     * @param expectedLatitude The expected latitude value for the city.
     * @param expectedLongitude The expected longitude value for the city.
     */
    public LocationTest(String city, float expectedLatitude, float expectedLongitude) {
        this.city = city;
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
                // Prepare City One
                {"Champaign", 40.116421f, -88.243385f},
                // Prepare City Two
                {"New York", 40.712776f, -74.005974f}
        });
    }

    /**
     * Sets up the test environment by launching the {@link MapActivity} with the
     * specified city and user.
     */
    @Before
    public void setUp() {
        UserService userService = UserService.getInstance();
        UserModel user = userService.getByUsername("admin");
        ActivityScenario.launch(new Intent(ApplicationProvider.getApplicationContext(), MapActivity.class)
                .putExtra("city", city)
                .putExtra("username", "admin")
                .putExtra("userId", user.getUserId()));
    }


    /**
     * Tests the location-related features of the application.
     *
     * This test verifies that the map is displayed, the city name appears, and the
     * correct latitude and longitude values are shown on the UI.
     */
    @Test
    public void testLocation() throws InterruptedException {
        // Check that the map fragment is displayed
        onView(withId(R.id.map))
                .check(matches(isDisplayed()));

        // Check that the city is displayed in the UI
        onView(withId(R.id.header))
                .check(matches(withText(city)));

        Thread.sleep(8000);

        // Check that the correct latitude and longitude are displayed in the UI
        onView(withId(R.id.latitude_value))
                .check(matches(withText(String.format("%.6f", expectedLatitude))));

        onView(withId(R.id.longitude_value))
                .check(matches(withText(String.format("%.6f", expectedLongitude))));
    }
}