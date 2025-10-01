package pages;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;


/**
 * Represents the "My Account" page of the application.
 * <p>
 * Provides actions related to account management such as
 * verifying the page is open and signing out of the app.
 */
public class MyAccountPage extends BasePage{

    private final By btnChangePassword = AppiumBy.id("com.mobisystems.office:id/change_password");
    private final By btnSignOut=AppiumBy.id("com.mobisystems.office:id/signout_button");
    private final By btnSignOutConfirm=AppiumBy.id("android:id/button1");

    /**
     * Creates a new instance of the MyAccountPage.
     *
     * @param driver the {@link AndroidDriver} instance used to interact with the app
     */
    public MyAccountPage(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Checks if the "My Account" page is currently displayed.
     * Uses the presence of the "Change Password" button as an anchor.
     *
     * @return true if the "My Account" page is open, false otherwise
     */
    public boolean isMyAccountPageOpened() {

        waitVisible(btnChangePassword);
        return isElementPresent(btnChangePassword);
    }

    /**
     * Signs the user out of the application.
     * <p>
     * Taps the "Sign Out" button and confirms the action in the prompt.
     */
    public void signOut() {

        click(btnSignOut);
        waitVisible(btnSignOutConfirm);
        click(btnSignOutConfirm);
    }
}
