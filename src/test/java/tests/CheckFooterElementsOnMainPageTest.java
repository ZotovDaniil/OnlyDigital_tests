package tests;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;


public class CheckFooterElementsOnMainPageTest extends TestBase {

    @Test
    @DisplayName("Проверка наличия элементов в футере на главной странице")
    public void checkingFooterMainPageTest() {

        step("Проверка наличия кнопки 'Начать проект' в футере", () ->
                mainPage.checkingButton());

        step("Проверка наличия ссылки на документ 'Политика конфиденциальности' в футере", () ->
                mainPage.checkingLink());

        step("Проверка наличия ссылки на телеграм компании в футере", () ->
                mainPage.checkingLinkTg());
    }

}
