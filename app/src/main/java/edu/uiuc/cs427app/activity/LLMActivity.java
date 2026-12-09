package edu.uiuc.cs427app.activity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import edu.uiuc.cs427app.R;
import edu.uiuc.cs427app.utils.ThemeHelper;

/**
 * Activity responsible for interacting with a Language Learning Model (LLM) to generate weather-related
 * questions and answers. The activity displays questions based on weather data and retrieves answers
 * from the LLM for user-selected questions.
 */
public class LLMActivity extends AppCompatActivity implements View.OnClickListener {
    String city, username, userId, llmPrompt;
    Button q1Btn, q2Btn;
    TextView answerText;
    ThemeHelper themeHelper;

    /**
     * Called when the activity is created. Initializes UI components, retrieves intent data,
     * sets up event listeners, and fetches the initial questions from the LLM.
     *
     * @param savedInstanceState A Bundle object containing the activity's previously saved state, if any.
     */
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        city = getIntent().getStringExtra("city");
        username = getIntent().getStringExtra("username");
        userId = getIntent().getStringExtra("userId");
        llmPrompt = getIntent().getStringExtra("prompt");
        themeHelper = new ThemeHelper(userId);
        setTheme(themeHelper.getTheme());
        setContentView(R.layout.activity_llm);
        q1Btn = findViewById(R.id.q1);
        q2Btn = findViewById(R.id.q2);
        q1Btn.setOnClickListener(this);
        q2Btn.setOnClickListener(this);
        answerText = findViewById(R.id.tv);
        getLLM("weather", "temperature");
    }

    /**
     * Handles button click events. Sends the corresponding question to the LLM and displays the answer.
     *
     * @param view The clicked button's View object.
     */
    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.q1) {
            // Do something
            getAnswer(q1Btn.getText().toString());

        } else if (view.getId() == R.id.q2) {
            // Do something
            getAnswer(q2Btn.getText().toString());
        }

    }

    /**
     * Sends a request to the LLM to generate two context-specific questions based on the weather data.
     *
     * @param item1 A placeholder for weather-related information.
     * @param item2 A placeholder for additional context (e.g., "temperature").
     */
    public void getLLM(String item1, String item2) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    URL url = new URL("https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash-latest:generateContent?key=YOUR_API_KEY");
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("POST");
                    connection.setRequestProperty("Content-Type", "application/json");
                    connection.setDoOutput(true);
                    String jsonInputString = "{\"contents\":[{\"parts\":[{\"text\":\"Today’s weather is" + llmPrompt + " Please generate two context-specific question split by ; based on the given weather data that users might ask to help them make decisions about their day..." + "\"}]}]}";
                    Log.d("LLM", jsonInputString);
                    // Send the request
                    try (OutputStream os = connection.getOutputStream()) {
                        byte[] input = jsonInputString.getBytes("utf-8");
                        os.write(input, 0, input.length);
                    }
                    try (BufferedReader br = new BufferedReader(
                            new InputStreamReader(connection.getInputStream(), "utf-8"))) {
                        StringBuilder response = new StringBuilder();
                        String responseLine = null;
                        while ((responseLine = br.readLine()) != null) {
                            response.append(responseLine.trim());
                        }
                        // Just get text from the response
                        JSONObject responseJson = new JSONObject(response.toString());
                        String text = responseJson.getJSONArray("candidates").getJSONObject(0).getJSONObject("content").getJSONArray("parts").getJSONObject(0).getString("text");
                        Log.d("LLM", text);
                        // Update the UI
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                String[] texts = text.split(";");
                                // split the text by ;
                                q1Btn.setText(texts[0].strip().trim());
                                q2Btn.setText(texts[1].strip().trim());
                            }
                        });
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    /**
     * Sends a user-selected question to the LLM and updates the UI with the answer.
     *
     * @param question The question text to be sent to the LLM.
     */
    public void getAnswer(String question) {
        // Create a new thread to get the answer
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    // Send the request to the LLM model
                    URL url = new URL("https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash-latest:generateContent?key=YOUR_API_KEY");
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("POST");
                    connection.setRequestProperty("Content-Type", "application/json");
                    connection.setDoOutput(true);
                    String jsonInputString = "{\"contents\":[{\"parts\":[{\"text\":\"Today’s weather is" + llmPrompt + question + "\"}]}]}";
                    Log.d("LLM", jsonInputString);
                    // Send the request
                    try (OutputStream os = connection.getOutputStream()) {
                        byte[] input = jsonInputString.getBytes("utf-8");
                        os.write(input, 0, input.length);
                    }
                    try (BufferedReader br = new BufferedReader(
                            new InputStreamReader(connection.getInputStream(), "utf-8"))) {
                        StringBuilder response = new StringBuilder();
                        String responseLine = null;
                        while ((responseLine = br.readLine()) != null) {
                            response.append(responseLine.trim());
                        }
                        // Just get text from the response
                        JSONObject responseJson = new JSONObject(response.toString());
                        String text = responseJson.getJSONArray("candidates").getJSONObject(0).getJSONObject("content").getJSONArray("parts").getJSONObject(0).getString("text");
                        String finalText = text.replace("*", "");
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                answerText.setText(finalText);
                            }
                        });
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

}
