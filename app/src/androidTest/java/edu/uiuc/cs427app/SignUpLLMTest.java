package edu.uiuc.cs427app;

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
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.intent.Intents.intended;

import edu.uiuc.cs427app.activity.MainActivity;
import edu.uiuc.cs427app.activity.RegisterActivity;

@RunWith(AndroidJUnit4.class)
public class SignUpLLMTest {

    @Rule
    public ActivityScenarioRule<RegisterActivity> activityRule =
            new ActivityScenarioRule<>(RegisterActivity.class);

    @Before
    public void setup() {
        Intents.init();
    }

    @After
    public void cleanup() {
        Intents.release();
    }

    @Test
    public void testSuccessfulSignUp() {
        // Enter valid username and password
        onView(withId(R.id.username))
                .perform(typeText("testUser"), closeSoftKeyboard());
        onView(withId(R.id.password))
                .perform(typeText("testPassword"), closeSoftKeyboard());
        onView(withId(R.id.retype_password))
                .perform(typeText("testPassword"), closeSoftKeyboard());

        // Click register button
        onView(withId(R.id.btnRegister)).perform(click());

        // Verify navigation to MainActivity
        intended(hasComponent(MainActivity.class.getName()));
    }

    @Test
    public void testEmptyFields() {
        // Click register with empty fields
        onView(withId(R.id.btnRegister)).perform(click());

        // Verify fields are still displayed (we're still on register page)
        onView(withId(R.id.username)).check(matches(isDisplayed()));
        onView(withId(R.id.password)).check(matches(isDisplayed()));
        onView(withId(R.id.retype_password)).check(matches(isDisplayed()));
    }

    @Test
    public void testPasswordMismatch() {
        // Enter username
        onView(withId(R.id.username))
                .perform(typeText("testUser"), closeSoftKeyboard());

        // Enter mismatched passwords
        onView(withId(R.id.password))
                .perform(typeText("password1"), closeSoftKeyboard());
        onView(withId(R.id.retype_password))
                .perform(typeText("password2"), closeSoftKeyboard());

        // Click register
        onView(withId(R.id.btnRegister)).perform(click());

        // Verify we're still on register page
        onView(withId(R.id.btnRegister)).check(matches(isDisplayed()));
    }
}