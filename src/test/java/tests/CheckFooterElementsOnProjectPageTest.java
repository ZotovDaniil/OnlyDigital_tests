package tests;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;


public class CheckFooterElementsOnProjectPageTest extends TestBase {
    @Test
    @DisplayName("Проверка наличия элементов в футере на странице 'Проекты'")
    public void checkingFooterProjectPageTest (){

        step("Перейти во вкладку 'Проекты'", () ->
        mainPage.switchToProjectPage());
        step("Проверка наличия кнопки 'Начать проект' в футере", () ->
        projectPage.checkingButton());
        step("ППроверка наличия ссылки на телеграм компании в футере", () ->
        projectPage.checkingLinkTg());
        step("Проверка наличия ссылки на документ 'Политика конфиденциальности' в футере", () ->
        projectPage.checkingLink());

    }
}
