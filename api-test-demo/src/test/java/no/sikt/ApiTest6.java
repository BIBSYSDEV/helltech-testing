package no.sikt;

import java.util.List;
import java.util.UUID;

import static org.hamcrest.Matchers.notNullValue;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import no.sikt.publication.Category;
import no.sikt.publication.PublicationFactory;

public class ApiTest6 extends TestBase1 {

  static PublicationFactory FACTORY = new PublicationFactory();

  @Test
  void apiTestAsyncService1() {

    var asynchUuid = UUID.randomUUID().toString();
    var title = "HellTech api test publication " + asynchUuid;

    FACTORY.createPublishedPublication(UserFixtures.UIB_CREATOR, title,
        Category.ACADEMIC_ARTICLE,
        List.of(UserFixtures.UIB_CREATOR), UserFixtures.UIB_PUBLISHING_CURATOR);

    given()
        .basePath("/search/resources")
        // .param("query", asynchUuid)
        .when()
        .get()
        .then()
        .log().all()
        .statusCode(200)
        .body("hits[0].identifier", notNullValue());
  }

  // @Test
  // void apiTestAsyncService2() {

  //   var asynchUuid = UUID.randomUUID().toString();
  //   var title = "HellTech api test publication " + asynchUuid;

  //   FACTORY.createPublishedPublication(UserFixtures.UIB_CREATOR, title, Category.ACADEMIC_ARTICLE,
  //       List.of(UserFixtures.UIB_CREATOR), UserFixtures.UIB_PUBLISHING_CURATOR);

  //   var count = 0;
  //   final int MAX_ATTEMPTS = 3;
  //   var indexed = false;
  //   Response response = null;

  //   do {
  //     count++;

  //     try {
  //       Thread.sleep(1000);
  //     } catch (InterruptedException e) {
  //       e.printStackTrace();
  //     }

  //     response = given()
  //         .basePath("/search/resources")
  //         .param("query", asynchUuid)
  //         .when()
  //         .get()
  //         .then()
  //         .log().all()
  //         .statusCode(200)
  //         .extract()
  //         .response();

  //     var identifier = response.body().jsonPath().getString("hits[0].identifier");
  //     indexed = (identifier != null);

  //   } while (!indexed && count < MAX_ATTEMPTS);

  //   assertNotNull(response.body().jsonPath().getString("hits[0].identifier"));
  //   assertEquals(title, response.body().jsonPath().getString("hits[0].entityDescription.mainTitle"));
  // }

  // @Test
  // void apiTestAsyncService3() {

  //   var asynchUuid = UUID.randomUUID().toString();
  //   var title = "HellTech api test publication " + asynchUuid;

  //   FACTORY.createPublishedPublication(UserFixtures.UIB_CREATOR, title, Category.ACADEMIC_ARTICLE,
  //       List.of(UserFixtures.UIB_CREATOR), UserFixtures.UIB_PUBLISHING_CURATOR);

  //   with()
  //       .pollInterval(fibonacci().with().unit(SECONDS))
  //       .await()
  //       .atMost(12, SECONDS)
  //       .until(() -> getResponse(asynchUuid).body().jsonPath().getString("hits[0].identifier") != null);

  //   Response response = getResponse(asynchUuid);

  //   assertNotNull(response.body().jsonPath().getString("hits[0].identifier"));
  //   assertEquals(title, response.body().jsonPath().getString("hits[0].entityDescription.mainTitle"));
  // }

  // private Response getResponse(String uuid) {

  //   return given()
  //       .basePath("/search/resources")
  //       .param("query", uuid)
  //       .when()
  //       .get()
  //       .then()
  //       .statusCode(200)
  //       .extract()
  //       .response();
  // }
}
