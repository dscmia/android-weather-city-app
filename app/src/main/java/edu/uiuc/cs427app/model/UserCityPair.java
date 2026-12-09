package edu.uiuc.cs427app.model;

import androidx.room.Entity;

import org.jetbrains.annotations.NotNull;

/**
 * This class is the model for the UserCityPair.
 */
@Entity(primaryKeys = {"userId", "cityId"})
public class UserCityPair {
    @NotNull
    private String userId;

    @NotNull
    private String cityId;

    /**
     * This is the constructor for the UserCityPair.
     *
     * @param userId The id of the user
     * @param cityId The id of the city
     */
    public UserCityPair(String userId, String cityId) {
        this.userId = userId;
        this.cityId = cityId;
    }

    /**
     * This is the getter for the userId.
     * @return The userId
     */
    public String getUserId() {
        return userId;
    }

    /**
     * This is the getter for the cityId.
     *
     * @return The cityId
     */
    public String getCityId() {
        return cityId;
    }

    /**
     * This is the setter for the userId.
     *
     * @param userId The userId
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }

    /**
     * This is the setter for the cityId.
     *
     * @param cityId The cityId
     */
    public void setCityId(String cityId) {
        this.cityId = cityId;
    }
}


