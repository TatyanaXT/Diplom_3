package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private WebDriver driver;

    private final By registrationButton = By.className("button_button__33qZ0");
    private final By loginButton = By.className("Auth_link__1fOlj");

    private final By nameField = By.xpath("//label[contains(text(),'Имя')]/../input");
    private final By emailField = By.xpath("//label[contains(text(),'Email')]/../input");
    private final By passwordField = By.xpath("//input[@type='password']");
    private final By errorText = By.xpath("//*[text()='Некорректный пароль']");

    public RegisterPage(WebDriver driver) {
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

    @Step("Ввод значения Имени")
    public void sendName(String userName) {
        driver.findElement(nameField).sendKeys(userName);
    }

    @Step("Ввод значения email")
    public void sendEmail(String userEmail) {
        driver.findElement(emailField).sendKeys(userEmail);
    }

    @Step("Ввод значения пароля")
    public void sendPassword(String userPassword) {
        driver.findElement(passwordField).sendKeys(userPassword);
    }

    @Step("Проверка отображения ошибки")
    public boolean isErrorDisplayed() {
        return driver.findElement(errorText).isDisplayed();
    }

}
