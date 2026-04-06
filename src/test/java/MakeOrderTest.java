import org.junit.jupiter.api.Test;
import pageobject.OrderPage;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class MakeOrderTest extends BaseSeleniumTest {
    @Test
    public void makeOrderForCherkiz() {
        driver.get(ConstantUrls.ORDER_PAGE_URL);
        OrderPage objOrderPage = new OrderPage(driver);

        objOrderPage.setName("Алексей");
        objOrderPage.setSurname("Стуков");
        objOrderPage.setDeliveryAddress("ул. Старкрафтовская, д. 3");
        objOrderPage.selectMetroStation("Черкизовская");
        objOrderPage.setPhone("79001001010");
        objOrderPage.clickContinueButton();

        objOrderPage.setDateOfDelivery("05.04.2026");
        objOrderPage.selectRentalPeriod("семеро суток");
        objOrderPage.selectScooterColour("серая безысходность");
        objOrderPage.setCommentForDelivery("И чипсов, пожалуйста");
        objOrderPage.clickSubmitOrderButton();

        objOrderPage.clickConfirmOrderButton();
        boolean isSuccessVisible = objOrderPage.isModalOfSuccessVisible();

        assertThat("Модальное окно успеха не найдено", isSuccessVisible, is(true));
    }

    @Test
    public void makeOrderForTechnopark() {
        driver.get(ConstantUrls.ORDER_PAGE_URL);
        OrderPage objOrderPage = new OrderPage(driver);

        objOrderPage.setName("Бари");
        objOrderPage.setSurname("Ален");
        objOrderPage.setDeliveryAddress("ул. Быстрая, д. 120");
        objOrderPage.selectMetroStation("Технопарк");
        objOrderPage.setPhone("79001001010");
        objOrderPage.clickContinueButton();

        objOrderPage.setDateOfDelivery("05.04.2026");
        objOrderPage.selectRentalPeriod("сутки");
        objOrderPage.selectScooterColour("чёрный жемчуг");
        objOrderPage.setCommentForDelivery("Как можно быстрей");
        objOrderPage.clickSubmitOrderButton();

        objOrderPage.clickConfirmOrderButton();
        boolean isSuccessVisible = objOrderPage.isModalOfSuccessVisible();

        assertThat("Модальное окно успеха не найдено", isSuccessVisible, is(true));
    }
}
