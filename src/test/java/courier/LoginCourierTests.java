package courier;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static courier.DataTestCourier.NOT_EXIST_LOGIN;
import static courier.DataTestCourier.NOT_EXIST_PASSWORD;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.*;

@DisplayName("Checking the courier's authorization")
public class LoginCourierTests {
    String courierId;
    Courier courier;

    @Before
    public void setUp() {
        courier = Steps.dataCourier();
        Steps.createCourier(courier);
        courierId = Steps.getIdCourier(courier);
    }

    @Test
    @DisplayName("Successful courier authorization")
    @Description("Return 200 OK and id:")
    public void loginCourier200Test() {
        courierId = Steps.getIdCourier(courier);
        Response response = Steps.loginCourier(courier);
        response.then().log().all().assertThat().statusCode(SC_OK)
                .and().body("id", notNullValue());
    }

    @Test
    @DisplayName("Authorization of a courier with an incorrect login")
    @Description("Return 404 Not Found and \"message\": \"Учетная запись не найдена\"")
    public void loginCourierIncorrectLogin() {
        courier.setLogin(NOT_EXIST_LOGIN);
        Response response = Steps.loginCourier(courier);
        response.then().log().all().assertThat().statusCode(SC_NOT_FOUND)
                .and().body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Authorization of a courier with an incorrect password")
    @Description("Return 404 Not Found and \"message\": \"Учетная запись не найдена\"")
    public void loginCourierIncorrectPassword() {
        courier.setPassword(NOT_EXIST_PASSWORD);
        Response response = Steps.loginCourier(courier);
        response.then().log().all().assertThat().statusCode(SC_NOT_FOUND)
                .and().body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Authorization of a courier with an incorrect login and password")
    @Description("Return 404 Not Found and \"message\": \"Учетная запись не найдена\"")
    public void loginCourierIncorrectLoginAndPassword() {
        courier.setLogin(NOT_EXIST_LOGIN);
        courier.setPassword(NOT_EXIST_PASSWORD);
        Response response = Steps.loginCourier(courier);
        response.then().log().all().assertThat().statusCode(SC_NOT_FOUND)
                .and().body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Courier authorization without a login")
    @Description("Return 400 Bad Request and \"message\": \"Недостаточно данных для входа\"")
    public void loginCourierWithoutLogin() {
        courier.setLogin("");
        Response response = Steps.loginCourier(courier);
        response.then().log().all().assertThat().statusCode(SC_BAD_REQUEST)
                .and().body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Courier authorization without a password")
    @Description("Return 400 Bad Request and \"message\": \"Недостаточно данных для входа\"")
    public void loginCourierWithoutPassword() {
        courier.setPassword("");
        Response response = Steps.loginCourier(courier);
        response.then().log().all().assertThat().statusCode(SC_BAD_REQUEST)
                .and().body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Courier authorization without a login and password")
    @Description("Return 400 Bad Request and \"message\": \"Недостаточно данных для входа\"")
    public void loginCourierWithoutLoginAndPassword() {
        courier.setLogin("");
        courier.setPassword("");
        Response response = Steps.loginCourier(courier);
        response.then().log().all().assertThat().statusCode(SC_BAD_REQUEST)
                .and().body("message", equalTo("Недостаточно данных для входа"));
    }

    @After
    public void delete() {
        if (courierId != null) {
            Steps.deleteCourier(courierId);
        }
    }
}