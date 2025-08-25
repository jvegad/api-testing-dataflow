package com.dataflow.testing;

import static org.hamcrest.Matchers.equalTo;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class DeleteUserTests extends BaseTest {

    @Test
    public void alEliminarUsuarioExistente_deberiaDevolver200() {

        int userIdToDelete = 2;

        given()
                .log().all()
                .pathParam("userId", userIdToDelete)
                .when()
                .delete("/users/{userId}")
                .then()
                .log().all()
                .statusCode(200)
                .body(equalTo("{}"));
    }
}
