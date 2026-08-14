package api.order;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;


import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.greaterThan;

public class OrderListTest extends OrderBaseTest {

    @Test
    @DisplayName("Получение списка заказов возвращает массив orders. Ожидаются: 200, возвращается список заказов")
    public void getOrdersSuccessTest() {
        Response response = orderSteps.getOrders();
        response.then()
                .statusCode(200);

        // Проверяем, что список существует и не пуст
        assertThat("orders должен содержать хотя бы один заказ",
                response.path("orders.size()"), greaterThan(0));

        // Вывод в консоль для отладки. Можно убрать.
        System.out.println("Найдено заказов: " + response.path("orders.size()"));
    }
}