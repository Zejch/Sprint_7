package api.order;

import api.dto.order.OrderCreateRequest;
import api.settings.TestsData;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.greaterThan;

@RunWith(Parameterized.class)
public class OrderCreateTest extends OrderBaseTest {

    protected Integer createdOrderTrack;

    @After
    public void cleanUpOrder() {
        if (createdOrderTrack != null) {
            orderSteps.cancelOrderAndSuccessCheck(createdOrderTrack);
        }
    }

    private final List<String> colors;

    public OrderCreateTest(List<String> colors) {
        this.colors = colors;
    }

    @Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {Arrays.asList("BLACK")},
                {Arrays.asList("GREY")},
                {Arrays.asList("BLACK", "GREY")},
                {null}
        });
    }

    @Test
    @DisplayName("Создание заказа с разными вариантами цвета. Ожидаются: 201, возвращается track")
    public void createOrderWithDifferentColorsSuccessTest() {
        OrderCreateRequest request = TestsData.getRandomOrder();
        request.setColor(colors);

        Response response = orderSteps.createOrder(request);
        response.then()
                .statusCode(201);

        createdOrderTrack = response.path("track");
        assertThat("возвращается track с положительным числом", createdOrderTrack, greaterThan(0));
    }
}