package edu.uiuc.cs427app.model;


import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;
import java.util.UUID;

/**
 * This class is the model for the City.
 */
@Entity
public class CityModel {
    @NotNull
    @PrimaryKey
    @ColumnInfo(name = "cityId")
    private String cityId = UUID.randomUUID().toString();

    @ColumnInfo(name = "cityName")
    private String cityName;

    @ColumnInfo(name = "state")
    private String state;

    @ColumnInfo(name = "country")
    private String country;

    @ColumnInfo(name = "latitude")
    private double latitude;

    @ColumnInfo(name = "longitude")
    private double longitude;

    /**
     * This is the constructor for the CityModel.
     *
     * @param cityName The name of the city
     * @param state The state of the city
     * @param country The country of the city
     * @param latitude The latitude of the city
     * @param longitude The longitude of the city
     */
    public CityModel(String cityName, String state, String country, double latitude, double longitude) {
        this.cityName = cityName;
        this.state = state;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    /**
     * Overriding the equals method to compare two CityModel objects.
     */
    @Override
    public boolean equals (Object other) {
        if (other instanceof CityModel) {
            CityModel otherCity = (CityModel) other;
            if (otherCity.cityId.equals(this.cityId)
                    || (otherCity.latitude == this.latitude && otherCity.longitude == this.longitude)) {
                return true;
            }
        }
        return false;
    }

    /**
     * This method is used to get the id of the city.
     */
    public String getCityId() {
        return cityId;
    }

    /**
     * This method is used to set the id of the city.
     *
     * @param cityId The id of the city
     */
    public void setCityId(String cityId) {
        this.cityId = cityId;
    }

    /**
     * This method is used to get the name of the city.
     */
    public String getCityName() {
        return cityName;
    }

    /**
     * This method is used to set the name of the city.
     *
     * @param cityName The name of the city
     */
    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    /**
     * This method is used to get the state of the city.
     */
    public String getState() {
        return state;
    }

    /**
     * This method is used to set the state of the city.
     *
     * @param state The state of the city
     */
    public void setState(String state) {
        this.state = state;
    }

    /**
     * This method is used to get the country of the city.
     */
    public String getCountry() {
        return country;
    }

    /**
     * This method is used to set the country of the city.
     *
     * @param country The country of the city
     */
    public void setCountry(String country) {
        this.country = country;
    }

    /**
     * This method is used to get the latitude of the city.
     */
    public double getLatitude() {
        return latitude;
    }

    /**
     * This method is used to set the latitude of the city.
     *
     * @param latitude The latitude of the city
     */
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    /**
     * This method is used to get the longitude of the city.
     */
    public double getLongitude() {
        return longitude;
    }

    /**
     * This method is used to set the longitude of the city.
     *
     * @param longitude The longitude of the city
     */
    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    /**
     * Overriding the toString method to print the CityModel object.
     */
    @Override
    public String toString() {
        return "CityModel{" +
                "cityId='" + cityId + '\'' +
                ", cityName='" + cityName + '\'' +
                ", state='" + state + '\'' +
                ", country='" + country + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }








}
