package pages;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;


/**
 * Represents the Login Page of the application.
 * <p>
 * Provides methods for interacting with the login flow,
 * including entering credentials, handling login prompts,
 * and submitting to navigate back to the Home Page.
 */
public class LoginPage extends BasePage {

    private final By signInWithLabel = AppiumBy.id("com.mobisystems.office:id/signin_title");
    private final By forgotPasswordLabelLink = AppiumBy.id("com.mobisystems.office:id/forgot_password");
    private final By btnNoneOfTheAbove = AppiumBy.id("com.google.android.gms:id/cancel");
    private final By btnSigninEmailPhone = AppiumBy.id("com.mobisystems.office:id/signin_email_phone");
    private final By fieldEmail    = AppiumBy.id("com.mobisystems.office:id/username");
    private final By fieldPassword = AppiumBy.id("com.mobisystems.office:id/password");
    private final By btnSignIn     = AppiumBy.id("com.mobisystems.office:id/sign_in");


    /**
     * Creates a new instance of the LoginPage.
     *
     * @param driver the {@link AndroidDriver} instance used to interact with the app
     */
    public LoginPage(AndroidDriver driver) { super(driver); }

    /*
    public final By getBtn(){
        return btnSigninEmailPhone;
    }
    */

    /**
     * Checks if the "Sign in with" page is currently displayed.
     *
     * @return true if the "Sign in with" label is visible, false otherwise
     */
    public boolean isLoginWithPageOpened() {
        
        waitVisible(signInWithLabel);
        return isElementPresent(signInWithLabel);
    }

    /**
     * Enters the provided email into the email field.
     *
     * @param email the email address to type
     * @return the current {@link LoginPage} instance for method chaining
     */
    public LoginPage enterEmail(String email) {

        //maybe we don't need to click on the field. maybe some rare cases
        //where apps require the filed being on focus before we can send keystrokes ?
        //click(fieldEmail);

        type(fieldEmail, email);
        return this;
    }


    /**
     * Enters the provided password into the password field.
     *
     * @param password the password to type
     * @return the current {@link LoginPage} instance for method chaining
     */
    public LoginPage enterPassword(String password) {
        type(fieldPassword, password);
        return this;
    }



    //We can group all the log in functions in one in the BasePage if we create Get methods here so we can use By locator
    /*example:
    public void clickButton(By locator) {

        click(locator);
    }
    //And in LoginTest we use login_page.clickButton(login_page.getButton()), instead of having separate functions for every button click;
     */

    /**
     * Taps on the "Sign in with Email or Phone" button.
     */
    public void clickSignInWithEmailOrPhone() {

        click(btnSigninEmailPhone);
    }

    /**
     * Checks if the main login page (with email and password fields) is displayed.
     *
     * @return true if the forgot password link is visible, false otherwise
     */
    public boolean isMainLoginPageOpened() {
        waitVisible(forgotPasswordLabelLink);
        return isElementPresent(forgotPasswordLabelLink);
    }

    /**
     * Clicks the "None of the above" button on the Google account selection prompt.
     */
    public void clickNoneOfTheAbove() {

        click(btnNoneOfTheAbove);
    }

    /**
     * Submits the login form with the entered credentials.
     * On success, navigates back to the {@link HomePage}.
     *
     * @return a new {@link HomePage} instance
     */
    public HomePage submit() {
        click(btnSignIn);
        return new HomePage(driver);
    }
}