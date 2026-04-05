package pageobject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class OrderPage {
    private WebDriver driver;
    // поле Имя
    private final By nameFieldLocator = By.xpath(".//input[contains(@class, 'Input_Input') and @placeholder='* Имя']");
    // поле Фамилия
    private final By surnameFieldLocator = By.xpath(".//input[contains(@class, 'Input_Input') and @placeholder='* Фамилия']");
    // поле с адресом
    private final By addressFieldLocator = By.xpath(".//input[contains(@class, 'Input_Input') and @placeholder='* Адрес: куда привезти заказ']");
    // поле станция метро
    private final By metroStationFieldLocator = By.xpath(".//input[contains(@class, 'select-search') and @placeholder='* Станция метро']");
    // всплывающее окно с выбором станции метро
    private final By metroStationButtonLocator = By.xpath(".//button[contains(@class, 'select-search__option')]");
    // поле с телефоном
    private final By phoneFieldLocator = By.xpath(".//input[contains(@class, 'Input_Input') and @placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка "Далее"
    private final By continueButtonLocator = By.xpath(".//button[contains(@class, 'Button') and text()='Далее']");

    // Поле "Когда привезти самокат"
    private final By dateOfDeliveryLocator = By.xpath(".//input[contains(@placeholder, 'самокат')]");
    // Клик по телу текущей страницы
    private final By bodyOfCurrentPageLocator = By.xpath(".//body");
    // Список "Срок аренды"
    private final By rentalOptionsLocator = By.xpath(".//div[contains(@class, 'Dropdown-placeholder') and contains(text(), 'Срок аренды')]");
    // Комментарий для курьера
    private final By commentForDeliveryLocator = By.xpath(".//input[contains(@placeholder, 'Комментарий для курьера')]");
    // Кнопка "Заказать" на форме
    private final By submitOrderButtonLocator = By.xpath(".//div[contains(@class, 'Order_Buttons')]/button[text()='Заказать']");
    // Кнопка подтверждения заказа
    private final By confirmWithOrderButtonLocator = By.xpath(".//div[contains(@class, 'Order_Buttons')]/button[text()='Да']");
    // Модальное окно успешного заказа
    private final By successModalLocator = By.xpath(".//div[contains(@class, 'Order_Modal') and text()='Заказ оформлен']");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }
    // действия для поля Имя
    public void setName(String name) {
        WebElement nameInput = waitingForElementToBeClickable(nameFieldLocator);
        nameInput.click();
        nameInput.clear();
        nameInput.sendKeys(name);
    }
    // действия для поля Фамилия
    public void setSurname(String surname) {
        WebElement surnameInput = waitingForElementToBeClickable(surnameFieldLocator);
        surnameInput.click();
        surnameInput.clear();
        surnameInput.sendKeys(surname);
    }
    // действия для поля адреса доставки
    public void setDeliveryAddress(String deliveryAddress) {
        WebElement deliveryAddressInput = waitingForElementToBeClickable(addressFieldLocator);
        deliveryAddressInput.click();
        deliveryAddressInput.clear();
        deliveryAddressInput.sendKeys(deliveryAddress);
    }
    // действия для поля станции метро
    public void selectMetroStation(String stationName) {
        WebElement metroStationInput = waitingForElementToBeClickable(metroStationFieldLocator);
        metroStationInput.click();
        metroStationInput.clear();
        metroStationInput.sendKeys(stationName);

    // действия для поля выбора станции метро
        WebElement stationOption = waitingForElementToBeClickable(metroStationButtonLocator);
        stationOption.click();
    }
    // действия для поля ввода телефона
    public void setPhone(String phone) {
        WebElement phoneInput = waitingForElementToBeClickable(phoneFieldLocator);
        phoneInput.click();
        phoneInput.clear();
        phoneInput.sendKeys(phone);
    }
    // действия для кнопки Далее
    public void clickContinueButton() {
        waitingForElementToBeClickable(continueButtonLocator)
                .click();
    }
    // действия для выбора даты доставки
    public void setDateOfDelivery(String dateOfDelivery) {
        WebElement dateOfDeliveryInput = waitingForElementToBeClickable(dateOfDeliveryLocator);
        dateOfDeliveryInput.click();
        dateOfDeliveryInput.clear();
        dateOfDeliveryInput.sendKeys(dateOfDelivery);
        driver.findElement(bodyOfCurrentPageLocator).click();
    }
    // действия для выбора
    public void selectRentalPeriod(String rentalPeriod) {
        WebElement rentalOptions = waitingForElementToBeClickable(rentalOptionsLocator);
        rentalOptions.click();

    // Путь для выбора срока аренды
        String rentalOptionPath = ".//div[@class='Dropdown-option' and contains(text(), '%s')]";
        String xpathForRentalOption = String.format(rentalOptionPath, rentalPeriod);

        WebElement rentalOption = new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(By.xpath(xpathForRentalOption)));
        rentalOption.click();
    }

    public void selectScooterColour(String scooterColour) {
        // Путь для формирования локатора для цвета самоката
        String scooterColourPath = ".//label[contains(text(), '%s')]/input[@type='checkbox']";
        String xpathForCheckbox = String.format(scooterColourPath, scooterColour);

        WebElement scooterColourCheckbox = new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(By.xpath(xpathForCheckbox)));
        if (!scooterColourCheckbox.isSelected()) {
            scooterColourCheckbox.click();
        }
    }

    public void setCommentForDelivery(String commentForDelivery) {
        WebElement commentForDeliveryInput = waitingForElementToBeClickable(commentForDeliveryLocator);
        commentForDeliveryInput.click();
        commentForDeliveryInput.clear();
        commentForDeliveryInput.sendKeys(commentForDelivery);
    }

    public void clickSubmitOrderButton() {
        waitingForElementToBeClickable(submitOrderButtonLocator)
                .click();
    }

    public void clickConfirmOrderButton() {
        waitingForElementToBeClickable(confirmWithOrderButtonLocator)
                .click();
    }

    public boolean isModalOfSuccessVisible() {
        WebElement modalOfSuccess = new WebDriverWait(driver, Duration.ofSeconds(3)).
                until(ExpectedConditions.visibilityOfElementLocated(successModalLocator));
        return modalOfSuccess.isDisplayed();
    }

    public WebElement waitingForElementToBeClickable(By locatorOfElement) {
        return new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(locatorOfElement));
    }
}
