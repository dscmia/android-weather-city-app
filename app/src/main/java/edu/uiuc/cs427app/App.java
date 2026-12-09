package edu.uiuc.cs427app;

import android.app.Application;
import android.content.Context;

import edu.uiuc.cs427app.model.CityModel;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.CityService;
import edu.uiuc.cs427app.services.UserService;
import edu.uiuc.cs427app.utils.DbHelper;

/**
 * This class is the main application class.
 */
public class App extends Application {
    public static Context mContext;
    private UserService userService;

    private CityService cityService;

    /**
     * This method is used to create the application.
     */
    public void onCreate() {
        super.onCreate();
        mContext = getApplicationContext();
        DbHelper.createInstance(mContext);
        DbHelper.cleanInstance(mContext);
        initUserDb();
        initCityDb();
    }

    /**
     * This method is used to initialize the user database.
     */
    public void initUserDb() {
        userService = UserService.getInstance();
        UserModel admin = new UserModel("admin", "admin", true, "Purple");
        userService.insertUser(admin);
    }

    /**
     * This method is used to initialize the city database.
     */
    public void initCityDb() {
        cityService = CityService.getInstance();
        // San Francisco, CA, USA
        CityModel sanFran = new CityModel("San Fransisco", "CA", "US", 37.773972f, -122.431297f);

        // Champaign, IL, USA
        CityModel champaign = new CityModel("Champaign", "IL", "US", 40.116420f, -88.243383f);

        // New York, NY, USA
        CityModel newYork = new CityModel("New York", "NY", "US", 40.712776f, -74.005974f);

        // Los Angeles, CA, USA
        CityModel losAngeles = new CityModel("Los Angeles", "CA", "US", 34.052235f, -118.243683f);

        // Chicago, IL, USA
        CityModel chicago = new CityModel("Chicago", "IL", "US", 41.878113f, -87.629799f);

        // Houston, TX, USA
        CityModel houston = new CityModel("Houston", "TX", "US", 29.760427f, -95.369804f);

        // Miami, FL, USA
        CityModel miami = new CityModel("Miami", "FL", "US", 25.761681f, -80.191788f);

        // Seattle, WA, USA
        CityModel seattle = new CityModel("Seattle", "WA", "US", 47.606209f, -122.332069f);

        // Boston, MA, USA
        CityModel boston = new CityModel("Boston", "MA", "US", 42.360081f, -71.058884f);

        // Denver, CO, USA
        CityModel denver = new CityModel("Denver", "CO", "US", 39.739236f, -104.990250f);

        // Phoenix, AZ, USA
        CityModel phoenix = new CityModel("Phoenix", "AZ", "US", 33.448376f, -112.074036f);

        // Atlanta, GA, USA
        CityModel atlanta = new CityModel("Atlanta", "GA", "US", 33.749001f, -84.387978f);

        // Philadelphia, PA, USA
        CityModel philadelphia = new CityModel("Philadelphia", "PA", "US", 39.952583f, -75.165222f);

        // Las Vegas, NV, USA
        CityModel lasVegas = new CityModel("Las Vegas", "NV", "US", 36.169941f, -115.139832f);

        // Austin, TX, USA
        CityModel austin = new CityModel("Austin", "TX", "US", 30.267153f, -97.743057f);

        // San Diego, CA, USA
        CityModel sanDiego = new CityModel("San Diego", "CA", "US", 32.715736f, -117.161087f);

        // Dallas, TX, USA
        CityModel dallas = new CityModel("Dallas", "TX", "US", 32.776665f, -96.796989f);

        cityService.addCities(sanFran, champaign, newYork, losAngeles, chicago, houston, miami, seattle, boston, denver, phoenix, atlanta, philadelphia, lasVegas, austin, sanDiego, dallas);
    }
}
