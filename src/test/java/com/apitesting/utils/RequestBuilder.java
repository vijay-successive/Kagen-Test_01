package com.apitesting.utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

/**
 * Fluent builder for constructing REST Assured RequestSpecifications with chainable customizations.
 * Takes a base RequestSpecification (typically from BaseTest) and allows per-test modifications
 * like adding bearer tokens or custom headers while preserving the base configuration.
 */
public class RequestBuilder {

    private final RequestSpecBuilder builder;

    /**
     * Constructs a RequestBuilder wrapping the provided base RequestSpecification.
     *
     * @param base the base RequestSpecification (typically from BaseTest with base URI and content type)
     */
    public RequestBuilder(RequestSpecification base) {
        this.builder = new RequestSpecBuilder().addRequestSpecification(base);
    }

    /**
     * Adds an Authorization header with Bearer token.
     *
     * @param token the bearer token value (without "Bearer " prefix)
     * @return this RequestBuilder for method chaining
     */
    public RequestBuilder withBearerToken(String token) {
        builder.addHeader("Authorization", "Bearer " + token);
        return this;
    }

    /**
     * Adds an arbitrary header to the request.
     *
     * @param name the header name
     * @param value the header value
     * @return this RequestBuilder for method chaining
     */
    public RequestBuilder withHeader(String name, String value) {
        builder.addHeader(name, value);
        return this;
    }

    /**
     * Builds and returns the final RequestSpecification.
     * Call this method after chainable customizations to get the RequestSpecification
     * ready for use in RestAssured.given(spec).
     *
     * @return the built RequestSpecification with all configured headers and inherited base settings
     */
    public RequestSpecification build() {
        return builder.build();
    }
}
