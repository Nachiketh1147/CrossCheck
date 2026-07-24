package com.crosscheck.service;

import java.util.List;

import com.crosscheck.dto.response.UserResponse;

public interface UserService {

    /**
     * Get user by ID.
     *
     * @param id User ID
     * @return User details
     */
    UserResponse getUserById(Long id);

    /**
     * Get user by email.
     *
     * @param email User email
     * @return User details
     */
    UserResponse getUserByEmail(String email);

    /**
     * Get all users.
     *
     * @return List of users
     */
    List<UserResponse> getAllUsers();

    /**
     * Delete user by ID.
     *
     * @param id User ID
     */
    void deleteUser(Long id);

}