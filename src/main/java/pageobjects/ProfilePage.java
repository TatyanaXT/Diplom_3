package pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage {

    public final By accountButton = By.xpath("//*[text()='Профиль']");
    public final By exitButton = By.xpath("//*[text()='Выход']");
    private final By designerButton = By.xpath("//*[text()='Конструктор']");
    private final By logoButton = By.className("AppHeader_header__logo__2D0X2");

    private final WebDriver driver;

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик по кнопке Выйти")
    public void clickExitButton() {
        driver.findElement(exitButton).click();
    }

    @Step("Клик по кнопке Конструктор")
    public void clickDesignerButton() {
        driver.findElement(designerButton).click();
    }

    @Step("Клик по логотипу")
    public void clickLogoButton() {
        driver.findElement(logoButton).click();
    }


    @Step("Проверка отображения кнопки Профиль")
    public boolean isAccountButtonDisplayed() {
        return driver.findElement(accountButton).isDisplayed();
    }
}
