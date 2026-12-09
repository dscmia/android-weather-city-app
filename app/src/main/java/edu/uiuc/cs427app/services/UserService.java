package edu.uiuc.cs427app.services;

import android.util.Log;

import java.util.List;

import edu.uiuc.cs427app.entity.UserCityPairDao;
import edu.uiuc.cs427app.entity.UserDao;
import edu.uiuc.cs427app.model.CityModel;
import edu.uiuc.cs427app.model.UserCityPair;
import edu.uiuc.cs427app.model.UserModel;
import edu.uiuc.cs427app.utils.DbHelper;

/**
 * This class is the service for the User.
 */
public class UserService {
    public static UserService userService;
    private UserDao userDao;
    private UserCityPairDao userCityPairDao;

    /**
     * This is the constructor of the UserService.
     *
     * @param dbHelper DbHelper
     */
    public UserService(DbHelper dbHelper) {
        if (dbHelper != null) {
            userDao = dbHelper.userDao();
            userCityPairDao = dbHelper.userCityPairDao();
        } else {
            throw new RuntimeException("DbHelper is null");
        }
    }

    /**
     * This method is used to get the instance of the UserService.
     *
     * @return userService UserService
     */
    public static UserService getInstance() {
        if (userService == null) {
            userService = new UserService(DbHelper.getInstance());
        }
        UserModel admin = new UserModel("admin", "admin", true, "default");
        return userService;
    }

    /**
     * This method is used to insert User.
     *
     * @param user UserModel
     */
    public void insertUser(UserModel user) {
        userDao.insertUser(user);
    }

    /**
     * This method is used to get User by username.
     *
     * @param username String
     * @return UserModel
     */
    public UserModel getByUsername(String username) {
        return userDao.getByUsername(username);
    }

    /**
     * This method is used to get User by userId.
     *
     * @param userId
     * @return UserModel
     */
    public UserModel getByUserId(String userId) {
        return userDao.getByUserId(userId);
    }

    /**
     * This method is used to get all the city by user.
     *
     * @param user UserModel
     * @return boolean
     */
    public List<CityModel> getCitiesByUser(UserModel user) {
        String userId = user.getUserId();
        System.out.println("User ID: " + userId);
        return userCityPairDao.getCitiesByUser(userId);
    }

    /**
     * This method is used to add a city by user.
     *
     * @param user UserModel
     * @param city CityModel
     * @return boolean
     */
    public boolean addCityByUser(UserModel user, CityModel city) {
        String userId = user.getUserId();
        String cityId = city.getCityId();
        List<CityModel> cities = getCitiesByUser(user);
        if (cities == null || cities.contains(city)) {
            Log.e("UserService", "City Null or City already exists for user");
            return false;
        }
        UserCityPair userCityPair = new UserCityPair(userId, cityId);
        userCityPairDao.insertUserCityPair(userCityPair);
        return true;
    }

    /**
     * This method is used to remove a city by user.
     *
     * @param user UserModel
     * @param city CityModel
     * @return boolean
     */
    public boolean removeCityByUser(UserModel user, CityModel city) {
        String userId = user.getUserId();
        String cityId = city.getCityId();
        List<CityModel> cities = getCitiesByUser(user);
        if (cities == null || !cities.contains(city)) {
            Log.e("UserService", "City Null or City does not exist for user");
            return false;
        }
        UserCityPair userCityPair = new UserCityPair(userId, cityId);
        userCityPairDao.deleteUserCityPair(userCityPair);
        return true;
    }






}
