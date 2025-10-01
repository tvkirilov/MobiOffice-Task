package pages;


import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.Waits;

/**
 * Base class for all page objects.
 * <p>
 * Provides shared driver access and common utility methods
 * for interacting with UI elements, such as waiting, clicking,
 * sending input, and checking presence.
 */
public abstract class BasePage {
    protected final AndroidDriver driver;
    protected final Waits waits;


    protected BasePage(AndroidDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
    }

    /**
     * Waits until the given element is visible on the screen.
     *
     * @param locator the {@link By} locator of the element
     * @return the visible {@link WebElement}
     */
    protected WebElement waitVisible(By locator) {
        return waits.untilVisible(locator);
    }

    /**
     * Checks if the element identified by the locator is present in the DOM.
     *
     * @param locator the {@link By} locator of the element
     * @return true if the element is found, false otherwise
     */
    protected boolean isElementPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    /**
     * Clicks on an element after waiting for it to become visible.
     *
     * @param locator the {@link By} locator of the element
     */
    protected void click(By locator) {
        waits.untilClickable(locator).click();
    }

    /**
     * Types the given text into an element after waiting for it to be visible.
     *
     * @param locator the {@link By} locator of the element
     * @param text    the input text
     */
    protected void type(By locator, String text) {
        WebElement el = waitVisible(locator);
        el.clear();
        el.sendKeys(text);
    }
}