package tests;


import core.DriverFactory;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class BaseTest {
    protected AndroidDriver driver;



    @BeforeClass(alwaysRun = true)
    public void setUp() {

        DriverFactory.createDriver();
        driver = DriverFactory.getDriver();
    }
/*
    @BeforeMethod(alwaysRun = true)
    public void resetApp() {
        driver.terminateApp("com.mobisystems.office");
        driver.startActivity(new Activity(
                "com.mobisystems.office",
                "com.mobisystems.office.files.FileBrowser"
        ));
    }*/

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}