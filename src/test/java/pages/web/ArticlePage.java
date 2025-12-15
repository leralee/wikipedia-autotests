package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * @author valeriali
 * @project wikipedia-autotests
 */
public class ArticlePage {
    private final WebDriver driver;

    private final By heading = By.id("firstHeading");

    public ArticlePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getArticleTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
        return driver.findElement(heading).getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
