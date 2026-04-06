import org.junit.jupiter.api.Test;
import pageobject.MainPage;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class ButtonOrderTest extends BaseSeleniumTest {
    @Test
    public void checkHeaderButtonLinkToOrderPage() {
        driver.get(ConstantUrls.MAIN_PAGE_URL);
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickHeaderOrderButton();
        String currentUrl = driver.getCurrentUrl();
        assertThat(String.format("Текущий Url не соответствует %s", ConstantUrls.ORDER_PAGE_URL), currentUrl, is(ConstantUrls.ORDER_PAGE_URL));
    }

    @Test
    public void checkCenterButtonLinkToOrderPage() {
        driver.get(ConstantUrls.MAIN_PAGE_URL);
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickAcceptCookiesButton();
        objMainPage.clickCenterOrderButton();
        String currentUrl = driver.getCurrentUrl();
        assertThat(String.format("Текущий Url не соответствует %s", ConstantUrls.ORDER_PAGE_URL), currentUrl, is(ConstantUrls.ORDER_PAGE_URL));
    }
}
