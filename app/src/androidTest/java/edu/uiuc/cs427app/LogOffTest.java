package edu.uiuc.cs427app;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import android.content.Intent;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import edu.uiuc.cs427app.activity.MainActivity;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.UserService;

/**
 * This class contains UI tests for verifying the log off functionality
 * of the application. It ensures that the user is logged off successfully
 * and redirected to the Login activity.
 */
@RunWith(AndroidJUnit4.class)
@LargeTest
public class LogOffTest {

    /**
     * Sets up the test environment by launching the {@link MainActivity} with the
     * specified user.
     */
    @Before
    public void setUp() {
        UserService userService = UserService.getInstance();
        UserModel user = userService.getByUsername("admin");
        ActivityScenario.launch(new Intent(ApplicationProvider.getApplicationContext(), MainActivity.class)
                .putExtra("username", "admin")
                .putExtra("userId", user.getUserId()));
    }

    /**
     * Tests the log off functionality by:
     * 1. Verifying that the LogOff button is displayed in the {@link MainActivity}.
     * 2. Clicking the LogOff button.
     * 3. Ensuring that the application navigates to the Login activity and the login button is displayed.
     * @throws InterruptedException if thread sleep is interrupted (used for visual delay during testing).
     */
    @Test
    public void testLogOff() throws InterruptedException {
        Thread.sleep(500);
        // Check that the LogOff button is displayed
        onView(withId(R.id.LogOff)).check(matches(isDisplayed()));
        Thread.sleep(500);

        // Click on the LogOff button
        onView(withId(R.id.LogOff)).perform(click());
        Thread.sleep(500);

        // Check that we're in the login activity now
        onView(withId(R.id.btnLogin)).check(matches(isDisplayed()));
        Thread.sleep(500);
    }
}
