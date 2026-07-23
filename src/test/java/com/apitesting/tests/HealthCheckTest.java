package com.apitesting.tests;

import com.apitesting.base.BaseTest;
import com.apitesting.utils.ResponseValidator;
import io.restassured.RestAssured;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Health Check Tests for API availability.
 * Verifies that the API is reachable and responding with expected status codes.
 */
@DisplayName("Health Check Tests")
class HealthCheckTest extends BaseTest {

    /**
     * Verifies that the API is reachable by performing a simple GET request to /posts/1.
     * Asserts that the response has HTTP status 200.
     */
    @Test
    @DisplayName("API is reachable - GET /posts/1 returns 200")
    void apiIsReachable() {
        var response = RestAssured.given(requestSpec)
                .when()
                .get("/posts/1")
                .then()
                .extract()
                .response();

        new ResponseValidator(response)
                .hasStatusCode(200);
    }
}
