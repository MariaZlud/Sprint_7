package order;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static constants.ApiUrl.*;
import static io.restassured.RestAssured.given;

public class OrderSteps extends DataTestOrder{

    public static Order dataOrder() {
        return new Order(FIRST_NAME, LAST_NAME, ADDRESS, METRO_STATION, PHONE, RENT_TIME, DELIVERY_DATE, COMMENT, COLOR);
    }

    @Step("Creating an order")
    public static Response createOrder(Order order) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .body(order)
                .when()
                .post(ORDER);
    }

    @Step("Getting a list of orders")
    public static Response getOrder() {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .when()
                .get(ORDER);
    }

    @Step("Getting a list of orders with the courier ID")
    public static Response getOrderWithCourierId(String courierId) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .when()
                .queryParam("courierId", courierId)
                .get(ORDER);
    }

    @Step("Cancel the order")
    public static Response cancelOrder(String track) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .when()
                .queryParam("track", track)
                .put(CANCEL_ORDER);
    }

    @Step("Accept the order")
    public static Response acceptOrder(String orderId, String courierId) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .when()
                .queryParam("courierId", courierId)
                .put(ACCEPT_ORDER + orderId);
    }

    @Step("Get an order by its number")
    public static Response getOrderByTrack(String track) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .when()
                .queryParam("t", track)
                .get(ORDER_BY_NUMBER);
    }

    @Step("Get an order by its number without a number")
    public static Response getOrderByTrackWithoutNumber() {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .when()
                .get(ORDER_BY_NUMBER);
    }
}
