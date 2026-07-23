package com.apitesting.tests;

import com.apitesting.base.BaseTest;
import com.apitesting.models.User;
import com.apitesting.utils.ResponseValidator;
import io.restassured.RestAssured;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * User API Tests demonstrating common REST API patterns.
 * Verifies CRUD (Create, Read, Update, Delete) operations on the /users endpoint.
 * Tests are designed to run against JSONPlaceholder (https://jsonplaceholder.typicode.com).
 */
@DisplayName("User API Tests")
class UserApiTest extends BaseTest {

    /**
     * Verifies that a GET request to /users returns a 200 status code
     * and the response body contains the 'id' field.
     * This test demonstrates a simple list resource retrieval.
     */
    @Test
    @DisplayName("GET /users returns 200 with list")
    void getUsers_returns200() {
        var response = RestAssured.given(requestSpec)
                .when()
                .get("/users")
                .then()
                .extract()
                .response();

        new ResponseValidator(response)
                .hasStatusCode(200)
                .bodyContains("id");
    }

    /**
     * Verifies that a GET request to /users/1 returns a 200 status code
     * and the response contains a field 'id' with value 1.
     * This test demonstrates retrieving a single resource by ID.
     */
    @Test
    @DisplayName("GET /users/1 returns 200 with correct id")
    void getUserById_returns200() {
        var response = RestAssured.given(requestSpec)
                .when()
                .get("/users/1")
                .then()
                .extract()
                .response();

        new ResponseValidator(response)
                .hasStatusCode(200)
                .hasField("id", 1);
    }

    /**
     * Verifies that a POST request to /users with a new User body
     * returns a 201 (Created) status code and the response contains an 'id' field.
     * This test demonstrates creating a new resource via POST.
     * JSONPlaceholder does not persist data but returns a mock response with id=11.
     */
    @Test
    @DisplayName("POST /users returns 201 when creating a user")
    void createUser_returns201() {
        User newUser = new User();
        newUser.setName("Test User");
        newUser.setUsername("testuser");
        newUser.setEmail("test@test.com");

        var response = RestAssured.given(requestSpec)
                .body(newUser)
                .when()
                .post("/users")
                .then()
                .extract()
                .response();

        new ResponseValidator(response)
                .hasStatusCode(201)
                .bodyContains("id");
    }

    /**
     * Verifies that a PUT request to /users/1 with an updated User body
     * returns a 200 status code.
     * This test demonstrates updating an existing resource via PUT.
     */
    @Test
    @DisplayName("PUT /users/1 returns 200 when updating a user")
    void updateUser_returns200() {
        User updatedUser = new User();
        updatedUser.setId(1);
        updatedUser.setName("Updated User");
        updatedUser.setUsername("updateduser");
        updatedUser.setEmail("updated@test.com");

        var response = RestAssured.given(requestSpec)
                .body(updatedUser)
                .when()
                .put("/users/1")
                .then()
                .extract()
                .response();

        new ResponseValidator(response)
                .hasStatusCode(200);
    }

    /**
     * Verifies that a DELETE request to /users/1 returns a 200 status code.
     * This test demonstrates deleting a resource via DELETE.
     * JSONPlaceholder returns HTTP 200 for successful DELETE operations.
     */
    @Test
    @DisplayName("DELETE /users/1 returns 200 when deleting a user")
    void deleteUser_returns200() {
        var response = RestAssured.given(requestSpec)
                .when()
                .delete("/users/1")
                .then()
                .extract()
                .response();

        new ResponseValidator(response)
                .hasStatusCode(200);
    }

    /**
     * Verifies that a GET request to /users/1 can be deserialized into a User POJO
     * and that the deserialized object contains expected non-null values.
     * This test demonstrates Jackson deserialization of complex JSON responses.
     */
    @Test
    @DisplayName("GET /users/1 deserializes to User model with non-null name")
    void getUser_deserializesToModel() {
        var response = RestAssured.given(requestSpec)
                .when()
                .get("/users/1")
                .then()
                .extract()
                .response();

        User user = new ResponseValidator(response)
                .as(User.class);

        assertThat(user).isNotNull();
        assertThat(user.getName()).isNotNull();
    }
}
