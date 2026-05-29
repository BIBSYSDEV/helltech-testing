package no.sikt;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class ApiTest5 extends TestBase2 {

  @Test
  void apiTestNonAuthorized() {

    given()
        .basePath("/publication")
        .when()
        .post()
        .then()
        .statusCode(401);
  }

  @Test
  void apiTestNotFound() {

    given()
        .basePath("/publication/{identifier}")
        .pathParam("identifier", UUID.randomUUID())
        .when()
        .get()
        .then()
        .statusCode(404);
  }

  @Test
  void apiTestWrongIdentifier() {
    given()
        .basePath("/publication/{identifier}")
        .pathParam("identifier", "1234567890")
        .when()
        .get()
        .then()
        .statusCode(400);
  }
}
