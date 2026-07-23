package com.apitesting.tests;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.apitesting.utils.RequestBuilder;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for RequestBuilder utility class.
 * Verifies that the fluent builder correctly adds headers (especially Bearer tokens)
 * to the RequestSpecification.
 */
@DisplayName("RequestBuilder Unit Tests")
class RequestBuilderTest {

    /**
     * Custom filter that captures request headers for inspection.
     * This filter is used to verify that headers are correctly set by RequestBuilder
     * before the request is actually sent to the server.
     */
    private static class HeaderCapturingFilter implements Filter {
        String capturedAuthHeader;

        @Override
        public io.restassured.response.Response filter(
                FilterableRequestSpecification requestSpec,
                FilterableResponseSpecification responseSpec,
                FilterContext ctx) {
            // Capture the Authorization header from the request before it is sent
            capturedAuthHeader = requestSpec.getHeaders().getValue("Authorization");
            // Continue with the filter chain (execute the request)
            return ctx.next(requestSpec, responseSpec);
        }
    }

    /**
     * Test that withBearerToken(String token) correctly adds an Authorization header
     * with the value "Bearer {token}".
     *
     * Creates a minimal base RequestSpecification, passes it to RequestBuilder,
     * calls withBearerToken('test-token').build(), and verifies the result contains
     * the Authorization header with the correct value using a spy filter that
     * captures the header during request execution.
     */
    @Test
    @DisplayName("withBearerTokenAddsAuthHeader - withBearerToken('test-token') adds Authorization: Bearer test-token header")
    void withBearerTokenAddsAuthHeader() {
        // Arrange - Create a minimal base RequestSpecification
        RequestSpecification baseSpec = new RequestSpecBuilder()
                .setBaseUri("http://localhost")
                .build();

        // Act - Build a spec with bearer token using the RequestBuilder fluent API
        RequestSpecification builtSpec = new RequestBuilder(baseSpec)
                .withBearerToken("test-token")
                .build();

        // Create a filter to capture headers during request execution
        HeaderCapturingFilter headerCapturingFilter = new HeaderCapturingFilter();
        RequestSpecification specWithFilter = new RequestSpecBuilder()
                .addRequestSpecification(builtSpec)
                .addFilter(headerCapturingFilter)
                .build();

        // Make a request to verify the header is present
        // Use a real public endpoint to ensure the filter executes
        try {
            given(specWithFilter)
                    .when()
                    .get("https://jsonplaceholder.typicode.com/posts/1")
                    .then()
                    .statusCode(200);
        } catch (Exception e) {
            // Network errors are acceptable - the goal is to trigger the filter
            // which captures the header before the request is sent
        }

        // Assert - Verify the Authorization header was added with the correct Bearer token
        assertThat(headerCapturingFilter.capturedAuthHeader)
                .as("RequestBuilder.withBearerToken('test-token') should add Authorization header with value 'Bearer test-token'")
                .isEqualTo("Bearer test-token");
    }

}
