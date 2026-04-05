package pageobject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class MainPage {

    private final WebDriver driver;
    // Блок Вопросы по id каждого вопроса
    private final By accordionQuestionComponentLocator = By.xpath(".//div[contains(@id, 'accordion__heading') and @role='button']");
    // Кнопка согласия с куками
    private final By acceptCookieButtonLocator = By.xpath(".//button[contains(@class, 'App_CookieButton')]");
    // Блок Ответы по id каждого ответа
    private final By accordionAnswerComponentLocator = By.xpath(".//div[contains(@id, 'accordion__panel')]");
    // Кнопка Заказать в хедере страницы
    private final By headerOrderButtonLocator = By.xpath("//div[contains(@class, 'Header_Nav')]//button[contains(@class, 'Button_Button')]");
    // Кнопка Заказать в середине страницы
    private final By centerOrderButtonLocator = By.xpath("//div[contains(@class, 'Home_FinishButton')]//button[contains(@class, 'Button_Button')]");
    public Object click;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }
    // Вернуть список компонентов с вопросами
    public List<WebElement> getAccordionQuestionsElements() {
        return driver.findElements(accordionQuestionComponentLocator);
    }
    // Нажать на принятие кук
    public void clickAcceptCookiesButton() {
        waitingForElementToBeClickable(acceptCookieButtonLocator)
                .click();
    }
    // Вернуть список компонентов с ответами
    public List<WebElement> getAccordionAnswersElements() {
        return driver.findElements(accordionAnswerComponentLocator);
    }
    // Прокрутить страницу до определённого элемента с вопросом
    public void scrollToAccordionQuestionElement(WebElement question) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", question);
    }
    public String getAccordionAnswerText(WebElement answerElement) {
        return new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOf(answerElement))
                .getText();
    }
    // Прокрутить страницу до кнопки Заказать по центру экрана
    public void scrollToCenterOrderButton() {
        WebElement centerOrderButton = waitingForElementToBeClickable(centerOrderButtonLocator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", centerOrderButton);
    }
    // Кликнуть по кнопке Заказать из хедера
    public void clickHeaderOrderButton() {
        waitingForElementToBeClickable(headerOrderButtonLocator)
                .click();
    }
    // Кликнуть по кнопке Заказать по центру
    public void clickCenterOrderButton() {
        waitingForElementToBeClickable(centerOrderButtonLocator)
                .click();
    }
    // Кликнуть по элементу с вопросом
    public void clickAccordionQuestionElement(WebElement questionElement) {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(questionElement))
                .click();
    }
    // ожидание кликабельности элемента
    public WebElement waitingForElementToBeClickable(By locatorOfElement) {
        return new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(locatorOfElement));
    }
}
