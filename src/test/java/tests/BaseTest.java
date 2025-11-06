package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import utils.RemoveAgeConfirmModal;

import static com.codeborne.selenide.Selenide.open;

public class BaseTest {

    static RemoveAgeConfirmModal confirmAge = new RemoveAgeConfirmModal();

    @BeforeAll
    static void setUp() {
        open("https://simplewine.ru/");
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "eager";
        Configuration.timeout = 15000;
        confirmAge.removeAgeConfirmModal();
    }

}

