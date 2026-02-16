import api.UserActions;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import pageObjects.LoginPage;
import pageObjects.MainPage;
import pageObjects.RegisterPage;

import static org.junit.jupiter.api.Assertions.*;

public class RegisterTest extends BaseTest {

    UserActions actions = new UserActions();

    private String accessToken;

    public static final String CORRECT_PASSWORD = "str0nGPasw0rd";
    public static final String INCORRECT_PASSWORD = "qwert";
    public static final String CORRECT_NAME = "Тестовый пользователь";


    @Test
    @DisplayName("Успешная регистрация")
    public void registrationSuccessTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickLoginButton();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.clickRegistrationButton();

        RegisterPage objRegisterPage = new RegisterPage(driver);
        objRegisterPage.sendName(CORRECT_NAME);
        String email = actions.generateUserEmail();

        objRegisterPage.sendEmail(email);
        objRegisterPage.sendPassword(CORRECT_PASSWORD);
        objRegisterPage.clickRegistrationButton();

        assertTrue(objLoginPage.isLoginDisplayed());

        Response response = actions.authorizationUser(email, CORRECT_PASSWORD);
        accessToken = actions.getAccessToken(response);


    }

    @Test
    @DisplayName("Проверяем ошибку для некорректного пароля")
    public void registrationIncorrectPasswordTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickLoginButton();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.clickRegistrationButton();

        RegisterPage objRegisterPage = new RegisterPage(driver);
        objRegisterPage.sendName(CORRECT_NAME);
        String email = actions.generateUserEmail();

        objRegisterPage.sendEmail(email);
        objRegisterPage.sendPassword(INCORRECT_PASSWORD);
        objRegisterPage.clickRegistrationButton();

        assertTrue(objRegisterPage.isErrorDisplayed());


    }

    @AfterEach
    @DisplayName("Удаление пользователя")
    public void deleteUser(){
        if (accessToken != null) {
            actions.deleteUser(accessToken);
        }
    }
}
