package edu.uiuc.cs427app;

import androidx.test.espresso.NoMatchingViewException;
import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import edu.uiuc.cs427app.activity.LoginActivity;

@RunWith(AndroidJUnit4.class)
public class LoginLLMTest {

    @Rule
    public ActivityScenarioRule<LoginActivity> activityRule =
            new ActivityScenarioRule<>(LoginActivity.class);

    @Before
    public void setup() {
        Intents.init();
    }

    @After
    public void cleanup() {
        Intents.release();
    }

    @Test
    public void testSuccessfulLogin() throws InterruptedException {
        // First create a test user through registration
        onView(withId(R.id.btnRegister)).perform(click());

        // On register page
        onView(withId(R.id.username))
                .perform(typeText("testLLMUser2"), closeSoftKeyboard());
        onView(withId(R.id.password))
                .perform(typeText("testPassword"), closeSoftKeyboard());
        onView(withId(R.id.retype_password))
                .perform(typeText("testPassword"), closeSoftKeyboard());
        onView(withId(R.id.btnRegister)).perform(click());

        // Wait for registration to complete and main activity to load
        Thread.sleep(1000);

        // Click logout
        onView(withId(R.id.LogOff)).perform(click());
        Thread.sleep(500);

        // Now perform login
        onView(withId(R.id.username))
                .perform(typeText("testLLMUser2"), closeSoftKeyboard());
        onView(withId(R.id.password))
                .perform(typeText("testPassword"), closeSoftKeyboard());
        onView(withId(R.id.btnLogin)).perform(click());

        Thread.sleep(1000);

        // Verify we're on main page by checking multiple elements
        onView(withId(R.id.textView4)).check(matches(withText("Locations")));
        onView(withId(R.id.edit_city)).check(matches(isDisplayed()));
        onView(withId(R.id.LogOff)).check(matches(isDisplayed()));
    }

    @Test
    public void testEmptyFields() {
        // Click login without entering any credentials
        onView(withId(R.id.btnLogin)).perform(click());

        // Verify we're still on login page by checking if login button is still visible
        onView(withId(R.id.btnLogin)).check(matches(isDisplayed()));
    }

    @Test
    public void testInvalidCredentials() {
        // Enter invalid credentials
        onView(withId(R.id.username))
                .perform(typeText("nonexistentUser"), closeSoftKeyboard());
        onView(withId(R.id.password))
                .perform(typeText("wrongPassword"), closeSoftKeyboard());

        // Click login
        onView(withId(R.id.btnLogin)).perform(click());

        // Verify we're still on login page
        onView(withId(R.id.btnLogin)).check(matches(isDisplayed()));
    }

    @Test
    public void testNavigateToRegister() {
        // Click register button
        onView(withId(R.id.btnRegister)).perform(click());

        // Verify we're on register page by checking for retype_password field
        onView(withId(R.id.retype_password)).check(matches(isDisplayed()));
    }
}