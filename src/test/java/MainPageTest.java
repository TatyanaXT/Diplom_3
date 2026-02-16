import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageObjects.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainPageTest extends BaseTest {


    @Test
    @DisplayName("Переход в раздел Булки")
    public void toBunTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickFillingButton();
        objMainPage.clickBunButton();

        assertTrue(objMainPage.isBunDisplayed());
    }

    @Test
    @DisplayName("Переход в раздел Соусы")
    public void toSauceTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickFillingButton();
        objMainPage.clickSauceButton();

        assertTrue(objMainPage.isSauceDisplayed());
    }

    @Test
    @DisplayName("Переход в раздел Начинки")
    public void toFillingTest() {
        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickFillingButton();

        assertTrue(objMainPage.isFillingDisplayed());
    }
}
