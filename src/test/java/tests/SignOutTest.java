package tests;


import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.MyAccountPage;
import pages.SideMenuPage;


public class SignOutTest extends BaseTest {


    @Test(description = "Sign out and verify that in the side menu we have the" +
            " sign in option instead of the Manage account option")
    public void openDrawer_thenLogOut() {
        HomePage home = new HomePage(driver);
        SideMenuPage side_menu = home.openSideMenu();
        Assertions.assertThat(side_menu.isDrawerOpen())
                .as("Verify that the side menu drawer opens after tapping the menu button")
                .isTrue();
        Assertions.assertThat(side_menu.isSignedOut()).as("User should be signed in before logout").isFalse();

        side_menu.clickSignIn();//same id as the manage account button

        MyAccountPage my_account = new MyAccountPage(driver);
        Assertions.assertThat(my_account.isMyAccountPageOpened())
                .as("Verify that the 'my account' page is displayed")
                .isTrue();
        my_account.signOut();

        Assertions.assertThat(home.areWeAtTheHomePage())
                .as("Verify that we are back at the home page after signing out")
                .isTrue();

        side_menu=home.openSideMenu();
        Assertions.assertThat(side_menu.isDrawerOpen())
                .as("Verify that the side menu drawer opens " +
                        "after tapping the menu button so we can proceed with checking if we truly signed out")
                .isTrue();


        Assertions.assertThat(side_menu.isSignedOut())
                .as("Verify that we have successfully singed out of the account by checking if the username header is no longer displayed")
                .isTrue();

        //return to the home page by clicking the back arrow
        side_menu.closeDrawer();

        Assertions.assertThat(home.areWeAtTheHomePage())
                .as("Verify that we are back at the home page after closing the side menu")
                .isTrue();


        Assertions.assertThat(home.areThereCloudFiles())
                .as("Verify that no cloud files are present in the recent files list")
                .isFalse();

    }


}