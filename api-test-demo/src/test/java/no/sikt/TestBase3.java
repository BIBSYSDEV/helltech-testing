package no.sikt;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.config.LogConfig;

public class TestBase3 {

  @BeforeAll
  static void configureRestAssured() {

    RestAssured.baseURI = "https://api.e2e.nva.aws.unit.no";
    RestAssured.replaceFiltersWith(
        new AllureRestAssured()
            .setRequestTemplate("sanitized-http-request.ftl")
            .setResponseTemplate("sanitized-http-response.ftl"));

    var logConfig = LogConfig.logConfig()
        .enableLoggingOfRequestAndResponseIfValidationFails()
        .blacklistHeaders(List.of("Authorization"));
    RestAssured.config = RestAssured.config().logConfig(logConfig);

  }

}
