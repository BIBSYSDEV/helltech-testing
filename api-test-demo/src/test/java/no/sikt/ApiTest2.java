package no.sikt;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;

public class ApiTest2 extends TestBase1 {

  @Test
  void apiTestWithHeaders() {
    given()
        .accept(ContentType.JSON)
        .contentType(ContentType.JSON)
        .when()
        .log().all()
        .get("/publication/{identifier}", "019e72a4aa0e-3e95944c-ba93-40ba-9d1a-10967e344f7f")
        .then()
        .log().all()
        .statusCode(200);
  }
}
