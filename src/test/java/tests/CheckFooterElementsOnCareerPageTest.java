package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;


public class CheckFooterElementsOnCareerPageTest extends TestBase {
    @Test
    @DisplayName("Проверка наличия элементов в футере на странице 'Карьера'")
    public void checkingFooterCareerPageTest(){
        step("Перейти во вкладку 'Карьера'", () ->
        mainPage.switchToCareerPage());
        step("Проверка наличия ссылки на документ 'Политика конфиденциальности' в футере", () ->
        careerPage.checkingLink());
        step("Проверка наличия ссылки на страницу компании в Behance", () ->
        careerPage.checkingButtonBehance());
        step("Проверка наличия ссылки на страницу компании в Dprofile", () ->
        careerPage.checkingButtonDprofile());
        step("Проверка наличия ссылки на страницу компании в Telegram", () ->
        careerPage.checkingButtonTg());
        step("Проверка наличия ссылки на страницу компании в VK", () ->
        careerPage.checkingButtonVk());
    }
}
