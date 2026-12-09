package edu.uiuc.cs427app.entity;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import edu.uiuc.cs427app.model.UserModel;

/**
 * This class is the Data Access Object for the User.
 */
@Dao
public interface UserDao {

    /**
     * This method is used to get the user by username.
     *
     * @param username
     * @return
     */
    @Query("SELECT * FROM UserModel WHERE username = :username")
    UserModel getByUsername(String username);

    /**
     * This method is used to insert a user.
     *
     * @param user
     */
    @Insert()
    void insertUser(UserModel user);

    /**
     * This method is used to delete a user.
     *
     * @param user
     */
    @Delete
    void deleteUser(UserModel user);

    /**
     * This method is used to get the user by userId.
     *
     * @param userId
     * @return UserModel
     */
    @Query("SELECT * FROM UserModel WHERE userId = :userId")
    UserModel getByUserId(String userId);
}
