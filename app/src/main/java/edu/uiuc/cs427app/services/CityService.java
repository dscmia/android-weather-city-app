package edu.uiuc.cs427app.services;


import java.util.List;

import edu.uiuc.cs427app.entity.CityDao;
import edu.uiuc.cs427app.model.CityModel;
import edu.uiuc.cs427app.utils.DbHelper;

/**
 * This class is the service for the CityModel.
 */
public class CityService {
    private CityDao cityDao;
    public static CityService cityService;

    /**
     * This method is used to get the instance of the CityService.
     * @return The instance of the CityService
     */
    public static CityService getInstance() {
        if (cityService == null) {
            cityService = new CityService(DbHelper.getInstance());
        }
        return cityService;
    }

    /**
     * This is the constructor of the CityService.
     *
     * @param dbHelper The database helper
     */
    public CityService(DbHelper dbHelper) {
        if (dbHelper == null) {
            throw new IllegalArgumentException("dbHelper cannot be null");
        }
        cityDao = dbHelper.cityDao();
    }

    /**
     * This method is used to add a city.
     *
     * @param city The city to add
     * @return True if the city is added, false otherwise
     */
    public boolean addCity(CityModel city) {
        if (cityDao.getCityByName(city.getCityName()) != null) {
            return false;
        }
        cityDao.insertCity(city);
        return true;
    }

    /**
     * This method is used to add cities.
     *
     * @param cities The cities to add
     * @return True if the cities are added, false otherwise
     */
    public boolean addCities(CityModel... cities) {
        for (CityModel city : cities) {
            if (cityDao.getCityByName(city.getCityName()) != null) {
                return false;
            }
        }
        cityDao.insertCities(cities);
        return true;
    }

    /**
     * This method is used to get all the cities.
     *
     * @return The list of all cities
     */
    public List<CityModel> getAllCities() {
        return cityDao.getAllCities();
    }

    /**
     * This method is used to get a city by its id.
     *
     * @param cityName The name of the city
     * @return The cityModel with the given name
     */
    public CityModel getCityByName(String cityName) {
        return cityDao.getCityByName(cityName);
    }

    /**
     * This method is used to delete a city by its CityModel.
     *
     * @param city The city to delete
     */
    public void deleteCity(CityModel city) {
        cityDao.deleteCity(city);
    }

}
