package api.settings;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.junit.BeforeClass;
import static api.settings.TestsData.SCOOTER_SITE_URL;

public class BaseTest {

    @BeforeClass
    public static void setUp() {

        RestAssured.baseURI = SCOOTER_SITE_URL;

        // Логирование в консоль вместо .log().all() Можно отключить после отладки
        RestAssured.filters(
                new RequestLoggingFilter(),
                new ResponseLoggingFilter()
        );


        // Логирование в Allure (для отчёта)
        RestAssured.filters(new AllureRestAssured());
    }
}
