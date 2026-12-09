package edu.uiuc.cs427app.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;


import androidx.navigation.ui.AppBarConfiguration;
import edu.uiuc.cs427app.R;
import edu.uiuc.cs427app.databinding.ActivityMainBinding;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.CityService;
import edu.uiuc.cs427app.services.UserService;
import edu.uiuc.cs427app.utils.ThemeHelper;

import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/**
 * MainActivity displays the main page of the application, listing the user's saved cities.
 * The user can view detailed information about a city, edit their list of cities, or log out.
 */
public class MainActivity extends AppCompatActivity {
    String username, userId; // The username of the user & the user id
    private List<String> cities = new ArrayList<>(); // The list of cities

    /**
     * Called when the activity is created. Initializes the UI components, populates the list of cities,
     * and sets up event listeners for buttons.
     *
     * @param savedInstanceState A Bundle object containing the activity's previously saved state, if any.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        initPage();
        super.onCreate(savedInstanceState);
        ListView lv = (ListView) findViewById(R.id.city_content);
        generateListContent(username);
        lv.setAdapter(new CityListAdapter(this, R.layout.list_city, cities));
        Button editCityBtn = findViewById(R.id.edit_city);
        Button logoutBtn = findViewById(R.id.LogOff);
        /**
         * This method is set for listening to the edit city button.
         */
        editCityBtn.setOnClickListener(new View.OnClickListener() {
            /**
             * Navigates to AddCityActivity when the "Edit City" button is clicked.
             *
             * @param v The View representing the clicked button.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddCityActivity.class);
                intent.putExtra("username", username);
                intent.putExtra("userId", userId);
                startActivity(intent);
            }
        });

        /**
         * This method is set for listening to the logout button.
         */
        logoutBtn.setOnClickListener(new View.OnClickListener() {
            /**
             * Logs the user out and navigates back to LoginActivity when the "Logout" button is clicked.
             *
             * @param v The View representing the clicked button.
             */

            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }

    /**
     * Populates the list of cities associated with the logged-in user.
     *
     * @param username The username of the logged-in user.
     */
    public void generateListContent(String username) {
        UserModel user = UserService.getInstance().getByUsername(username);
        System.out.println(user);
        // Get the cities that the user has
        UserService.getInstance().getCitiesByUser(user).forEach(city -> {
            cities.add(city.getCityName());
        });
    }


    /**
     * Custom ArrayAdapter class for rendering the list of cities in a ListView.
     */
    private class CityListAdapter extends ArrayAdapter<String> {
        private int layout;
        private List<String> cities;

        /**
         * Constructor for the CityListAdapter.
         *
         * @param context  The context in which the adapter is used.
         * @param resource The resource ID of the layout for each list item.
         * @param objects  The list of city names to be displayed.
         */
        private CityListAdapter(Context context, int resource, List<String> objects) {
            super(context, resource, objects);
            cities = objects;
            layout = resource;
        }

        /**
         * Generates the view for each item in the city list.
         *
         * @param position    The position of the item in the list.
         * @param convertView The recycled view to populate.
         * @param parent      The parent ViewGroup containing this view.
         * @return The generated View for the list item.
         */
        @Override
        public View getView(final int position, View convertView, ViewGroup parent) {
            CityHolder mainViewHolder = null;
            if (convertView == null) {
                LayoutInflater inflater = LayoutInflater.from(getContext());
                convertView = inflater.inflate(layout, parent, false);
                CityHolder viewHolder = new CityHolder();
                viewHolder.title = convertView.findViewById(R.id.city_name);
                viewHolder.button = convertView.findViewById(R.id.detail_btn);
                convertView.setTag(viewHolder);
            }
            mainViewHolder = (CityHolder) convertView.getTag();
            /**
             * This method is set for listening to the mainView button.
             */
            mainViewHolder.button.setOnClickListener(new View.OnClickListener() {
                /**
                 * Navigates to DetailsActivity when the "Details" button for a city is clicked.
                 *
                 * @param v The View representing the clicked button.
                 */
                @Override
                public void onClick(View v) {
                    Log.d("CityListAdapter", "Button clicked");
                    Intent intent = new Intent(getContext(), DetailsActivity.class);
                    intent.putExtra("username", username);
                    intent.putExtra("userId", userId);
                    intent.putExtra("city", cities.get(position));
                    getContext().startActivity(intent);
                }
            });
            mainViewHolder.title.setText(cities.get(position));
            return convertView;
        }
    }

    /**
     * This class is used to hold the city information.
     */
    public class CityHolder {
        TextView title;
        Button button;
    }

    /**
     * Initializes the main page by setting the theme, title, and content view.
     */
    private void initPage() {
        Bundle bundle = getIntent().getExtras();
        assert bundle != null;
        username = bundle.getString("username");
        userId = bundle.getString("userId");
        ThemeHelper theme = new ThemeHelper(userId);
        setTheme(theme.getTheme());
        setContentView(R.layout.activity_main);
        setTitle(username != null ? "Team 14 - " + username : "Team 14");
    }
}

