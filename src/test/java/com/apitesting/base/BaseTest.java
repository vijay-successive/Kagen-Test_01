package com.apitesting.base;

import com.apitesting.config.ConfigLoader;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

/**
 * Abstract base class for all REST API test classes.
 * Provides a pre-configured REST Assured RequestSpecification with base URI,
 * content type, and logging filters.
 */
public abstract class BaseTest {

    /**
     * Shared RequestSpecification inherited by all test subclasses.
     * Configured with base URI from ConfigLoader, JSON content type, and request/response logging.
     */
    protected static RequestSpecification requestSpec;

    /**
     * Initializes the shared RequestSpecification once per test class.
     * Called by JUnit 5 @BeforeAll before any test method in the subclass.
     */
    @BeforeAll
    static void globalSetup() {
        ConfigLoader config = ConfigLoader.getInstance();
        String baseUrl = config.getBaseUrl();

        // Edge case: fail fast if base.url is blank or null
        if (baseUrl == null || baseUrl.isBlank()) {
            throw new IllegalArgumentException("base.url must not be blank");
        }

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                // Auth injection point: uncomment and configure when needed
                // .addHeader("Authorization", "Bearer " + config.get("auth.token"))
                .build();

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
