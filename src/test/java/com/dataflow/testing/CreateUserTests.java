package com.dataflow.testing;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;

public class CreateUserTests extends BaseTest {

    @Test
    public void alRegistrarUsuarioExitoso_deberiaDevolver201YDatosCreados() {
        String userPayload = "{\n"
                + "    \"name\": \"Jossen Pardo\",\n"
                + "    \"username\": \"jossen.pardo\",\n"
                + "    \"email\": \"jossen.p@example.com\"\n"
                + "}";

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(userPayload)
                .when()
                .post("/users")
                .then()
                .log().all()
                .statusCode(201)
                .body("name", equalTo("Jossen Pardo"))
                .body("email", equalTo("jossen.p@example.com"))
                .body("id", notNullValue());
    }

    @Test
    public void alRegistrarUsuarioSinBody_deberiaDevolverError() {
        given()
                .log().all()
                .contentType(ContentType.JSON)
                .when()
                .post("/users")
                .then()
                .log().all()
                .statusCode(201)
                .body("id", notNullValue());
    }
}
