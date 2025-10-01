package tests;

import core.Config;
import org.assertj.core.api.Assertions;

import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.SideMenuPage;


public class LoginTest extends BaseTest {

    @Test(description = "Open burger menu first, then (later) proceed to login")
    public void openDrawer_thenLogin() {
        HomePage home = new HomePage(driver);
        SideMenuPage side_menu = home.openSideMenu();

        Assertions.assertThat(side_menu.isDrawerOpen())
                .as("Verify that the side menu drawer opens after tapping the menu button")
                .isTrue();

        LoginPage login_page = side_menu.clickSignIn();
        Assertions.assertThat(login_page.isLoginWithPageOpened())
                .as("Verify that the 'Sign in with' page is displayed")
                .isTrue();
        login_page.clickSignInWithEmailOrPhone();

        //cancel the two login prompts that don't satisfy our needs right now
        login_page.clickNoneOfTheAbove();
        login_page.clickNoneOfTheAbove();

        Assertions.assertThat(login_page.isMainLoginPageOpened())
                .as("Verify that the 'main log in' page is displayed")
                .isTrue();

        login_page.enterEmail(Config.testUserEmail())
                .enterPassword(Config.testUserPassword())
                .submit();

        side_menu=home.openSideMenu();
        Assertions.assertThat(side_menu.isDrawerOpen())
                .as("Verify that the side menu drawer opens after tapping the menu button")
                .isTrue();


        Assertions.assertThat(side_menu.areWeLoggedIn())
                .as("Verify that we have logged in by checking if the username is displayed when we open the side menu/drawer")
                .isTrue();

        side_menu.closeDrawer();

    }

}
