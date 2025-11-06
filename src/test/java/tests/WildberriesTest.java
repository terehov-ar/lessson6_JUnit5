package tests;

import com.codeborne.selenide.Selenide;
import data.Language;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class WildberriesTest {

    @AfterEach
    void afterEach() {
        Selenide.closeWebDriver();
    }

    @EnumSource(Language.class)
    @ParameterizedTest
    @Tag("WEB")
    void selenideSiteShouldDisplayCorrectText(Language language) {
        open("https://www.wildberries.ru/");
        $("[aria-label='Close']").shouldBe(visible).click();
        $("[data-wba-header-name='Country']").click();
        $(".tooltip__content").$(byText(language.description)).click();
        $("[data-wba-header-name='Country']").shouldHave(text(language.name()));

    }
}
