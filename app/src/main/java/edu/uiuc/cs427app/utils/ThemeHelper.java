package edu.uiuc.cs427app.utils;

import android.content.res.Resources;
import android.util.Log;

import edu.uiuc.cs427app.R;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.services.UserService;

/**
 * This class is the helper for the theme.
 */
public class ThemeHelper {
    private static String theme;
    private static ThemeHelper instance = null;

    /**
     * This is the constructor of the ThemeHelper.
     *
     * @param userId The userId
     */
    public ThemeHelper(String userId) {
        UserModel user = UserService.getInstance().getByUserId(userId);
        Log.d("ThemeHelper", "User: " + user);
        theme = user.getTheme();
        Log.d("ThemeHelper", "Theme: " + theme);
    }

    /**
     * This method is used to get theme according to the user.
     *
     * @return The instance of the ThemeHelper
     */
    public int getTheme() {
        System.out.println("Theme: " + theme);
        switch (theme) {
            case "Green":
                return R.style.Theme_DefaultGreenTheme;
            case "Teal":
                return R.style.Theme_DefaultTealTheme;
            case "Red":
                return R.style.Theme_DefaultRedTheme;
            case "Purple":
                return R.style.Theme_DefaultPurpleTheme;
        }
        return R.style.Theme_DefaultPurpleTheme;
    }
}
