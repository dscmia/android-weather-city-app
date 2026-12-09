package edu.uiuc.cs427app.Weather;

import android.view.View;
import android.widget.TextView;

import androidx.test.espresso.matcher.BoundedMatcher;

import org.hamcrest.Description;
import org.hamcrest.Matcher;

import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * This class makes use of a custom matcher to compare the expected time with the displayed time,
 * so that any difference within the pre-defined tolerance can be tolerated.
 */
public class TimeMatcher {

    private static final long TOLERANCE_MILLIS = 5000; // Allow ±5 seconds difference

    public static Matcher<View> timeWithToleranceCovered(final String expectedTime) {
        return new BoundedMatcher<View, TextView>(TextView.class) {
            @Override
            public void describeTo(Description description) {
                description.appendText("expected time should be: " + expectedTime + " (±5 seconds)");
            }

            @Override
            protected boolean matchesSafely(TextView textView) {
                String actualTime = textView.getText().toString();
                SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
                try {
                    long expectedMillis = timeFormat.parse(expectedTime).getTime();
                    long actualMillis = timeFormat.parse(actualTime).getTime();
                    return Math.abs(expectedMillis - actualMillis) <= TOLERANCE_MILLIS;
                } catch (ParseException e) {
                    e.printStackTrace();
                    return false;
                }
            }
        };
    }
}

