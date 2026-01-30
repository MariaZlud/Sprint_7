package courier;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static constants.ApiUrl.*;
import static io.restassured.RestAssured.given;

public class Steps extends DataTestCourier {
    public static Courier dataCourier() {
        return new Courier(LOGIN, PASSWORD, FIRST_NAME);
    }

    @Step("Creating a courier")
    public static Response createCourier(Courier courier) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .body(courier)
                .when()
                .post(COURIER);
    }

    @Step("Courier authorization")
    public static Response loginCourier(Courier courier) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .body(courier)
                .when()
                .post(LOGIN_COURIER);
    }

    @Step("Delete a courier")
    public static ValidatableResponse deleteCourier(String courierId) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .when()
                .pathParam("id", courierId)
                .delete(DELETE_COURIER)
                .then();
    }

    @Step("Get the courier's ID and delete a courier")
    public static String getIdCourier(Courier courier) {
        String id;
        try {
            id = loginCourier(courier)
                    .then()
                    .extract()
                    .path("id").toString();
        }  catch (Exception E) {
            id = null;
        }
        return id;
    }

    @Step("Delete a courier without ID")
    public static ValidatableResponse deleteCourierWithoutId() {
        return given()
                .contentType(ContentType.JSON)
                .baseUri(BASE_URL)
                .when()
                .delete(COURIER)
                .then();
    }

}