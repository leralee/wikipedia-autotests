package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * @author valeriali
 * @project wikipedia-autotests
 */
public class WikipediaMainPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public WikipediaMainPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By searchContainer =
            By.id("org.wikipedia.alpha:id/search_container");


    private final By articleTitle =
            By.id("org.wikipedia.alpha:id/view_page_title_text");

    private final By onboardingSkipButton =
            By.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button");

    private final By closeGamesPopupButton =
            By.id("org.wikipedia.alpha:id/closeButton");

    private final By articleContainer =
            By.id("org.wikipedia.alpha:id/page_contents_container");

    private final By bottomSaveButton =
            By.id("org.wikipedia.alpha:id/page_save");


    public void prepareMainScreen() {
        skipOnboardingIfPresent();
        closeYearInReviewIfPresent();
        closeGamesPopupIfPresent();

        wait.until(ExpectedConditions.elementToBeClickable(searchContainer));
    }

    public void openSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchContainer)).click();
        closeYearInReviewIfPresent();
        wait.until(driver -> driver.switchTo().activeElement());
    }

    public void typeSearchQuery(String query) {
        wait.until(driver -> driver.switchTo().activeElement());

        driver.switchTo()
                .activeElement()
                .sendKeys(query);
    }

    public void openFirstSearchResult() {
        By firstResultTitle =
                By.id("org.wikipedia.alpha:id/page_list_item_title");

        wait.until(ExpectedConditions.elementToBeClickable(firstResultTitle))
                .click();
    }

    public String getArticleTitle() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(articleTitle))
                .getText();
    }

    public boolean isArticleOpened() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(articleContainer)
        ).isDisplayed();
    }

    private void skipOnboardingIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions
                            .elementToBeClickable(onboardingSkipButton))
                    .click();
        } catch (TimeoutException ignored) {
            // onboarding not shown
        }
    }

    public void openArticle(String selenium) {
        openFirstSearchResult();
    }

    public void scrollDown() {
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollForward()"
                )
        );
    }

    public boolean isBottomActionsVisible() {
        try {
            return driver.findElement(bottomSaveButton).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    private void closeGamesPopupIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(closeGamesPopupButton))
                    .click();
        } catch (TimeoutException ignored) {
        }
    }

    public void closeYearInReviewIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));

            By closeButton = By.xpath(
                    "//android.view.View[android.view.View[@content-desc='Close']]"
            );

            shortWait
                    .until(ExpectedConditions.elementToBeClickable(closeButton))
                    .click();

        } catch (TimeoutException e) {
            // экран не появился
        }
    }
}