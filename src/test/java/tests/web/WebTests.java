package tests.web;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.ArticlePage;
import pages.web.MainPage;

import java.time.Duration;

/**
 * @author valeriali
 * @project wikipedia-autotests
 */
public class WebTests extends BaseTest {

    @Test
    public void openMainPageTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        Assert.assertTrue(mainPage.isLogoDisplayed(), "Логотип Wikipedia не отображается");
    }

    @Test
    public void searchArticleTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.search("Selenium");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.titleContains("Selenium"));
        Assert.assertTrue(driver.getTitle().contains("Selenium"),
                "Заголовок страницы не содержит Selenium");
    }

    @Test
    public void articleTitleTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.search("Selenium");

        ArticlePage articlePage = new ArticlePage(driver);
        String title = articlePage.getArticleTitle();

        Assert.assertEquals(title, "Selenium", "Заголовок статьи не равен Selenium");
    }

    @Test
    public void articleUrlTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.search("Selenium");

        ArticlePage articlePage = new ArticlePage(driver);
        String url = articlePage.getCurrentUrl();

        Assert.assertTrue(url.contains("/wiki/"), "URL статьи не содержит /wiki");
    }


}
