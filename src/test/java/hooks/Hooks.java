package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import com.aventstack.extentreports.*;

import utils.DriverFactory;
import utils.ExtentManager;

import java.io.File;

public class Hooks {

    @Before
    public void setup(Scenario scenario) {

        // 🔥 Initialize driver from DriverFactory
        DriverFactory.initDriver();

        // 🔥 Extent setup
        ExtentTest extentTest = ExtentManager.getInstance().createTest(scenario.getName());
        ExtentManager.setTest(extentTest);
    }

    @After
    public void tearDown(Scenario scenario) {

        WebDriver driver = DriverFactory.getDriver();

        if (driver != null) {

            if (scenario.isFailed()) {

                try {
                    TakesScreenshot ts = (TakesScreenshot) driver;

                    File src = ts.getScreenshotAs(OutputType.FILE);
                    String path = "target/screenshots/" + scenario.getName().replaceAll(" ", "_") + ".png";

                    FileUtils.copyFile(src, new File(path));

                    // 🔥 Extent report attach
                    ExtentManager.getTest().fail("Test Failed",
                            MediaEntityBuilder.createScreenCaptureFromPath(path).build());

                    // 🔥 Cucumber attach
                    byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
                    scenario.attach(screenshot, "image/png", "Failure Screenshot");

                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else {
                ExtentManager.getTest().pass("Test Passed");
            }

            // 🔥 Quit driver safely
            DriverFactory.quitDriver();
        }

        // 🔥 Flush report
        ExtentManager.getInstance().flush();
    }
}