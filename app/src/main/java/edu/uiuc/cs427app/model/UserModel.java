package edu.uiuc.cs427app.model;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * This class is the model for the User.
 */
@Entity
public class UserModel {
    @NotNull
    @PrimaryKey
    @ColumnInfo(name = "userId")
    private String userId = UUID.randomUUID().toString();

    @ColumnInfo(name = "username")
    private String username;

    @ColumnInfo(name = "password")
    private String password;

    @ColumnInfo(name = "status")
    private boolean status;

    @ColumnInfo(name = "theme")
    private String theme;


    /**
     * This is the constructor of the UserModel.
     *
     * @param username The username
     * @param password The password
     * @param status The status
     * @param theme The theme
     */
    public UserModel(String username, String password, boolean status, String theme) {
        this.username = username;
        this.password = password;
        this.status = status;
        this.theme = theme;
    }

    /**
     * This method is used to get the userId.
     *
     * @return userId
     */
    @NonNull
    public String getUserId() {
        return userId;
    }

    /**
     * This method is used to set the userId.
     *
     * @param userId The userId
     */
    public void setUserId(@NonNull String userId) {
        this.userId = userId;
    }

    /**
     * This method is used to get the username.
     *
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * This method is used to set the username.
     *
     * @param username The username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * This method is used to get the password.
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * This method is used to set the password.
     *
     * @param password The password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * This method is used to get the status.
     * @return status
     */
    public boolean isStatus() {
        return status;
    }

    /**
     * This method is used to set the status.
     *
     * @param status The status
     */
    public void setStatus(boolean status) {
        this.status = status;
    }

    /**
     * This method is used to get the theme.
     *
     * @return theme
     */
    public String getTheme() {
        return theme;
    }

    /**
     * This method is used to set the theme.
     *
     * @param theme The theme
     */
    public void setTheme(String theme) {
        this.theme = theme;
    }

    /**
     * This method overrides the equals method.
     *
     * @return boolean
     */
    @Override
    public boolean equals(Object other) {
        if (!(other instanceof UserModel)) {
            return false;
        }
        UserModel user = (UserModel) other;
        if (user == null) {
            return false;
        }
        return user.userId.equals(this.userId) || Objects.equals(user.username, this.username);
    }

    /**
     * Override the toString method.
     *
     * @return String
     */
    @NonNull
    @Override
    public String toString() {
        return "UserModel{" +
                "userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", status=" + status +
                ", theme='" + theme + '\'' +
                '}';
    }
}
