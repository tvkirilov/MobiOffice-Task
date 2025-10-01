package core;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Factory class for creating and managing a singleton instance of {@link AndroidDriver}.
 * <p>
 * Encapsulates driver initialization, capability setup, and session lifecycle.
 * Ensures that only one driver instance is active at a time.
 */
public class DriverFactory {
    private static final ThreadLocal<AndroidDriver> DRIVER = new ThreadLocal<>();

    /**
     * Returns the singleton {@link AndroidDriver} instance.
     * <p>
     * If no driver exists, this method will create one using {@link #createDriver()}.
     *
     * @return the current AndroidDriver instance
     */
    public static AndroidDriver getDriver() {
        return DRIVER.get();
    }

    /**
     * Initializes and returns a new {@link AndroidDriver} instance.
     * <p>
     * Capabilities are configured using {@link Config}, including platform name,
     * device name, UDID, app package, and activity.
     *
     * @return a newly created AndroidDriver instance
     * @throws RuntimeException if the Appium server URL is malformed
     */
    public static void createDriver() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(Config.platformName())              // "Android"
                .setDeviceName(Config.deviceName())                  // e.g., Pixel_7
                .setAppPackage(Config.appPackage())                  // com.mobisystems.office
                .setAppActivity(Config.appActivity())                // com.mobisystems.office.files.FileBrowser
                .setNoReset(Config.noReset())                        // true for faster iter
                .setNewCommandTimeout(Duration.ofSeconds(120))
                .setIgnoreHiddenApiPolicyError(true)
                .setSkipDeviceInitialization(true);

        if (!Config.udid().isBlank()) {
            options.setUdid(Config.udid());
        }

        try {
            AndroidDriver d = new AndroidDriver(new URL(Config.appiumServerUrl()), options);
            DRIVER.set(d);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL: " + Config.appiumServerUrl(), e);
        }
    }

    /**
     * Quits the current {@link AndroidDriver} session and resets the singleton reference.
     * <p>
     * Safe to call multiple times; will do nothing if no driver exists.
     */
    public static void quitDriver() {
        AndroidDriver d = DRIVER.get();
        if (d != null) {
            d.quit();
            DRIVER.remove();
        }
    }
}
