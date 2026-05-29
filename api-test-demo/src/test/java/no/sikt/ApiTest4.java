package no.sikt;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ApiTest4 extends TestBase2{

  private static String token = "";

  @BeforeAll
  static void init() {
    var userId = "api-test-user-creator-uib@test.sikt.no";
    token = CognitoLogin.login(userId).get("accessToken");
  }

  @Test
  void apiTestCheckingResponse() {

    given()
        .accept(ContentType.JSON)
        .header("Authorization", "Bearer " + token)
        .when()
        .post("/publication")
        .then()
        .statusCode(201)
        .body("type", equalTo("Publication"))
        .body("identifier", notNullValue())
        .body("status", equalTo("DRAFT"))
        .body("publisher.type", equalTo("Organization"))
        .appendRootPath("publisher")
        .body("type", equalTo("Organization"))
        .detachRootPath("publisher");
  }

  @Test 
  void apiTestExtractResponse() {

    Response response = given()
    .accept(ContentType.JSON)
    .header("Authorization", "Bearer " + token)
    .when()
    .post("/publication")
    .then()
    .extract()
    .response();

    var type = response.getBody().jsonPath().get("type");
    assertEquals("Publication", type);
  }
}
