package page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class ProjectPage {
    private final SelenideElement
            buttonStartAProject = $(".Footer_root___6Q28 .Footer_grid__lfZ34 button"),
            linkPrivacyPolicy = $(".Footer_root___6Q28 a[href='/pdf/Политика_конфиденциальности_Онли_2025.pdf']"),
            linkTelegram = $(".Footer_root___6Q28 a[href='https://t.me/onlydigitalagency']");


    public void checkingButton() {
        buttonStartAProject.shouldHave(text("Начать проект"));
    }

    public void checkingLink() {
        linkPrivacyPolicy.shouldHave(text("Политика конфиденциальности"));
    }

    public void checkingLinkTg() {
        linkTelegram.shouldHave(text("@onlydigitalagency"));
    }
}
