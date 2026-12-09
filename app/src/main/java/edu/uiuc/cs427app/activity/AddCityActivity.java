package edu.uiuc.cs427app.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import edu.uiuc.cs427app.R;
import edu.uiuc.cs427app.model.CityModel;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.CityService;
import edu.uiuc.cs427app.services.UserService;
import edu.uiuc.cs427app.utils.ThemeHelper;

/**
 * Activity that allows the user to add or remove cities to/from their list of saved cities.
 * The page includes an autocomplete text view for city selection and buttons for managing city preferences.
 */
public class AddCityActivity extends AppCompatActivity{
    List<CityModel> userCities, cities; // List of cities that the user has
    List<String> cityNames; // List of city names that the user has
    String city; // The city that the user wants to add
    String username, userId; // The username of the user

    private UserService userService; // The service for the User
    private CityService cityService; // The service for the City
    private Button addCityButton, removeCityButton, backButton; // Buttons for adding and removing cities

    /**
     * Initializes the activity, sets up UI elements, and defines event listeners for user interaction.
     *
     * @param savedInstanceState A Bundle object containing the activity's previously saved state, if any.
     */
    @SuppressLint("ClickableViewAccessibility")
    @Override
    public void onCreate(Bundle savedInstanceState) {
        Bundle bundle = getIntent().getExtras();
        assert bundle != null;
        username = bundle.getString("username");
        userId = bundle.getString("userId");
        ThemeHelper theme = new ThemeHelper(userId);
        setTheme(theme.getTheme());
        setContentView(R.layout.activity_addlocation);
        setTitle(username != null ? "Team 14 - " + username : "Team 14");
        super.onCreate(savedInstanceState);
        initServices();

        // Get all the cities
        cities = cityService.getAllCities();
        cityNames = new ArrayList<>();
        for (CityModel city : cities) {
            cityNames.add(city.getCityName());
        }


        UserModel user = userService.getByUsername(username); // Get the user
        userCities = userService.getCitiesByUser(user); // Get the cities that the user has

        // Get the buttons
        addCityButton = findViewById(R.id.buttonAddLocation);
        removeCityButton = findViewById(R.id.buttonDeleteLocation);
        backButton = findViewById(R.id.back_button);

        // Set the autocomplete text view
        AutoCompleteTextView cityInput = (AutoCompleteTextView) findViewById(R.id.city_name);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_dropdown_item_1line, cityNames);
        cityInput.setAdapter(adapter);
        cityInput.setThreshold(1);
        cityInput.setOnTouchListener((v, event) -> {
            cityInput.showDropDown();
            return false;
        });

        /**
         * This method is called when the text in the cityInput is changed.
         * It checks if the city exists and sets the status of the buttons accordingly.
         * @param charSequence
         * @param i
         * @param i1
         * @param i2
         */
        cityInput.addTextChangedListener(new TextWatcher() {
            /**
             * This method is called before the text is changed. It shows the dropdown.
             * @param charSequence
             * @param i
             * @param i1
             * @param i2
             */
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                cityInput.showDropDown(); // Show the dropdown
            }

            /**
             * This method is called when the text is changed.
             * It checks if the city exists and sets the status of the buttons accordingly.
             * @param charSequence
             * @param i
             * @param i1
             * @param i2
             */
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                city = cityInput.getText().toString().trim(); // Get the city
                if (cityNames.contains(city)) { // If the city is in the list of cities
                    CityModel newCity = cities.get(cityNames.indexOf(city));
                    userCities = userService.getCitiesByUser(user);
                    if (userCities.contains(newCity)) {
                        addButtonStatus(false);
                        removeButtonStatus(true);
                    } else {
                        addButtonStatus(true);
                        removeButtonStatus(false);
                    }
                } else {
                    addButtonStatus(false);
                    removeButtonStatus(false);
                }
            }

            /**
             * This method is called after the text is changed.
             * @param editable
             */
            @Override
            public void afterTextChanged(Editable editable) {
            }
        });

        /**
         * This method is called when the user clicks on the addCityButton.
         * @param view
         */
        addCityButton.setOnClickListener(view -> {
            int index = cityNames.indexOf(city);
            if (index >= cities.size() || index < 0) {
                return;
            }
            CityModel newCity = cities.get(index);
            userService.addCityByUser(user, newCity);
            userCities = userService.getCitiesByUser(user);
            Toast.makeText(this, "City added: " + city, Toast.LENGTH_SHORT).show();
            addButtonStatus(false);
            removeButtonStatus(true);
            Log.d("AddCityActivity", "City added");
            Log.d("AddCityActivity", "User cities: " + userCities);
        });

        /**
         * This method is called when the user clicks on the removeCityButton.
         * @param view
         */
        removeCityButton.setOnClickListener(view -> {
            int index = cityNames.indexOf(city);
            if (index == -1) {
                return;
            }
            CityModel newCity = cities.get(index);
            userService.removeCityByUser(user, newCity);
            userCities = userService.getCitiesByUser(user);
            addButtonStatus(true);
            removeButtonStatus(false);
            Toast.makeText(this, "City removed: " + city, Toast.LENGTH_SHORT).show();
            Log.d("AddCityActivity", "City removed");
            Log.d("AddCityActivity", "User cities: " + userCities);
        });

        /**
         * This method is called when the user clicks on the backButton.
         * It goes back to the MainActivity.
         * @param view
         */
        backButton.setOnClickListener(view -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("username", username);
            intent.putExtra("userId", user.getUserId());
            startActivity(intent);
        });

    }


    /**
     * Sets up the required services for interacting with user and city data.
     * Initializes {@link UserService} and {@link CityService} as singleton instances.
     */
    private void initServices() {
        userService = UserService.getInstance();
        cityService = CityService.getInstance();
    }

    /**
     * Enables or disables the "Add City" button based on the provided status.
     *
     * @param status A boolean indicating whether the "Add City" button should be enabled (true) or disabled (false).
     */
    private void addButtonStatus(boolean status) {
        if (status) {
            addCityButton.setEnabled(true);
            addCityButton.setAlpha(1);
            return;
        } else {
            addCityButton.setEnabled(false);
            addCityButton.setAlpha(0.2f);
        }
    }

    /**
     * Enables or disables the "Remove City" button based on the provided status.
     *
     * @param status A boolean indicating whether the "Remove City" button should be enabled (true) or disabled (false).
     */
    private void removeButtonStatus(boolean status) {
        if (status) {
            removeCityButton.setEnabled(true);
            removeCityButton.setAlpha(1);
            return;
        } else {
            removeCityButton.setEnabled(false);
            removeCityButton.setAlpha(0.2f);
        }
    }

    /**
     * Verifies whether the city entered by the user exists in the list of available cities.
     *
     * @return {@code true} if the city exists, {@code false} otherwise.
     */

    private boolean checkCityExists() {
        int index = cityNames.indexOf(city);
        return index >= 0 && index < cities.size();
    }


}
