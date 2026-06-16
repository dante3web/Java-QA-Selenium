package com.autoqa.data;

public class TestData {

    // Login credentials — can be overridden via env vars in CI
    public static final String USERNAME = getEnvOrDefault("QA_USERNAME", "Admin");
    public static final String PASSWORD = getEnvOrDefault("QA_PASSWORD", "admin123");

    // User creation form data
    public static final String USER_ROLE = "Admin";
    public static final String STATUS = "Enabled";
    public static final String EMPLOYEE_NAME = "Ravi";
    public static final String NEW_USERNAME  = getEnvOrDefault("QA_NEW_USERNAME", "TestUser_" + System.currentTimeMillis());
    public static final String USER_PASSWORD = getEnvOrDefault("QA_NEW_USER_PASSWORD", "Admin@12345");

    private static String getEnvOrDefault(String envKey, String defaultValue) {
        String value = System.getenv(envKey);
        return (value != null && !value.isBlank()) ? value : defaultValue;
    }
}
