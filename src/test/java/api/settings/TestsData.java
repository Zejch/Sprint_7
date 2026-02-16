package api.settings;

import api.dto.courier.CourierCreateRequest;
import api.dto.order.OrderCreateRequest;
import com.github.javafaker.Faker;

public class TestsData {

    private static final Faker faker = new Faker();

    // URL и ручки
    public static final String SCOOTER_SITE_URL = "https://qa-scooter.praktikum-services.ru";
    public static final String COURIER_CREATE_HANDLER = "/api/v1/courier";
    public static final String COURIER_LOGIN_HANDLER = "/api/v1/courier/login";
    public static final String COURIER_DELETE_HANDLER = "/api/v1/courier"; // + /:id
    public static final String ORDER_CREATE_HANDLER = "/api/v1/orders";
    public static final String ORDER_GET_LIST_HANDLER = "/api/v1/orders";
    public static final String ORDER_CANCEL_HANDLER = "/api/v1/orders/cancel";

    // Константы для некоторых тестов
    public static final String FIXED_DELIVERY_DATE = "2027-02-10";

    // Сообщения об ошибках от API
    public static final String ERROR_LOGIN_ALREADY_USED = "Этот логин уже используется";
    public static final String ERROR_NOT_ENOUGH_DATA_CREATE = "Недостаточно данных для создания учетной записи";
    public static final String ERROR_NOT_ENOUGH_DATA_LOGIN = "Недостаточно данных для входа";
    public static final String ERROR_ACCOUNT_NOT_FOUND = "Учетная запись не найдена";



    // Генерация данных для тестов курьера
    public static String getRandomLogin() {
        return faker.name().lastName() + System.currentTimeMillis();
    }

    public static String getRandomPassword() {
        return faker.internet().password(8, 12, true, false);
    }

    public static String getRandomFirstName() {
        return faker.name().firstName();
    }

    // Фабрика для создания рандомизированных запросов на создание курьеров
    public static CourierCreateRequest getRandomCourier() {
        return CourierCreateRequest.builder()
                .login(getRandomLogin())
                .password(getRandomPassword())
                .firstName(getRandomFirstName())
                .build();
    }



    // Генерация недостающих данных для тестов заказов
    public static String getRandomLastName() {
        return new Faker().name().lastName();
    }

    public static String getRandomAddress() {
        return new Faker().address().streetAddress();
    }

    public static String getRandomMetroStation() {
        return String.valueOf(new Faker().number().numberBetween(1, 11));
    }

    public static String getRandomPhone() {
        return "+7" + new Faker().number().digits(10);
    }

    public static Integer getRandomRentTime() {
        return new Faker().number().numberBetween(1, 6);
    }

    public static String getRandomComment() {
        return new Faker().lorem().sentence();
    }

    // Фабрика для создания рандомизированных запросов на создание заказов.
    public static OrderCreateRequest getRandomOrder() {
        return OrderCreateRequest.builder()
                .firstName(getRandomFirstName())
                .lastName(getRandomLastName())
                .address(getRandomAddress())
                .metroStation(getRandomMetroStation())
                .phone(getRandomPhone())
                .rentTime(getRandomRentTime())
                .deliveryDate(FIXED_DELIVERY_DATE)
                .comment(getRandomComment())
                .color(null)  // Цвет будет подставлен в параметризованном тесте
                .build();
    }

}

