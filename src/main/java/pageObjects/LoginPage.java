package pageObjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private final By loginButton = By.className("button_button__33qZ0");
    private final By registrationButton = By.xpath("//*[text()='Зарегистрироваться']");
    private final By restoreButton = By.xpath("//*[text()='Восстановить пароль']");
    private final By emailField = By.xpath("//label[contains(text(),'Email')]/../input");
    private final By passwordField = By.xpath("//input[@type='password']");
    private final By namePage = By.xpath("//*[text()='Вход']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик по кнопке Войти")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Клик по кнопке Зарегистрироваться")
    public void clickRegistrationButton() {
        driver.findElement(registrationButton).click();
    }

    @Step("Клик по кнопке Восстановить")
    public void clickRestoreButton() {
        driver.findElement(restoreButton).click();
    }

    @Step("Ввод значения email")
    public void sendEmail(String userEmail) {
        driver.findElement(emailField).sendKeys(userEmail);
    }

    @Step("Ввод значения пароля")
    public void sendPassword(String userPassword) {
        driver.findElement(passwordField).sendKeys(userPassword);
    }


    @Step("Проверка отображения кнопки Вход")
    public boolean isLoginDisplayed() {
        return driver.findElement(loginButton).isDisplayed();
    }



}
