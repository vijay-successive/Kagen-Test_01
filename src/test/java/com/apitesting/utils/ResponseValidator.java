package com.apitesting.utils;

import io.restassured.response.Response;
import org.assertj.core.api.Assertions;

/**
 * Fluent assertion wrapper for REST Assured Response objects.
 * Provides chainable methods for validating HTTP status codes, JSON fields, and response body content.
 * All assertion methods use AssertJ for richer failure messages and return this for method chaining.
 */
public class ResponseValidator {

    private final Response response;

    /**
     * Constructs a ResponseValidator wrapping the provided REST Assured Response.
     *
     * @param response the REST Assured Response to validate
     */
    public ResponseValidator(Response response) {
        this.response = response;
    }

    /**
     * Asserts that the response HTTP status code matches the expected value.
     *
     * @param expected the expected HTTP status code
     * @return this ResponseValidator for method chaining
     * @throws AssertionError if the actual status code does not match the expected value
     */
    public ResponseValidator hasStatusCode(int expected) {
        Assertions.assertThat(response.statusCode())
                  .as("Expected HTTP status %d but got %d", expected, response.statusCode())
                  .isEqualTo(expected);
        return this;
    }

    /**
     * Asserts that a JSON field at the specified path matches the expected value.
     * Uses REST Assured's JsonPath for field extraction.
     *
     * @param jsonPath the JSONPath expression (e.g., "id", "user.name", "items[0].id")
     * @param expected the expected value at the JSONPath location
     * @return this ResponseValidator for method chaining
     * @throws AssertionError if the actual field value does not match the expected value
     */
    public ResponseValidator hasField(String jsonPath, Object expected) {
        Object actual = response.jsonPath().get(jsonPath);
        Assertions.assertThat(actual)
                  .as("JSONPath '%s'", jsonPath)
                  .isEqualTo(expected);
        return this;
    }

    /**
     * Asserts that the response body contains the specified text substring.
     *
     * @param text the text to search for in the response body
     * @return this ResponseValidator for method chaining
     * @throws AssertionError if the response body does not contain the specified text
     */
    public ResponseValidator bodyContains(String text) {
        Assertions.assertThat(response.getBody().asString()).contains(text);
        return this;
    }

    /**
     * Deserializes the response body to a POJO using Jackson (via REST Assured).
     * This method breaks the chain and returns the deserialized object directly.
     *
     * @param <T> the target POJO type
     * @param clazz the Class object representing the target type
     * @return the deserialized POJO instance
     */
    public <T> T as(Class<T> clazz) {
        return response.as(clazz);
    }
}
