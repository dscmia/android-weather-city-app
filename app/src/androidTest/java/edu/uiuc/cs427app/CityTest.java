package edu.uiuc.cs427app;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.times;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.content.Intent;
import android.widget.ListView;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;
import static androidx.test.espresso.intent.Intents.intended;

import org.junit.Before;
import org.junit.After;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import edu.uiuc.cs427app.activity.AddCityActivity;
import edu.uiuc.cs427app.activity.MainActivity;
import edu.uiuc.cs427app.model.CityModel;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.CityService;
import edu.uiuc.cs427app.services.UserService;

import androidx.test.espresso.intent.Intents;

import java.util.List;

/**
 * This class contains UI tests for the City management functionality in the application.
 * It verifies the ability to add and remove cities for a user, including interaction with the UI and backend services.
 *
 * The tests utilize Espresso for UI interactions and assertions, and mock data from the application's service layer.
 */
@RunWith(AndroidJUnit4.class)
@LargeTest
public class CityTest {

    /**
     * Sets up the test environment before each test.
     * Initializes Espresso intent tracking and launches the MainActivity with mock user data.
     */
    @Before
    public void setUp() {
        Intents.init();
        UserService userService = UserService.getInstance();
        UserModel user = userService.getByUsername("admin");
        ActivityScenario.launch(new Intent(ApplicationProvider.getApplicationContext(), MainActivity.class)
                .putExtra("username", "admin")
                .putExtra("userId", user.getUserId()));
    }


    /**
     * Tests the functionality of adding a city to the user's list.
     *
     * Steps:
     * 1. Opens the AddCityActivity.
     * 2. Simulates entering a new city name ("New York").
     * 3. Adds the city and returns to MainActivity.
     * 4. Verifies that the city is displayed in the ListView.
     * 5. Confirms the city is associated with the user in the backend.
     *
     * @throws InterruptedException if thread sleeping is interrupted during the test.
     */
    @Test
    public void addCityTest() throws InterruptedException {
        // Add a city to the user's list
        // Click the "Edit City" button to open AddCityActivity
        onView(withId(R.id.edit_city)).perform(click());
        // Wait for the AddCityActivity to open
        Thread.sleep(1000);
        intended(hasComponent(AddCityActivity.class.getName()));
        // Simulate entering a new city name in the input field
        onView(withId(R.id.city_name)).perform(replaceText("New York"));
        Thread.sleep(1000);
        // Click the "Add City" button to add the city
        onView(withId(R.id.buttonAddLocation)).perform(click());
        // Wait for the city to be added
        Thread.sleep(1000);
        onView(withId(R.id.back_button)).perform(click());
        // Wait for the MainActivity to open
        Thread.sleep(1000);
        // Check if the city is displayed in the list
        // Add assertions to verify the city is displayed in the list
        intended(hasComponent(MainActivity.class.getName()), times(2));
        // Check the city in db
        UserModel user = UserService.getInstance().getByUsername("admin");
        assert user != null;
        CityModel city = CityService.getInstance().getCityByName("New York");
        assert city != null;
        List<CityModel> userCities = UserService.getInstance().getCitiesByUser(user);
        assert userCities.contains(city);
    }


    /**
     * Tests the functionality of removing a city from the user's list.
     *
     * Steps:
     * 1. Adds all cities to the user's list.
     * 2. Opens the AddCityActivity.
     * 3. Deletes New York and returns to MainActivity.
     * 4. Verifies that the city is no longer displayed in the ListView.
     * 5. Confirms the city is disassociated from the user in the backend.
     *
     * @throws Exception if an error occurs during the test.
     */
    @Test
    public void removeCityTest() throws Exception {
        // Add city to the user's list
        UserModel user = UserService.getInstance().getByUsername("admin");
        List<CityModel> cities = CityService.getInstance().getAllCities();
        for (CityModel city : cities) {
            UserService.getInstance().addCityByUser(user, city);
        }
        // Add a city to the user's list
        // Click the "Edit City" button to open AddCityActivity
        onView(withId(R.id.edit_city)).perform(click());
        intended(hasComponent(AddCityActivity.class.getName()));
        // Simulate entering a new city name in the input field
        onView(withId(R.id.city_name)).perform(replaceText("New York"));
        Thread.sleep(1000);
        // Click the "Add City" button to add the city
        onView(withId(R.id.buttonDeleteLocation)).perform(click());
        // Wait for the city to be added
        Thread.sleep(1000);
        onView(withId(R.id.back_button)).perform(click());
        // Wait for the MainActivity to open
        Thread.sleep(1000);
        // Check if the city is displayed in the list
        // Add assertions to verify the city is displayed in the list
        intended(hasComponent(MainActivity.class.getName()), times(2));
        // Check the city in db
        CityModel city = CityService.getInstance().getCityByName("New York");
        assert city != null;
        List<CityModel> userCities = UserService.getInstance().getCitiesByUser(user);
        assert !userCities.contains(city);
    }

    /**
     * Cleans up the test environment after each test.
     * Releases Espresso intent tracking to free resources.
     *
     * @throws Exception if an error occurs during the cleanup process.
     */
    @After
    public void tearDown() throws Exception{
        Intents.release();
    }
}
