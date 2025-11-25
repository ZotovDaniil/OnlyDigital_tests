package tests;


import config.WebDriverProvider;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import page.CareerPage;
import page.MainPage;
import page.ProjectPage;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;


public class TestBase {
    MainPage mainPage = new MainPage();
    ProjectPage projectPage = new ProjectPage();
    CareerPage careerPage = new CareerPage();

    @BeforeAll
    static void setUp() {
        WebDriverProvider.config();
    }

    @BeforeEach
    void openOnlyDigitalSite() {
        open("https://only.digital/");
    }

    @AfterEach
    void closeBrowser() {
        closeWebDriver();
    }


}
