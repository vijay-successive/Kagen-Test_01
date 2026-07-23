package com.apitesting.tests;

import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ResponseBody;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.apitesting.utils.ResponseValidator;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Unit tests for ResponseValidator utility class.
 * Uses Mockito to mock io.restassured.response.Response and validates
 * that ResponseValidator correctly wraps and delegates assertion logic.
 */
@DisplayName("ResponseValidator Unit Tests")
class ResponseValidatorTest {

    /**
     * Test that hasStatusCode(200) passes when response status code is 200.
     */
    @Test
    @DisplayName("statusCode200Passes - hasStatusCode(200) does not throw when status is 200")
    void statusCode200Passes() {
        // Arrange
        Response mockResponse = mock(Response.class);
        when(mockResponse.statusCode()).thenReturn(200);

        // Act & Assert - should not throw
        ResponseValidator validator = new ResponseValidator(mockResponse);
        validator.hasStatusCode(200);
    }

    /**
     * Test that hasStatusCode(404) throws AssertionError when response status code is 200.
     */
    @Test
    @DisplayName("statusCode404Throws - hasStatusCode(404) throws AssertionError when status is 200")
    void statusCode404Throws() {
        // Arrange
        Response mockResponse = mock(Response.class);
        when(mockResponse.statusCode()).thenReturn(200);

        // Act & Assert
        ResponseValidator validator = new ResponseValidator(mockResponse);
        assertThrows(AssertionError.class, () -> validator.hasStatusCode(404));
    }

    /**
     * Test that bodyContains('id') passes when response body contains 'id'.
     */
    @Test
    @DisplayName("bodyContainsPasses - bodyContains('id') does not throw when body contains 'id'")
    void bodyContainsPasses() {
        // Arrange
        Response mockResponse = mock(Response.class);
        ResponseBody mockBody = mock(ResponseBody.class);
        when(mockResponse.getBody()).thenReturn(mockBody);
        when(mockBody.asString()).thenReturn("{\"id\":1}");

        // Act & Assert - should not throw
        ResponseValidator validator = new ResponseValidator(mockResponse);
        validator.bodyContains("id");
    }

    /**
     * Test that hasField('id', 1) passes when jsonPath returns the expected value.
     */
    @Test
    @DisplayName("hasFieldPasses - hasField('id', 1) does not throw when field equals expected value")
    void hasFieldPasses() {
        // Arrange
        Response mockResponse = mock(Response.class);
        JsonPath mockJsonPath = mock(JsonPath.class);
        when(mockResponse.jsonPath()).thenReturn(mockJsonPath);
        when(mockJsonPath.get("id")).thenReturn(1);

        // Act & Assert - should not throw
        ResponseValidator validator = new ResponseValidator(mockResponse);
        validator.hasField("id", 1);
    }
}
