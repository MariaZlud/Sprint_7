package courier;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.junit.Test;

import static courier.DataTestCourier.NOT_EXIST_ID_COURIER;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;

@DisplayName("Checking the courier's deletion")
public class DeleteCourierTests {
    String courierId;

    @Test
    @DisplayName("Successful courier removal")
    @Description("Return 200 OK and ok: true")
    public void deleteCourier200Test() {
        Courier courier = Steps.dataCourier();
        Steps.createCourier(courier);
        courierId = Steps.getIdCourier(courier);
        ValidatableResponse validatableResponse = Steps.deleteCourier(courierId);
        validatableResponse.log().all().assertThat().statusCode(SC_OK)
                .and().body("ok", equalTo(true));
        Response response = Steps.loginCourier(courier);
        response.then().log().all().assertThat().statusCode(SC_NOT_FOUND)
                .and().body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Deleting a courier without a ID")
    @Description("Return 400 Bad Request and \"message\":  \"Недостаточно данных для удаления курьера\"")
    public void deleteCourierWithoutIdTest() {
        ValidatableResponse validatableResponse = Steps.deleteCourierWithoutId();
        validatableResponse.log().all().assertThat().statusCode(SC_BAD_REQUEST)
                .and().body("message", equalTo("Недостаточно данных для удаления курьера"));
    }

    @Test
    @DisplayName("Deleting a courier with a non-existent ID")
    @Description("Return 404 Not Found and \"message\": \"Курьера с таким id нет.\"")
    public void deleteCourierWithNotExistsId() {
        courierId = NOT_EXIST_ID_COURIER;
        ValidatableResponse validatableResponse =Steps.deleteCourier(courierId);
        validatableResponse.log().all().assertThat().statusCode(SC_NOT_FOUND)
                .and().body("message", equalTo("Курьера с таким id нет."));
    }
}
