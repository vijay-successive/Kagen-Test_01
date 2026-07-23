package com.apitesting.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * POJO model for User objects from REST API responses.
 * Annotated with @JsonIgnoreProperties to handle partial deserialization
 * (ignores extra fields like address, company that may be present in the API response).
 * This model matches the JSONPlaceholder /users schema:
 * https://jsonplaceholder.typicode.com/users/1
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

    private Integer id;
    private String name;
    private String username;
    private String email;
    private String phone;
    private String website;

    /**
     * Default no-arg constructor required by Jackson for deserialization.
     */
    public User() {
    }

    /**
     * All-args constructor for creating User instances with all fields.
     *
     * @param id the unique user identifier
     * @param name the user's full name
     * @param username the user's username
     * @param email the user's email address
     * @param phone the user's phone number
     * @param website the user's website URL
     */
    public User(Integer id, String name, String username, String email, String phone, String website) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.website = website;
    }

    /**
     * Gets the user's unique identifier.
     *
     * @return the user ID
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the user's unique identifier.
     *
     * @param id the user ID to set
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Gets the user's full name.
     *
     * @return the user's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the user's full name.
     *
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the user's username.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the user's username.
     *
     * @param username the username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Gets the user's email address.
     *
     * @return the email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the user's email address.
     *
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the user's phone number.
     *
     * @return the phone number
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Sets the user's phone number.
     *
     * @param phone the phone number to set
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Gets the user's website URL.
     *
     * @return the website URL
     */
    public String getWebsite() {
        return website;
    }

    /**
     * Sets the user's website URL.
     *
     * @param website the website URL to set
     */
    public void setWebsite(String website) {
        this.website = website;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", website='" + website + '\'' +
                '}';
    }
}
