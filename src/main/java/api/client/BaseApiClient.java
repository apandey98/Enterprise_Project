package api.client;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import config.ConfigManager;

public class BaseApiClient {

    public static Response sendRequest(String method, String endpoint, Object body) {

        switch (method.toUpperCase()) {

            case "GET":
                return given()
                        .baseUri(ConfigManager.get("apiBaseUrl"))
                        .when()
                        .get(endpoint)
                        .then()
                        .extract().response();

            case "POST":
                return given()
                        .baseUri(ConfigManager.get("apiBaseUrl"))
                        .body(body)
                        .when()
                        .post(endpoint)
                        .then()
                        .extract().response();

            case "PUT":
                return given()
                        .baseUri(ConfigManager.get("apiBaseUrl"))
                        .body(body)
                        .when()
                        .put(endpoint)
                        .then()
                        .extract().response();

            case "DELETE":
                return given()
                        .baseUri(ConfigManager.get("apiBaseUrl"))
                        .when()
                        .delete(endpoint)
                        .then()
                        .extract().response();

            default:
                throw new RuntimeException("Invalid HTTP Method");
        }
    }
}