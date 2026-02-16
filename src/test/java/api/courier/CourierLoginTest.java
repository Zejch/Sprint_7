package api.courier;

import api.dto.courier.CourierCreateRequest;
import api.settings.TestsData;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;

import static api.settings.TestsData.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class CourierLoginTest extends CourierBaseTest {

    private String createdLogin;
    private String createdPassword;

    @Before
    public void createTestCourierAndGetData() {
        // Доп. проверка на предусловие
        CourierCreateRequest request = TestsData.getRandomCourier();
        courierSteps.createCourier(request).then()
                .statusCode(201)
                .body("ok", is(true));

        createdLogin = request.getLogin();
        createdPassword = request.getPassword();

        createdCourierId = courierSteps.loginAndGetId(createdLogin, createdPassword);
    }

    @Test
    @DisplayName("Успешный логин курьера. Ожидаются: 200, возвращается id")
    public void loginSuccessTest() {
        Response response = courierSteps.loginCourier(createdLogin, createdPassword);
        response.then()
                .statusCode(200);

        int loggedInId = response.path("id");
        assertThat("ID при логине должен совпадать с ID созданного курьера",
                loggedInId, equalTo(createdCourierId));
    }

    @Test
    @DisplayName("Ошибка при логине с неверным паролем. Ожидаются: 404, сообщение об ошибке")
    public void loginWithWrongPasswordFailureTest() {
        Response response = courierSteps.loginCourier(
                createdLogin,
                getRandomPassword()
        );

        response.then()
                .statusCode(404)
                .body("message", equalTo(ERROR_ACCOUNT_NOT_FOUND));
    }

    @Test
    @DisplayName("Ошибка при логине с неверным логином. Ожидаются: 404, сообщение об ошибке")
    public void loginWithWrongLoginFailureTest() {
        Response response = courierSteps.loginCourier(
                getRandomLogin(),
                createdPassword
        );

        response.then()
                .statusCode(404)
                .body("message", equalTo(ERROR_ACCOUNT_NOT_FOUND));
    }

    @Test
    @DisplayName("Ошибка при логине без логина. Ожидаются: 400, сообщение об ошибке")
    public void loginWithoutLoginFailureTest() {
        Response response = courierSteps.loginCourier(null, createdPassword);

        response.then()
                .statusCode(400)
                .body("message", equalTo(ERROR_NOT_ENOUGH_DATA_LOGIN));
    }

    // Баг. null password возвращает 504.
    @Test
    @DisplayName("Ошибка при логине без пароля. Ожидаются: 400, сообщение об ошибке")
    public void loginWithoutPasswordFailureTest() {
        Response response = courierSteps.loginCourier(createdLogin, null);

        response.then()
                .statusCode(400)
                .body("message", equalTo(ERROR_NOT_ENOUGH_DATA_LOGIN));
    }

    // Баг. null password возвращает 504.
    @Test
    @DisplayName("Ошибка при логине с пустым телом. Ожидаются: 400, сообщение об ошибке")
    public void loginWithEmptyBodyFailureTest() {
        Response response = courierSteps.loginCourier(null, null);

        response.then()
                .statusCode(400)
                .body("message", equalTo(ERROR_NOT_ENOUGH_DATA_LOGIN));
    }
}