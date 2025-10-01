package core;


public class Config {
    // Override via -DsystemProp or environment variables as needed
    /**
     * Returns the Appium server base URL.
     * <p><b>System property:</b> {@code appiumServerUrl}<br>
     * <b>Env var:</b> {@code APPIUM_SERVER_URL}<br>
     * <b>Default:</b> {@code http://127.0.0.1:4723}
     *
     * @return Appium server URL (e.g., {@code http://127.0.0.1:4723})
     */
    public static String appiumServerUrl() {
        return System.getProperty("appiumServerUrl", env("APPIUM_SERVER_URL", "http://127.0.0.1:4723"));
    }

    /**
     * Returns the target platform name for Appium.
     * <p><b>System property:</b> {@code platformName}<br>
     * <b>Env var:</b> {@code PLATFORM_NAME}<br>
     * <b>Default:</b> {@code Android}
     *
     * @return platform name (e.g., {@code Android}, {@code iOS})
     */
    public static String platformName() {
        return System.getProperty("platformName", env("PLATFORM_NAME", "Android"));
    }

    /**
     * Returns a human-readable device name.
     * <p><b>System property:</b> {@code deviceName}<br>
     * <b>Env var:</b> {@code DEVICE_NAME}<br>
     * <b>Default:</b> {@code Pixel 8}
     *
     * @return device name string
     */
    public static String deviceName() {
        return System.getProperty("deviceName", env("DEVICE_NAME", "Pixel 8"));
    }

    /**
     * Returns the device UDID used by Appium to target a specific device/emulator.
     * <p><b>System property:</b> {@code udid}<br>
     * <b>Env var:</b> {@code UDID}<br>
     * <b>Default:</b> {@code emulator-5554}
     *
     * @return UDID string
     */
    public static String udid() {
        return System.getProperty("udid", env("UDID", "emulator-5554"));
    }

    /**
     * Returns the Android application package under test.
     * <p><b>System property:</b> {@code appPackage}<br>
     * <b>Env var:</b> {@code APP_PACKAGE}<br>
     * <b>Default:</b> {@code com.mobisystems.office}
     *
     * @return application package name
     */
    public static String appPackage() {
        return System.getProperty("appPackage", env("APP_PACKAGE", "com.mobisystems.office"));
    }

    /**
     * Returns the Android launch activity for the app under test.
     * <p><b>System property:</b> {@code appActivity}<br>
     * <b>Env var:</b> {@code APP_ACTIVITY}<br>
     * <b>Default:</b> {@code com.mobisystems.office.files.FileBrowser}
     *
     * @return fully-qualified activity name
     */
    public static String appActivity() {
        return System.getProperty("appActivity", env("APP_ACTIVITY", "com.mobisystems.office.files.FileBrowser"));
    }

    /**
     * Indicates whether Appium should preserve app state between sessions.
     * <p><b>System property:</b> {@code noReset}<br>
     * <b>Env var:</b> {@code NO_RESET}<br>
     * <b>Default:</b> {@code true}
     *
     * @return {@code true} to skip resetting app state; otherwise {@code false}
     */
    public static boolean noReset() {
        return Boolean.parseBoolean(System.getProperty("noReset", env("NO_RESET", "true")));
    }

    /**
     * Returns the test user email to be used in authentication scenarios.
     * <p><b>System property:</b> {@code testUserEmail}<br>
     * <b>Env var:</b> {@code TEST_USER_EMAIL}<br>
     * <b>Default:</b> {@code testuser1@gmail.com}
     *
     * @return test user email
     */
    public static String testUserEmail() { return System.getProperty("testUserEmail", env("TEST_USER_EMAIL", "testuser1@gmail.com")); }

    /**
     * Returns the test user password to be used in authentication scenarios.
     * <p><b>System property:</b> {@code testUserPassword}<br>
     * <b>Env var:</b> {@code TEST_USER_PASSWORD}<br>
     * <b>Default:</b> {@code 1234test}
     *
     * @return test user password
     */
    public static String testUserPassword() { return System.getProperty("testUserPassword", env("TEST_USER_PASSWORD", "1234test")); }

    /**
     * Reads an environment variable with a default fallback.
     * <p>
     * <b>Note:</b> Internal helper used by other getters.
     *
     * @param key environment variable name
     * @param def default value if the variable is missing or blank
     * @return the environment value or the provided default
     */
    private static String env(String key, String def) {
        String val = System.getenv(key);
        return val != null && !val.isBlank() ? val : def;
    }
}