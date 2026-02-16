package api.courier;

import api.dto.courier.CourierCreateRequest;
import api.settings.TestsData;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;

import static api.settings.TestsData.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;

public class CourierCreateTest extends CourierBaseTest {

    @Test
    @DisplayName("Успешное создание курьера. Ожидаются: 201, ok: true")
    public void createCourierSuccessTest() {
        CourierCreateRequest request = TestsData.getRandomCourier();

        Response response = courierSteps.createCourier(request);
        response.then()
                .statusCode(201)
                .body("ok", is(true));

        createdCourierId = courierSteps.loginAndGetId(
                request.getLogin(),
                request.getPassword()
        );
    }

    @Test
    @DisplayName("Нельзя создать двух курьеров с одинаковым логином. Ожидаются: 409, сообщение об ошибке")
    public void createDuplicateCourierFailureTest() {
        // Создание первого курьера с проверкой предусловия
        CourierCreateRequest firstRequest = TestsData.getRandomCourier();
        String duplicateLogin = firstRequest.getLogin();

        courierSteps.createCourier(firstRequest)
                .then()
                .statusCode(201)
                .body("ok", is(true));

        createdCourierId = courierSteps.loginAndGetId(
                firstRequest.getLogin(),
                firstRequest.getPassword()
        );

        // Создание второго курьера с тем же логином
        CourierCreateRequest secondRequest = TestsData.getRandomCourier();
        secondRequest.setLogin(duplicateLogin);

        Response response = courierSteps.createCourier(secondRequest);
        response.then()
                .statusCode(409)
                .body("message", equalTo(ERROR_LOGIN_ALREADY_USED));
    }

    @Test
    @DisplayName("Нельзя создать курьера без логина. Ожидаются: 400, сообщение об ошибке")
    public void createCourierWithoutLoginFailureTest() {
        CourierCreateRequest request = TestsData.getRandomCourier();
        request.setLogin(null);

        Response response = courierSteps.createCourier(request);
        response.then()
                .statusCode(400)
                .body("message", equalTo(ERROR_NOT_ENOUGH_DATA_CREATE));
    }

    @Test
    @DisplayName("Нельзя создать курьера без пароля. Ожидаются: 400, сообщение об ошибке")
    public void createCourierWithoutPasswordFailureTest() {
        CourierCreateRequest request = TestsData.getRandomCourier();
        request.setPassword(null);

        Response response = courierSteps.createCourier(request);
        response.then()
                .statusCode(400)
                .body("message", equalTo(ERROR_NOT_ENOUGH_DATA_CREATE));
    }

    // Баг. Возвращает 201. В документации не указано, что это поле необязательное.
    @Test
    @DisplayName("Нельзя создать курьера без имени. Ожидаются: 400, сообщение об ошибке")
    public void createCourierWithoutFirstNameFailureTest() {
        CourierCreateRequest request = TestsData.getRandomCourier();
        request.setFirstName(null);

        Response response = courierSteps.createCourier(request);
        response.then()
                .statusCode(400)
                .body("message", equalTo(ERROR_NOT_ENOUGH_DATA_CREATE));

    }
}