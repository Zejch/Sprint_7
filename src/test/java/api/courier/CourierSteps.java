package api.courier;

import api.dto.courier.CourierCreateRequest;
import api.dto.courier.CourierLoginRequest;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static api.settings.TestsData.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

public class CourierSteps {

    @Step("Создание курьера")
    public Response createCourier(CourierCreateRequest request) {
        return given()
                .header("Content-Type", "application/json")
                .body(request)
                .when()
                .post(COURIER_CREATE_HANDLER)
                .then()
                .extract()
                .response();
    }

    @Step("Логин курьера")
    public Response loginCourier(String login, String password) {
        CourierLoginRequest request = CourierLoginRequest.builder()
                .login(login)
                .password(password)
                .build();

        return given()
                .header("Content-Type", "application/json")
                .body(request)
                .when()
                .post(COURIER_LOGIN_HANDLER)
                .then()
                .extract()
                .response();
    }

    // ID и удаление курьера - для очистки БД после тестов.
    @Step("Логин курьера и получение ID")
    public int loginAndGetId(String login, String password) {
        Response response = loginCourier(login, password);
        return response.path("id");
    }

    @Step("Удаление курьера с проверкой")
    public void deleteCourierAndSuccessCheck(int courierId) {
        given()
                .when()
                .delete(COURIER_DELETE_HANDLER + "/" + courierId)
                .then()
                .statusCode(200)
                .body("ok", is(true));
    }
}