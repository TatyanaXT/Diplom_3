package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {

    private WebDriver driver;

    private final By loginButton = By.xpath("//button[contains(text(),'Войти в аккаунт')]");
    private final By orderButton = By.xpath("//button[contains(text(),'Оформить заказ')]");
    private final By personalAccountButton = By.xpath("//p[contains(text(),'Личный')]");
    private final By bunButton = By.xpath("//span[contains(text(),'Булки')]");
    private final By sauceButton = By.xpath("//span[contains(text(),'Соусы')]");
    private final By fillingButton = By.xpath("//span[contains(text(),'Начинки')]");
    private final By activeTab = By.xpath("//div[contains(@class,'tab_tab_type_current')]");



    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик по кнопке Войти")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Переход в Личный кабинет по кнопке Войти")
    public void clickPersonalAccountButton() {
        driver.findElement(personalAccountButton).click();
    }

    @Step("Клик по кнопке Булки")
    public void clickBunButton() {
        driver.findElement(bunButton).click();
    }

    @Step("Клик по кнопке Соусы")
    public void clickSauceButton() {
        driver.findElement(sauceButton).click();
    }

    @Step("Клик по кнопке Начинки")
    public void clickFillingButton() {
        driver.findElement(fillingButton).click();
    }

    @Step("Проверка отображения раздела Булки")
    public boolean isBunDisplayed() {
        String text = driver.findElement(activeTab).getText();
        return text.equals("Булки");
    }

    @Step("Проверка отображения раздела Соусы")
    public boolean isSauceDisplayed() {
        String text = driver.findElement(activeTab).getText();
        return text.equals("Соусы");
    }

    @Step("Проверка отображения раздела Начинки")
    public boolean isFillingDisplayed() {
        String text = driver.findElement(activeTab).getText();
        return text.equals("Начинки");
    }

    @Step("Проверка отображения кнопки Оформить заказ")
    public boolean isOrderDisplayed() {
        return driver.findElement(orderButton).isDisplayed();
    }
}
