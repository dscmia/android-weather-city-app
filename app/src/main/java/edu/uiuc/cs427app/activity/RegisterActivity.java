package edu.uiuc.cs427app.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import edu.uiuc.cs427app.R;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.UserService;


/**
 * Activity that provides a registration interface for new users.
 * Allows users to create an account by specifying a username, password, and theme preference.
 */

public class RegisterActivity extends AppCompatActivity implements View.OnClickListener {
    EditText username, password, confirmedPassword; // The fields for the username, password, and confirmed password
    Spinner themeSpinner; // The spinner for the theme
    Button registerBtn; // The button for registering


    /**
     * Initializes the registration activity. Sets up UI components and event listeners.
     *
     * @param savedInstanceState A Bundle object containing the activity's previously saved state, if any.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        username = (EditText) findViewById(R.id.username);
        password = (EditText) findViewById(R.id.password);
        confirmedPassword = (EditText) findViewById(R.id.retype_password);
        themeSpinner = (Spinner) findViewById(R.id.theme);
        registerBtn = (Button) findViewById(R.id.btnRegister);
        registerBtn.setOnClickListener(this);
    }

    /**
     * Handles click events for the registration button.
     *
     * @param view The clicked View object.
     */
    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.btnRegister) {
            handleRegister();
        }
    }

    /**
     * Processes the registration of a new user. Validates the input fields, checks password confirmation,
     * and creates a new user account if all fields are valid.
     */
    private void handleRegister() {
        String usernameInput = this.username.getText().toString().trim();
        String passwordInput = this.password.getText().toString().trim();
        String confirmedPasswordInput = this.confirmedPassword.getText().toString().trim();
        String theme = this.themeSpinner.getSelectedItem().toString();
        if (usernameInput.isEmpty() || passwordInput.isEmpty() || confirmedPasswordInput.isEmpty()) {
            Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!passwordInput.equals(confirmedPasswordInput)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }
        // Register the user
        UserModel user = new UserModel(usernameInput, passwordInput, false, theme);
        UserService userService = UserService.getInstance();
        userService.insertUser(user);
        Toast.makeText(this, "User registered successfully", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("userId", user.getUserId());
        intent.putExtra("username", user.getUsername());
        startActivity(intent);
        finish();
    }


}
