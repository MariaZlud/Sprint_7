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
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

@DisplayName("Getting a list of orders")
public class GetOrderListTests {
    String courierId;

    @Test
    @DisplayName("Successful receipt of the order list with the courier ID")
    @Description("Return 200 OK and list orders")
    public void getOrderListWithCourierIdTest() {
        Courier courier = Steps.dataCourier();
        Steps.createCourier(courier);
        courierId = Steps.getIdCourier(courier);
        Response response = OrderSteps.getOrderWithCourierId(courierId);
        response.then().log().all().assertThat().statusCode(SC_OK)
                .and().body("orders", notNullValue());
    }

    @Test
    @DisplayName("Successful receipt of the order list without the courier ID")
    @Description("Return 200 OK and list orders")
    public void getOrderListWithoutCourierIdTest(){
        Response response = OrderSteps.getOrder();
        response.then().log().all().assertThat().statusCode(SC_OK)
                .and().body("orders", notNullValue());
    }

    @Test
    @DisplayName("Getting a list of orders with a non-existent courier ID")
    @Description("Return 404 Not Found and \"message\": \"Курьер с идентификатором {courierId} не найден\"")
    public void getOrderListWithNotExistCourierIdTest() {
        Response response = OrderSteps.getOrderWithCourierId(NOT_EXIST_ID_COURIER);
        response.then().log().all().assertThat().statusCode(SC_NOT_FOUND)
                .and().body("message", equalTo("Курьер с идентификатором " + NOT_EXIST_ID_COURIER + " не найден"));
    }

    @After
    public void delete() {
        if (courierId != null) {
            Steps.deleteCourier(courierId);
        }
    }
}
