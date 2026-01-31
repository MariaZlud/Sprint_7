package order;

import courier.Courier;
import courier.Steps;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import static org.apache.http.HttpStatus.*;

import static courier.DataTestCourier.NOT_EXIST_ID_COURIER;
import static order.DataTestOrder.NOT_EXIST_ORDER;
import static org.hamcrest.CoreMatchers.equalTo;

@DisplayName("Check to accept the order")
public class AcceptOrderTests {
    String courierId;
    String orderId;
    String track;

    @Test
    @DisplayName("Successfully accepted order")
    @Description("Return 200 and ok: true")
    public void acceptOrderTest() {
        Order order = OrderSteps.dataOrder();
        Response response = OrderSteps.createOrder(order);
        track = response.then().log().all().extract().path("track").toString();
        response = OrderSteps.getOrderByTrack(track);
        OrderDeserialization orderDeserialization = response.body().as(OrderDeserialization.class);
        order = orderDeserialization.getOrder();
        orderId = String.valueOf(order.getId());
        Courier courier = Steps.dataCourier();
        Steps.createCourier(courier);
        courierId = Steps.getIdCourier(courier);
        response = OrderSteps.acceptOrder(orderId, courierId);
        response.then().log().all().assertThat().statusCode(SC_OK)
                .and().body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Accept an order with a non-existent courier ID")
    @Description("Return 404 Not Found and \"message\": \"Курьера с таким id не существует\"")
    public void acceptOrderWithNotExistingCourierIdTest() {
        Order order = OrderSteps.dataOrder();
        Response response = OrderSteps.createOrder(order);
        track = response.then().log().all().extract().path("track").toString();
        response = OrderSteps.getOrderByTrack(track);
        OrderDeserialization orderDeserialization = response.body().as(OrderDeserialization.class);
        order = orderDeserialization.getOrder();
        orderId = String.valueOf(order.getId());
        courierId = NOT_EXIST_ID_COURIER;
        response = OrderSteps.acceptOrder(orderId, courierId);
        response.then().log().all().assertThat().statusCode(SC_NOT_FOUND)
                .and().body("message", equalTo("Курьера с таким id не существует"));
    }

    @Test
    @DisplayName("Accept an order without a courier ID")
    @Description("Return 400 Conflict and \"message\": \"Недостаточно данных для поиска\"")
    public void acceptOrderWithoutCourierIdTest() {
        Order order = OrderSteps.dataOrder();
        Response response = OrderSteps.createOrder(order);
        track = response.then().log().all().extract().path("track").toString();
        response = OrderSteps.getOrderByTrack(track);
        OrderDeserialization orderDeserialization = response.body().as(OrderDeserialization.class);
        order = orderDeserialization.getOrder();
        orderId = String.valueOf(order.getId());
        response = OrderSteps.acceptOrder(orderId, null);
        response.then().log().all().assertThat().statusCode(SC_BAD_REQUEST)
                .and().body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Test
    @DisplayName("Accept an order with a not-existent order ID")
    @Description("404 Not Found and \"message\": \"Заказа с таким id не существует\"")
    public void acceptOrderWithNotExistingOrderIdTest() {
        orderId = NOT_EXIST_ORDER;
        Courier courier = Steps.dataCourier();
        Steps.createCourier(courier);
        courierId = Steps.getIdCourier(courier);
        Response response = OrderSteps.acceptOrder(orderId, courierId);
        response.then().log().all().assertThat().statusCode(SC_NOT_FOUND)
                .and().body("message", equalTo("Заказа с таким id не существует"));
    }

    @Test
    @DisplayName("Accept an order without a order ID")
    @Description("400 Conflict and \"message\": \"Недостаточно данных для поиска\"")
    public void acceptOrderWithoutOrderIdTest() {
        orderId = null;
        Courier courier = Steps.dataCourier();
        Steps.createCourier(courier);
        courierId = Steps.getIdCourier(courier);
        Response response = OrderSteps.acceptOrder(orderId, courierId);
        response.then().log().all().assertThat().statusCode(SC_BAD_REQUEST)
                .and().body("message", equalTo("Недостаточно данных для поиска"));
    }

    @After
    public void delete() {
        if (courierId != null) {
            Steps.deleteCourier(courierId);
        }
        if (track != null) {
            OrderSteps.cancelOrder(track);
        }
    }

}
