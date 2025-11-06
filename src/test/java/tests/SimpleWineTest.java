package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

@DisplayName("Тесты на содержимое поиска главной страницы")
public class SimpleWineTest extends BaseTest {

    @ValueSource(strings = {
            "Самара", "Москва"
    })
    @ParameterizedTest(name = "При выборе в выпадающем списка города {0} он должен отображаться внизу страницы как город клиента")
    @Tag("Smoke")
    void checkDropDownForChangeCity(String city) {
        $("[data-autotest-target='header-location-city']").click();
        $$("[data-autotest-target='header-location-dropdown-city']").find(text(city)).click();
        $(".Nav_location__g8mjJ").shouldHave(text(city));
    }


    @CsvFileSource(resources = "/test_data/searchResultsShouldContainCountryOfOriginAndType.csv")
    @ParameterizedTest(name = "При поиске алкоголя: {0} должна отображаться стана производителя: {1} и его вид: {2}")
    @Tag("Regress")
    void searchResultsShouldContainCountryOfOriginAndType(String wineName, String expectedCountry, String typeOfProduct) {
        $("[data-autotest-target-id='header-search-input']").setValue(wineName).pressEnter();
        $(".catalog-grid__item").shouldHave(text(expectedCountry));
        $(".catalog-grid__item").shouldHave(text(typeOfProduct));
    }

}
