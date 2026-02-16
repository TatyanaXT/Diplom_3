package pageObjects;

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
    private final By bunText = By.xpath("//h2[contains(text(),'Булки')]");
    private final By sauceText = By.xpath("//h2[contains(text(),'Соусы')]");
    private final By fillingText = By.xpath("//h2[contains(text(),'Начинки')]");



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
        return driver.findElement(bunText).isDisplayed();
    }

    @Step("Проверка отображения раздела Соусы")
    public boolean isSauceDisplayed() {
        return driver.findElement(sauceText).isDisplayed();
    }

    @Step("Проверка отображения раздела Начинки")
    public boolean isFillingDisplayed() {
        return driver.findElement(fillingText).isDisplayed();
    }

    @Step("Проверка отображения кнопки Оформить заказ")
    public boolean isOrderDisplayed() {
        return driver.findElement(orderButton).isDisplayed();
    }
}
