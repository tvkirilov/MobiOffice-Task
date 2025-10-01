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

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
