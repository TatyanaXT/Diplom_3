import api.User;
import api.UserActions;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import pageobjects.*;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest extends BaseTest {

    static UserActions userActions = new UserActions();

    private static String accessToken;
    private static final String email = userActions.generateUserEmail();

    public static final String CORRECT_PASSWORD = "str0nGPasw0rd";
    public static final String CORRECT_NAME = "Тестовый пользователь";


    @BeforeAll
    @DisplayName("Создание тестового пользователя")
    public static void createUser() {
        User user = new User(email, CORRECT_PASSWORD, CORRECT_NAME);

        Response response = userActions.createUser(user);
        accessToken = userActions.getAccessToken(response);
    }


    @Test
    @DisplayName("Вход через главную страницу")
    public void loginFromMainPageTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickLoginButton();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.sendEmail(email);
        objLoginPage.sendPassword(CORRECT_PASSWORD);
        objLoginPage.clickLoginButton();

        assertTrue(objMainPage.isOrderDisplayed());
    }


    @Test
    @DisplayName("Вход через личный кабинет")
    public void loginFromPersonalAccountPageTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickPersonalAccountButton();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.sendEmail(email);
        objLoginPage.sendPassword(CORRECT_PASSWORD);
        objLoginPage.clickLoginButton();

        assertTrue(objMainPage.isOrderDisplayed());
    }


    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void loginFromRegisterPageTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickLoginButton();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.clickRegistrationButton();

        RegisterPage objRegisterPage = new RegisterPage(driver);
        objRegisterPage.clickLoginButton();

        objLoginPage.sendEmail(email);
        objLoginPage.sendPassword(CORRECT_PASSWORD);
        objLoginPage.clickLoginButton();

        assertTrue(objMainPage.isOrderDisplayed());
    }


    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void loginFromForgotPageTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickLoginButton();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.clickRestoreButton();

        ForgotPage objForgotPage = new ForgotPage(driver);
        objForgotPage.clickLoginButton();

        objLoginPage.sendEmail(email);
        objLoginPage.sendPassword(CORRECT_PASSWORD);
        objLoginPage.clickLoginButton();

        assertTrue(objMainPage.isOrderDisplayed());
    }


    @AfterAll
    @DisplayName("Удаление пользователя")
    public static void deleteUser(){
        if (accessToken != null) {
            userActions.deleteUser(accessToken);
        }
    }
}
