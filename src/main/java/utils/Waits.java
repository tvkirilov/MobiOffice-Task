package utils;


import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

/**
 * Utility class providing explicit wait methods for Appium tests.
 * <p>
 * Wraps {@link WebDriverWait} with common conditions like
 * visibility and clickability of elements.
 */
public class Waits {
    private final AndroidDriver driver;
    private final WebDriverWait wait;


    /**
     * Creates a new Waits instance with a default 20-second timeout.
     *
     * @param driver the {@link AndroidDriver} used to interact with the app
     */
    public Waits(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    /**
     * Waits until the given element is visible on the screen.
     *
     * @param locator the {@link By} locator of the element
     * @return the visible {@link WebElement}
     */
    public WebElement untilVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    /**
     * Waits until the given element is clickable (visible and enabled).
     *
     * @param locator the {@link By} locator of the element
     * @return the clickable {@link WebElement}
     */
    public WebElement untilClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
}