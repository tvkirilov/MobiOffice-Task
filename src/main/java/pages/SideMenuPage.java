package pages;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;


/**
 * Represents the side navigation drawer of the application.
 * <p>
 * Provides actions for interacting with the drawer, such as
 * checking its state, signing in, signing out, and closing it.
 */
public class SideMenuPage extends BasePage {

    private final By btnSignInManageAccount = AppiumBy.id("com.mobisystems.office:id/sign_in_manage_account");
    private final By drawerHeaderAvatar = io.appium.java_client.AppiumBy.id("com.mobisystems.office:id/drawer_header_photo");
    private final By headerTextUsername = AppiumBy.id("com.mobisystems.office:id/drawer_header_text_user_name");
    private final By btnBackArrow = AppiumBy.xpath(
            "//android.widget.FrameLayout[@resource-id='com.mobisystems.office:id/action_bar_root']" +
                    "//android.widget.ImageButton");

    /**
     * Creates a new instance of the SideMenuPage.
     *
     * @param driver the {@link AndroidDriver} instance used to interact with the app
     */
    public SideMenuPage(AndroidDriver driver) { super(driver); }


    /**
     * Checks if the side drawer is currently open.
     *
     * @return true if the drawer is open, false otherwise
     */
    public boolean isDrawerOpen() {

        waitVisible(drawerHeaderAvatar);
        return isElementPresent(drawerHeaderAvatar);
    }

    /**
     * Waits until the drawer is fully open before continuing.
     *
     * @return this page object for method chaining
     */
    public SideMenuPage waitUntilOpen() {
        waits.untilVisible(drawerHeaderAvatar);
        return this;
    }




    /**
     * Clicks the "Sign in / Manage account" item in the side menu.
     * <p>
     * Navigates to the {@link LoginPage}.
     *
     * @return a new instance of {@link LoginPage}
     */
    public LoginPage clickSignIn() {

        waitUntilOpen();
        click(btnSignInManageAccount);
        return new LoginPage(driver);
    }


    /**
     * Checks if the user is signed out, based on whether the
     * username text is absent from the drawer header.
     *
     * @return true if signed out, false otherwise
     */
    public boolean isSignedOut() {
        waitUntilOpen();
        return !isElementPresent(headerTextUsername);
    }

    /**
     * Closes the side drawer by clicking the back arrow button.
     */
    public void closeDrawer() {
        waits.untilVisible(btnBackArrow);
        click(btnBackArrow);
    }

    /**
     * Checks if the user is currently signed in, based on
     * whether the username is displayed in the drawer header.
     *
     * @return true if logged in, false otherwise
     */
    public boolean areWeLoggedIn() {
        waitVisible(headerTextUsername);
        return isElementPresent(headerTextUsername);
    }
}