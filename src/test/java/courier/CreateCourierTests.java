package courier;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import jdk.jfr.Description;
import org.junit.After;
import org.junit.Test;

import static org.hamcrest.Matchers.equalTo;

@DisplayName("Checking the courier creation")
public class CreateCourierTests {
    Courier courier = Steps.dataCourier();
    String courierId;

    @Test
    @DisplayName("Successful creation of a courier")
    @Description("Return 201 Created and ok:true")
    public void createCourier201Test() {
        Response response = Steps.createCourier(courier);
        courierId = Steps.getIdCourier(courier);
        response.then().log().all().assertThat().statusCode(201)
                .and().body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Creating a courier with existing data")
    @Description("Return 409 Conflict and \"message\": \"Этот логин уже используется. Попробуйте другой.\"")
    public void createCourierAgainTest() {
        Steps.createCourier(courier);
        courierId = Steps.getIdCourier(courier);
        Response response =Steps.createCourier(courier);
        response.then().log().all().assertThat().statusCode(409)
                .and().body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Test
    @DisplayName("Creating a courier without a login")
    @Description("Return 400 Bad Request and \"message\": \"Недостаточно данных для создания учетной записи\"")
    public void createCourierWithoutLogin() {
        courier.setLogin(null);
        Response response = Steps.createCourier(courier);
        courierId = Steps.getIdCourier(courier);
        response.then().log().all().assertThat().statusCode(400)
                .and().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Creating a courier without a password")
    @Description("Return 400 Bad Request and \"message\": \"Недостаточно данных для создания учетной записи\"")
    public void createCourierWithoutPassword() {
        courier.setPassword(null);
        Response response = Steps.createCourier(courier);
        courierId = Steps.getIdCourier(courier);
        response.then().log().all().assertThat().statusCode(400)
                .and().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Creating a courier without a login and password")
    @Description("Return 400 Bad Request and \"message\": \"Недостаточно данных для создания учетной записи\"")
    public void createCourierWithoutLoginAndPassword() {
        courier.setLogin(null);
        courier.setPassword(null);
        Response response = Steps.createCourier(courier);
        courierId = Steps.getIdCourier(courier);
        response.then().log().all().assertThat().statusCode(400)
                .and().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @After
    public void delete() {
        if (courierId != null) {
            Steps.deleteCourier(courierId);
        }
    }
}