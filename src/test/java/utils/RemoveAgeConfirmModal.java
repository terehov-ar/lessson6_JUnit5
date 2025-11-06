package utils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class RemoveAgeConfirmModal {
    public void removeAgeConfirmModal() {
        $("[class^='AgeConfirmModal_button']").shouldBe(visible, Duration.ofSeconds(10)).find(byText("Подтверждаю")).click();
    }
}
