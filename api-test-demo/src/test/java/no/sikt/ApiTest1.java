package no.sikt;

import org.junit.jupiter.api.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;

public class ApiTest1 {

  @Test
  void simpleApiTest() {
    RestAssured.baseURI = "https://api.e2e.nva.aws.unit.no";

    given()
        .basePath("/search/resources")
        .when()
        .get()
        .then()
        .statusCode(200);
  }
}
