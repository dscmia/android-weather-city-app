package edu.uiuc.cs427app.model;

import androidx.room.Embedded;
import androidx.room.Junction;
import androidx.room.Relation;

import java.util.List;

/**
 * This class is the model for the UserCityRef.
 */
public class UserCityRef {
    @Embedded
    public UserModel user;
    @Relation(
            parentColumn = "userId",
            entityColumn = "cityId",
            associateBy = @Junction(UserCityPair.class)
    )
    public List<CityModel> cities;
}
