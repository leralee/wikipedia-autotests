package tests.mobile;

import base.BaseMobileTest;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.mobile.WikipediaMainPage;

/**
 * @author valeriali
 * @project wikipedia-autotests
 */
public class WikipediaSearchTest extends BaseMobileTest {

    @Test
    public void searchArticleTest() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);

        mainPage.prepareMainScreen();
        mainPage.openSearch();
        mainPage.typeSearchQuery("Selenium");
        mainPage.openFirstSearchResult();

        Assert.assertTrue(
                mainPage.isArticleOpened(),
                "Статья не была открыта"
        );
    }

    @Test
    public void articleTitleTest() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);

        mainPage.prepareMainScreen();
        mainPage.openSearch();
        mainPage.typeSearchQuery("Selenium");
        mainPage.openFirstSearchResult();

        Assert.assertTrue(
                mainPage.getArticleTitle().contains("Selenium")
        );
    }

    @Test
    public void articleScrollTest() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);

        mainPage.openArticle("Selenium");
        mainPage.scrollDown();

        Assert.assertTrue(mainPage.isBottomActionsVisible());
    }

}

