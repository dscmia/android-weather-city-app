package edu.uiuc.cs427app.entity;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import edu.uiuc.cs427app.model.CityModel;
import edu.uiuc.cs427app.model.UserCityPair;

import java.util.List;

/**
 * This class is the Data Access Object for the UserCityPair.
 */
@Dao
public interface UserCityPairDao {

    /**
     * This method is used to insert a UserCityPair into the database.
     *
     * @param userCityPair The UserCityPair to insert
     */
    @Insert
    void insertUserCityPair(UserCityPair userCityPair);

    /**
     * This method is used for inserting multiple UserCityPairs.
     *
     * @param userCityPairs The UserCityPairs to insert
     */
    @Insert
    void insertUserCityPairs(UserCityPair... userCityPairs);

    /**
     * This method is used to delete a UserCityPair from the database.
     *
     * @param userCityPair The UserCityPair to delete
     */
    @Delete
    void deleteUserCityPair(UserCityPair userCityPair);

    /**
     * This method is used for deleting multiple UserCityPairs.
     *
     * @param userCityPairs The UserCityPairs to delete
     */
    @Delete
    void deleteUserCityPairs(UserCityPair... userCityPairs);

    /**
     * This method is used to get all the UserCityPairs using userId.
     *
     * @param userId The id of the user
     * @return The list of UserCityPairs with the given userId
     */
    @Query("SELECT cm.* FROM CityModel cm JOIN UserCityPair uc " +
            "ON uc.cityId = cm.cityId WHERE uc.userId = :userId")
    List<CityModel> getCitiesByUser(String userId);
}
