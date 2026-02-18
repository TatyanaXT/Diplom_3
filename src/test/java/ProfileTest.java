import api.User;
import api.UserActions;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import pageobjects.LoginPage;
import pageobjects.MainPage;
import pageobjects.ProfilePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProfileTest extends BaseTest {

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
    @DisplayName("Переход в личный кабинет")
    public void toProfilePageTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickLoginButton();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.sendEmail(email);
        objLoginPage.sendPassword(CORRECT_PASSWORD);
        objLoginPage.clickLoginButton();

        objMainPage.clickPersonalAccountButton();

        ProfilePage objProfilePage = new ProfilePage(driver);

        assertTrue(objProfilePage.isAccountButtonDisplayed());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на «Конструктор»")
    public void toDesignerByButtonTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickLoginButton();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.sendEmail(email);
        objLoginPage.sendPassword(CORRECT_PASSWORD);
        objLoginPage.clickLoginButton();

        objMainPage.clickPersonalAccountButton();

        ProfilePage objProfilePage = new ProfilePage(driver);
        objProfilePage.clickDesignerButton();

        assertTrue(objMainPage.isOrderDisplayed());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на логотип")
    public void toDesignerByLogoTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickLoginButton();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.sendEmail(email);
        objLoginPage.sendPassword(CORRECT_PASSWORD);
        objLoginPage.clickLoginButton();

        objMainPage.clickPersonalAccountButton();

        ProfilePage objProfilePage = new ProfilePage(driver);
        objProfilePage.clickLogoButton();

        assertTrue(objMainPage.isOrderDisplayed());
    }

    @Test
    @DisplayName("Выход из аккаунта")
    public void exitTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickLoginButton();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.sendEmail(email);
        objLoginPage.sendPassword(CORRECT_PASSWORD);
        objLoginPage.clickLoginButton();

        objMainPage.clickPersonalAccountButton();

        ProfilePage objProfilePage = new ProfilePage(driver);
        objProfilePage.clickExitButton();

        assertTrue(objLoginPage.isLoginDisplayed());
    }


    @AfterAll
    @DisplayName("Удаление пользователя")
    public static void deleteUser(){
        if (accessToken != null) {
            userActions.deleteUser(accessToken);
        }
    }

}
