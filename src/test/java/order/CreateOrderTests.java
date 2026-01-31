package order;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;
import static org.apache.http.HttpStatus.*;

import static org.hamcrest.CoreMatchers.notNullValue;

@RunWith(Parameterized.class)
@DisplayName("Checking the order creation")
public class CreateOrderTests {
    private final String[] color;

    public CreateOrderTests(String[] color) {
        this.color = color;
    }
    String track;

    @Parameterized.Parameters(name = "Цвета заказа: {0}")
    public static Collection<Object[]>getColor() {
        return Arrays.asList(new Object[][] {
                {new String[]{"BLACK"}},
                {new String[]{"GREY"}},
                {new String[]{"BLACK", "GREY"}},
                {new String[]{}}
        });
    }

    @Test
    @DisplayName("Successful order creation")
    @Description("Return 201 Created and track:")
    public void createOrder201Test() {
        Order order = OrderSteps.dataOrder();
        order.setColor(color);
        Response response = OrderSteps.createOrder(order);
        track = response.then().extract().body().path("track").toString();
        response.then().log().all().assertThat().statusCode(SC_CREATED)
                .and().assertThat().body("track", notNullValue());
    }

    @After
    public void delete() {
        if (track != null) {
            OrderSteps.cancelOrder(track);
        }
    }

}