package edu.uiuc.cs427app.utils;


import androidx.room.Database;
import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import edu.uiuc.cs427app.entity.CityDao;
import edu.uiuc.cs427app.entity.UserCityPairDao;
import edu.uiuc.cs427app.entity.UserDao;
import edu.uiuc.cs427app.model.CityModel;
import edu.uiuc.cs427app.model.UserCityPair;
import edu.uiuc.cs427app.model.UserModel;

/**
 * This class is the DbHelper for the application.
 */
@Database(entities = {UserModel.class, CityModel.class, UserCityPair.class}, version = 1)
public abstract class DbHelper extends RoomDatabase {
    private static DbHelper dbHelper;

    public abstract UserDao userDao();

    public abstract CityDao cityDao();

    public abstract UserCityPairDao userCityPairDao();

    /**
     * This method is used to get the instance of the DbHelper.
     *
     * @return The instance of the DbHelper
     */
    public static DbHelper getInstance() {
        return dbHelper;
    }

    /**
     * This method is used to create the instance of the DbHelper.
     *
     * @param context The context
     * @return The instance of the DbHelper
     */
    public static DbHelper createInstance(Context context) {
        if (dbHelper == null) {
            dbHelper = Room.databaseBuilder(context.getApplicationContext(), DbHelper.class, "app.db")
                    .allowMainThreadQueries().fallbackToDestructiveMigration().build();
        }
        return dbHelper;
    }

    /**
     * This method is used to clean the instance of the DbHelper.
     *
     * @param context The context
     */
    public static void cleanInstance(Context context) {
        if (dbHelper != null) {
            dbHelper.close();
            context.deleteDatabase("app.db");
        }
    }
}
