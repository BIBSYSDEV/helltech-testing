package no.sikt;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;

public class ApiTest3 extends TestBase1{

  @Test
  void apiTestWithAuthorization() {

    var userId = "api-test-user-creator-uib@test.sikt.no";
    var token = CognitoLogin.login(userId).get("accessToken");

    given()
        .accept(ContentType.JSON)
        .header("Authorization", "Bearer " + token)
        .when()
        .log().all()
        .post("/publication")
        .then()
        .log().all()
        .statusCode(201);
  }

}
