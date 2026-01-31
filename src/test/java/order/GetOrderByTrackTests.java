package order;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import static org.apache.http.HttpStatus.*;

import static order.DataTestOrder.NOT_EXIST_ORDER;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class GetOrderByTrackTests {
    String track;

    @Test
    @DisplayName("Successful receipt of the order by number")
    @Description("Return 200 OK")
    public void getOrderByTrack200Test() {
        Order order = OrderSteps.dataOrder();
        Response response = OrderSteps.createOrder(order);
        track = response.then().log().all().extract().path("track").toString();
        response = OrderSteps.getOrderByTrack(track);
        response.then().assertThat().statusCode(SC_OK)
                .and().body("order", notNullValue());
    }

    @Test
    @DisplayName("Request without a number")
    @Description("Return 400 Bad Request and \"message\":  \"Недостаточно данных для поиска\"")
    public void getOrderByTrackWithoutNumber() {
        Response response = OrderSteps.getOrderByTrackWithoutNumber();
        response.then().log().all().assertThat().statusCode(SC_BAD_REQUEST)
                .and().body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Test
    @DisplayName("Receiving an order from a non-existent number")
    @Description("Return 404 Not Found and \"message\": \"Заказ не найден\"")
    public void getOrderByTrackWithNotExistNumber() {
        track = NOT_EXIST_ORDER;
        Response response = OrderSteps.getOrderByTrack(track);
        response.then().log().all().assertThat().statusCode(SC_NOT_FOUND)
                .and().body("message", equalTo("Заказ не найден"));
    }

    @After
    public void delete() {
        if (track != null) {
            OrderSteps.cancelOrder(track);
        }
    }

}