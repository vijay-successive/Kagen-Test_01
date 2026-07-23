package com.apitesting.tests;

import com.apitesting.config.ConfigLoader;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ConfigLoader singleton utility.
 * Tests configuration loading from properties files and environment switching.
 */
@DisplayName("ConfigLoader Tests")
class ConfigLoaderTest {

    private String originalEnvProperty;

    /**
     * Setup: Save the original 'env' system property and reset the ConfigLoader singleton.
     * This ensures each test starts with a clean slate.
     */
    @BeforeEach
    void setUp() {
        // Save original env property value (if it exists)
        originalEnvProperty = System.getProperty("env");

        // Reset the ConfigLoader singleton via reflection
        try {
            Field instanceField = ConfigLoader.class.getDeclaredField("instance");
            instanceField.setAccessible(true);
            instanceField.set(null, null);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to reset ConfigLoader singleton: " + e.getMessage(), e);
        }
    }

    /**
     * Cleanup: Restore the original 'env' system property and reset the singleton.
     * This ensures no test pollution carries over to subsequent tests.
     */
    @AfterEach
    void tearDown() {
        // Reset the ConfigLoader singleton
        try {
            Field instanceField = ConfigLoader.class.getDeclaredField("instance");
            instanceField.setAccessible(true);
            instanceField.set(null, null);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to reset ConfigLoader singleton: " + e.getMessage(), e);
        }

        // Restore original env property
        if (originalEnvProperty != null) {
            System.setProperty("env", originalEnvProperty);
        } else {
            System.clearProperty("env");
        }
    }

    /**
     * Test that ConfigLoader loads the dev configuration by default.
     * When the 'env' system property is not set, ConfigLoader should read
     * config-dev.properties and return the base URL from that file.
     */
    @Test
    @DisplayName("Should load dev config by default when 'env' property is not set")
    void loadDevConfigByDefault() {
        // Clear the 'env' system property to ensure default behavior
        System.clearProperty("env");

        // Reset singleton to force reload with cleared property
        try {
            Field instanceField = ConfigLoader.class.getDeclaredField("instance");
            instanceField.setAccessible(true);
            instanceField.set(null, null);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to reset ConfigLoader singleton: " + e.getMessage(), e);
        }

        // Get the ConfigLoader instance (should load config-dev.properties)
        ConfigLoader configLoader = ConfigLoader.getInstance();
        String baseUrl = configLoader.getBaseUrl();

        // Assert that the base URL matches what's in config-dev.properties
        assertEquals(
                "https://jsonplaceholder.typicode.com",
                baseUrl,
                "ConfigLoader should load base URL from config-dev.properties by default"
        );
    }

    /**
     * Test that ConfigLoader throws RuntimeException when an unknown environment is specified.
     * When the 'env' system property is set to an unknown value (e.g., 'unknown-xyz'),
     * ConfigLoader should throw a RuntimeException with a message containing the
     * missing properties filename.
     */
    @Test
    @DisplayName("Should throw RuntimeException when unknown environment is specified")
    void throwsOnUnknownEnv() {
        // Set the 'env' system property to a non-existent environment
        System.setProperty("env", "unknown-xyz");

        // Reset singleton to force reload with new env property
        try {
            Field instanceField = ConfigLoader.class.getDeclaredField("instance");
            instanceField.setAccessible(true);
            instanceField.set(null, null);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to reset ConfigLoader singleton: " + e.getMessage(), e);
        }

        // Assert that instantiating ConfigLoader throws RuntimeException
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                ConfigLoader::getInstance,
                "ConfigLoader.getInstance() should throw RuntimeException for unknown environment"
        );

        // Verify the exception message contains the expected config filename
        assertTrue(
                exception.getMessage().contains("config-unknown-xyz.properties"),
                "Exception message should contain the missing config filename 'config-unknown-xyz.properties'. " +
                "Actual message: " + exception.getMessage()
        );
    }
}
