package page;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CareerPage {
    private final SelenideElement
            linkPrivacyPolicy = $(".FooterDark_root__78jjk .FooterDark_copyrightsWrapper__xRPf8 a[href='/pdf/Политика_конфиденциальности_Онли_2025.pdf'"),
            buttonLinkBehance = $(By.xpath("/html/body/main/footer/div[2]/a[1]/span")),
//                    $(By.xpath("//*[contains(@class,'Socials_socialsWrap__DPtp_')]//a[@href='https://www.behance.net/onlydigitalagency']/span")),
            buttonLinkDprofile = $(By.xpath("/html/body/main/footer/div[2]/a[2]/span")),
//                    By.xpath(".Socials_socialsWrap__DPtp_ a[href='https://dprofile.ru/only'] span")),
            buttonLinkTg = $(By.xpath("/html/body/main/footer/div[2]/a[3]/span")),
//                    $(By.xpath(".Socials_socialsWrap__DPtp_ a[href='https://t.me/onlycreativedigitalagency'] span")),
            buttonLinkVk = $(By.xpath("/html/body/main/footer/div[2]/a[4]/span"));
//        $(By.xpath(".Socials_socialsWrap__DPtp_ a[href='https://vk.com/onlydigitalagency'] span"));

    public void checkingLink() {
        linkPrivacyPolicy.shouldHave(text("Политика конфиденциальности"));
    }

    public void checkingButtonBehance() {
        buttonLinkBehance.shouldHave(text("be"));
    }

    public void checkingButtonDprofile() {
        buttonLinkDprofile.shouldHave(text("dp"));
    }

    public void checkingButtonTg() {
        buttonLinkTg.shouldHave(text("tg"));
    }

    public void checkingButtonVk() {
        buttonLinkVk.shouldHave(text("vk"));
    }

}
