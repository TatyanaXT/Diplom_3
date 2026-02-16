package pageObjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPage {
    private WebDriver driver;

    private final By loginButton = By.className("Auth_link__1fOlj");
    private final By restoreButton = By.className("button_button__33qZ0");

    private final By emailField = By.xpath("//label[contains(text(),'Email')]/../input");

    public ForgotPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик по кнопке Войти")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Клик по кнопке Восстановить")
    public void clickRestoreButton() {
        driver.findElement(restoreButton).click();
    }

    @Step("Ввод значения email")
    public void sendEmail(String userEmail) {
        driver.findElement(emailField).sendKeys(userEmail);
    }
}
