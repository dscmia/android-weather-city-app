package edu.uiuc.cs427app.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import edu.uiuc.cs427app.R;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.UserService;

/**
 * Activity that provides a login interface for the user.
 * The activity allows users to log in with their credentials or navigate to the registration page.
 */
public class LoginActivity extends AppCompatActivity implements View.OnClickListener {
    EditText username, password;
    Button login, register;


    /**
     * Called when the activity is created. Initializes UI components, sets up event listeners,
     * and prepares the login and registration functionalities.
     *
     * @param savedInstanceState A Bundle object containing the activity's previously saved state, if any.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        username = (EditText) findViewById(R.id.username);
        password = (EditText) findViewById(R.id.password);
        login = (Button) findViewById(R.id.btnLogin);
        register = (Button) findViewById(R.id.btnRegister);
        login.setOnClickListener(this::onClick);
        register.setOnClickListener(this::onClick);
    }

    /**
     * Handles click events for the login and register buttons.
     *
     * @param view The clicked button's View object.
     */
    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.btnLogin) {
            handleLogin();
        } else if (view.getId() == R.id.btnRegister) {
            handleRegister();
        }
    }

    /**
     * Handles the login process when the login button is clicked.
     * Validates the username and password, and navigates to the main activity on successful login.
     */
    private void handleLogin() {
        String usernameInput = this.username.getText().toString().trim();
        String passwordInput = this.password.getText().toString().trim();
        // Check if the username or password is empty
        if (usernameInput.isEmpty() || passwordInput.isEmpty()) {
            Log.d("LoginActivity", "Username or password is empty");
            Toast.makeText(LoginActivity.this, "Username or password is empty", Toast.LENGTH_SHORT).show();
            return;
        }
        // Check if the credentials are correct
        if (checkCredentials(usernameInput, passwordInput)) {
            Intent mainActivityIntent = new Intent(this, MainActivity.class);
            mainActivityIntent.putExtra("userId", UserService.getInstance().getByUsername(usernameInput).getUserId());
            mainActivityIntent.putExtra("username", usernameInput);
            startActivity(mainActivityIntent);
        }
    };

    /**
     * Navigates to the registration page when the register button is clicked.
     */
    private void handleRegister() {
        Intent registerActivityIntent = new Intent(this, RegisterActivity.class);
        startActivity(registerActivityIntent);
    }

    /**
     * Checks the user's credentials to determine if the provided username and password are valid.
     *
     * @param username The username input by the user.
     * @param password The password input by the user.
     * @return {@code true} if the credentials are valid, {@code false} otherwise.
     */
    private boolean checkCredentials(String username, String password) {
        UserModel user;
        user = UserService.getInstance().getByUsername(username);
        // Check if the user exists
        if (user == null) {
            Log.d("LoginActivity", "User not found: " + username);
            Toast.makeText(LoginActivity.this, "User not found", Toast.LENGTH_SHORT).show();
            return false;
        } else if (!user.getPassword().equals(password)) { // Check if the password is correct
            Log.d("LoginActivity", "Password is incorrect");
            Toast.makeText(LoginActivity.this, "Password is incorrect", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}
