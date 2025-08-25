package com.dataflow.testing;

import static org.hamcrest.Matchers.equalTo;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;

public class UpdateUserTests extends BaseTest {

    @Test
    public void alModificarUsuarioExistente_deberiaDevolver200YDatosActualizados() {
        int userIdToUpdate = 2;

        String updatedPayload = "{\n"
                + "    \"id\": " + userIdToUpdate + ",\n"
                + "    \"name\": \"Ervin Howell Updated\",\n"
                + "    \"username\": \"Antonette\",\n"
                + "    \"email\": \"Shanna@melissa.tv.updated\"\n"
                + "}";

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .pathParam("userId", userIdToUpdate)
                .body(updatedPayload)
                .when()
                .put("/users/{userId}")
                .then()
                .log().all()
                .statusCode(200)
                .body("name", equalTo("Ervin Howell Updated"))
                .body("email", equalTo("Shanna@melissa.tv.updated"))
                .body("id", equalTo(userIdToUpdate));
    }
}
