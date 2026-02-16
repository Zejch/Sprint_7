package api.order;

import api.dto.order.OrderCreateRequest;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static api.settings.TestsData.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

public class OrderSteps {

    @Step("Создание заказа")
    public Response createOrder(OrderCreateRequest request) {
        return given()
                .header("Content-Type", "application/json")
                .body(request)
                .when()
                .post(ORDER_CREATE_HANDLER)
                .then()
                .extract()
                .response();
    }

    @Step("Получение списка заказов")
    public Response getOrders() {
        return given()
                .when()
                .get(ORDER_GET_LIST_HANDLER)
                .then()
                .extract()
                .response();
    }

    // По документации отмена заказа должна работать через запрос с телом, однако по факту работает только через query-параметр.
    // Дабы не захламлять БД оставил тут работающий шаг, хотя по факту это баг и должен работать закомменченый шаг с телом, а этот возвращать 400
    @Step("Отмена заказа с проверкой успеха")
    public void cancelOrderAndSuccessCheck(Integer track) {
        given()
                .queryParam("track", track)
                .when()
                .put(ORDER_CANCEL_HANDLER)
                .then()
                .statusCode(200)
                .body("ok", is(true));
    }

    /* Здесь лежит шаг "отмена заказа", который должен работать по документации.
    @Step("Отмена заказа")
    public Response cancelOrder(Integer track) {
        OrderCancelRequest request = OrderCancelRequest.builder()
                .track(track)
                .build();
        return given()
                .header("Content-Type", "application/json")
                .body(request)
                .when()
                .put(ORDER_CANCEL_HANDLER)
                .then()
                .extract()
                .response();
    }
     */

}