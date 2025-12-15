package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * @author valeriali
 * @project wikipedia-autotests
 */
public class BaseMobileTest {

    protected AndroidDriver driver;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setNoReset(true);
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("org.wikipedia.alpha");
        options.setAppActivity("org.wikipedia.main.MainActivity");

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"), options
        );

        skipOnBoardingIfPresent();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void skipOnBoardingIfPresent() {
        try {
            By skipButton =
                    By.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button");

            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(skipButton))
                    .click();

        } catch (TimeoutException e) {
            // onboarding отсутствует
        }
    }
}
