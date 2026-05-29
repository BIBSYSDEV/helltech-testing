package no.sikt;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;

import io.restassured.RestAssured;
import io.restassured.config.LogConfig;

public class TestBase2 {

  @BeforeAll
  static void configureRestAssured() {

    RestAssured.baseURI = "https://api.e2e.nva.aws.unit.no";

    var logConfig = LogConfig.logConfig()
        .enableLoggingOfRequestAndResponseIfValidationFails()
        .blacklistHeaders(List.of("Authorization"));
    RestAssured.config = RestAssured.config().logConfig(logConfig);

  }

}
