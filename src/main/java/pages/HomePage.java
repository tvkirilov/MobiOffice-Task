package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the Home Page of the application.
 * <p>
 * Provides methods to interact with the home screen,
 * including navigation to the side menu, checking for
 * cloud files, expanding the recent files list, and
 * retrieving file names from the "Last opened" section.
 */
public class HomePage extends BasePage {


    private final By burger = io.appium.java_client.AppiumBy.accessibilityId("Navigate up");
    private final By drawerHeaderAvatar = io.appium.java_client.AppiumBy.id("com.mobisystems.office:id/drawer_header_photo");
    private final By cloudFilePicture = AppiumBy.id("com.mobisystems.office:id/file_location_imageview");

    private final By btnMore = AppiumBy.id("com.mobisystems.office:id/header_button");

    /**
     * Creates a new instance of the HomePage.
     *
     * @param driver the {@link AndroidDriver} instance used to interact with the app
     */
    public HomePage(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Opens the side navigation drawer from the home page.
     * Waits until the drawer header avatar is visible.
     *
     * @return a new {@link SideMenuPage} instance
     */
    public SideMenuPage openSideMenu() {

        click(burger);
        waits.untilVisible(drawerHeaderAvatar); // wait until the drawer is actually open
        return new SideMenuPage(driver);

    }

    /**
     * Checks whether the current view is the home page.
     * This is determined by the presence of the burger (navigation) button.
     *
     * @return true if the home page is displayed, false otherwise
     */
    public boolean areWeAtTheHomePage() {
        waitVisible(burger);
        return isElementPresent(burger);

    }

    /**
     * Determines whether there are any cloud files present
     * in the recent files list.
     *
     * @return true if at least one cloud file icon is found, false otherwise
     */
    public boolean areThereCloudFiles() {

        return isElementPresent(cloudFilePicture);
    }

    /**
     * Clicks the "More" button in the home page, if it is visible.
     * Expands the recent files list when collapsed.
     */
    public void clickMore() {
        waitVisible(btnMore);
        click(btnMore);
    }

    // anchors
    private final By lastOpenedHeader = AppiumBy.xpath(
            "//android.widget.TextView[@resource-id='com.mobisystems.office:id/list_item_label' and @text='Last opened']"
    );
    private final By sampleFilesHeader = AppiumBy.xpath(
            "//android.widget.TextView[@resource-id='com.mobisystems.office:id/list_item_label' and @text='Sample files']"
    );

    // any file title on the screen (both sections use this)
    private final By anyFileTitle = AppiumBy.xpath("//android.widget.TextView[@content-desc='File name']");

    /**
     * Retrieves the names of all files under the "Last opened" section,
     * excluding any "Sample files" section if present.
     * <p>
     * Uses vertical positions of the headers as anchors to filter
     * the correct subset of file titles.
     *
     * @return a list of recent file names, trimmed and non-empty
     */
    public List<String> getRecentFileNames() {

        if(isElementPresent(btnMore)){
            clickMore();
        }

        // ensure “Last opened” is rendered
        WebElement lastHdr = waitVisible(lastOpenedHeader);

        int lastY = lastHdr.getLocation().getY();

        //bad practice but I got confused with xpaths and ids

        // optional upper bound (“Sample files” may or may not be present)
        List<WebElement> sampleHdrs = driver.findElements(sampleFilesHeader);
        Integer sampleY = sampleHdrs.isEmpty() ? null : sampleHdrs.get(0).getLocation().getY();

        // collect all title elements on screen
        List<WebElement> allTitles = driver.findElements(anyFileTitle);

        // keep only those whose Y is between the two headers
        List<String> names = new ArrayList<>();
        for (WebElement el : allTitles) {
            int y = el.getLocation().getY();
            boolean belowLast = y > lastY;
            boolean aboveSample = (sampleY == null) || (y < sampleY);
            if (belowLast && aboveSample) {
                String t = el.getText();
                if (t != null && !t.isBlank()) names.add(t.trim());
            }
        }
        return names;
    }

}