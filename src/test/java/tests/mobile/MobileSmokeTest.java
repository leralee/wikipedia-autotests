package tests.mobile;

import base.BaseMobileTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * @author valeriali
 * @project wikipedia-autotests
 */
public class MobileSmokeTest extends BaseMobileTest {
    @Test
    public void appLaunchTest() {
        Assert.assertNotNull(driver, "AndroidDriver не инициализирован");
    }
}
