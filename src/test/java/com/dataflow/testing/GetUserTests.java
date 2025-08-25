package com.dataflow.testing;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class GetUserTests extends BaseTest {

    @Test
    public void alConsultarUsuarioExistente_deberiaDevolverDatosCorrectos() {
        int userId = 2;

        given()
                .log().all()
                .pathParam("userId", userId)
                .when()
                .get("/users/{userId}")
                .then()
                .log().all()
                .statusCode(200)
                .body("id", equalTo(userId))
                .body("email", equalTo("Shanna@melissa.tv"))
                .header("Content-Type", containsString("application/json"))
                .time(lessThan(5000L));
    }

    @Test
    public void alConsultarUsuarioInexistente_deberiaDevolver404() {
        int userIdInexistente = 230;

        given()
                .log().all()
                .pathParam("userId", userIdInexistente)
                .when()
                .get("/users/{userId}")
                .then()
                .log().all()
                .statusCode(404);
    }
}
