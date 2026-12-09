package edu.uiuc.cs427app.Weather;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.intent.Intents;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import edu.uiuc.cs427app.R;
import edu.uiuc.cs427app.activity.LLMActivity;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.UserService;

/**
 * This class contains UI tests for the Weather insights functionality in the application.
 * It verifies corresponding responses will show up when user presses the question buttons.
 *
 * The tests utilize Espresso for UI interactions and assertions.
 */
@RunWith(AndroidJUnit4.class)
@LargeTest
public class WeatherInsightTest {
    /**
     * Sets up the test environment before each test.
     * Initializes Espresso intent tracking and launches the LLMActivity with mock user data.
     */
    @Before
    public void setUp() {
        Intents.init();
        UserService userService = UserService.getInstance();
        UserModel user = userService.getByUsername("admin");
        ActivityScenario.launch(new Intent(ApplicationProvider.getApplicationContext(), LLMActivity.class)
                .putExtra("username", "admin")
                .putExtra("userId", user.getUserId()));
    }

    /**
     * Test the functionality that a corresponding response will appear once the user
     * press the first question button.
     * @throws InterruptedException if an error occurs in the test.
     */
    @Test
    public void testWeatherInsightQuestion1() throws InterruptedException {
        // Click the first question button
        onView(ViewMatchers.withId(R.id.q1)).perform(click());

        // Verify that the response text is displayed
        onView(withId(R.id.tv)).check(matches(isDisplayed()));

        Thread.sleep(2000);
    }

    /**
     * Test the functionality that a corresponding response will appear once the user
     * press the second question button.
     * @throws InterruptedException if an error occurs in the test.
     */
    @Test
    public void testWeatherInsightQuestion2() throws InterruptedException {
        // Click the second question button
        onView(withId(R.id.q2)).perform(click());

        // Verify that the response text is displayed
        onView(withId(R.id.tv)).check(matches(isDisplayed()));

        Thread.sleep(2000);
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
