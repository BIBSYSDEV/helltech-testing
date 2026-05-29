package no.sikt;

import org.junit.jupiter.api.BeforeAll;

import io.restassured.RestAssured;

public class TestBase1 {

  @BeforeAll
  static void configureRestAssured() {

    RestAssured.baseURI = "https://api.e2e.nva.aws.unit.no";
  }

}
