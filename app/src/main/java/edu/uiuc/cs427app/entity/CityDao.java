package edu.uiuc.cs427app.entity;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

import edu.uiuc.cs427app.model.CityModel;

/**
 * This class is the Data Access Object for the CityModel.
 */
@Dao
public interface CityDao {

    /**
     * This method is used to get a city by its id.
     *
     * @param cityId The id of the city
     * @return The city with the given id
     */
    @Query("SELECT * FROM CityModel WHERE cityId = :cityId")
    CityModel getCityById(String cityId);

    /**
     * This method is used to get a city by its name.
     *
     * @param cityName The name of the city
     * @return The city with the given name
     */
    @Query("SELECT * FROM CityModel WHERE cityName = :cityName")
    CityModel getCityByName(String cityName);

    /**
     * This method is used to get a city by its location.
     *
     * @param latitude The latitude of the city
     * @param longitude The longitude of the city
     * @return The city with the given location
     */
    @Query("SELECT * FROM CityModel WHERE latitude = :latitude AND longitude = :longitude")
    CityModel getCityBySLocation(Double latitude, Double longitude);

    /**
     * This method is used to insert a city into the database.
     *
     * @param city The city to insert
     */
    @Insert
    void insertCity(CityModel city);

    /**
     * This method is used to insert cities into the database.
     *
     * @param cities The cities to insert
     */
    @Insert
    void insertCities(CityModel... cities);

    /**
     * This method is used to delete a city from the database.
     *
     * @param city The city to delete
     */
    @Delete
    void deleteCity(CityModel city);

    /**
     * This method is used to get all the cities from the database.
     *
     * @return The list of all cities
     */
    @Query("SELECT * FROM CityModel")
    List<CityModel> getAllCities();
}
