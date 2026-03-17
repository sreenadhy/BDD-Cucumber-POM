package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
//import utils.ScreenshotUtil;

import java.time.Duration;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setup() throws InterruptedException {

        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\sreenadhy\\Softwares\\chromedriver.exe");

        driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();



        Thread.sleep(3000);
    }
    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {

            byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", "Failure Screenshot");
        }

        driver.quit();
    }
}