package tests;

import config.ConfigReader;
import factory.DriverFactory;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.LoggerUtil;
import utils.ScreenshotUtil;

import java.time.Duration;

public class BaseTest {

    private static final Logger log = LoggerUtil.getLogger(BaseTest.class);

    @BeforeMethod
    public void setUp() {

        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("url");

        log.info("Starting test on browser: " + browser);

        DriverFactory.initDriver(browser);

        DriverFactory.getDriver().manage().window().maximize();
        DriverFactory.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        DriverFactory.getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        DriverFactory.getDriver().get(url);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            String fileName = result.getName() + "_" + System.currentTimeMillis();

            log.error("Test Failed: " + result.getName());

            // 🔥 THIS LINE IS IMPORTANT
            log.error("Failure Reason: ", result.getThrowable());

            ScreenshotUtil.captureScreenshot(DriverFactory.getDriver(), fileName);
        }

        DriverFactory.quitDriver();
        log.info("Browser closed");
    }
}
