package api.client;

import config.ConfigManager;
import io.qameta.allure.Allure;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class ApiClient {

    private RequestSpecification request;

    // =========================
    // Constructor
    // =========================
    public ApiClient() {

        request = RestAssured.given()
                .baseUri(ConfigManager.get("apiBaseUrl"))
                .header("Content-Type", "application/json");

        // 🔐 Optional Auth (Enable if needed)
        try {
            String token = AuthManager.getToken();
            if (token != null && !token.isEmpty()) {
                request.header("Authorization", "Bearer " + token);
            }
        } catch (Exception e) {
            // If token not required, ignore
        }
    }

    // =========================
    // Builder Methods
    // =========================

    public ApiClient addHeaders(Map<String, String> headers) {
        request.headers(headers);
        return this;
    }

    public ApiClient addQueryParams(Map<String, String> queryParams) {
        request.queryParams(queryParams);
        return this;
    }

    public ApiClient addPathParams(Map<String, String> pathParams) {
        request.pathParams(pathParams);
        return this;
    }

    public ApiClient setBody(Object body) {
        request.body(body);
        return this;
    }

    // =========================
    // HTTP Methods
    // =========================

    public Response get(String endpoint) {
        Response response = request
                .log().all()
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();

        attachToAllure("GET " + endpoint, response);
        return response;
    }

    public Response post(String endpoint) {
        Response response = request
                .log().all()
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .extract()
                .response();

        attachToAllure("POST " + endpoint, response);
        return response;
    }

    public Response put(String endpoint) {
        Response response = request
                .log().all()
                .when()
                .put(endpoint)
                .then()
                .log().all()
                .extract()
                .response();

        attachToAllure("PUT " + endpoint, response);
        return response;
    }

    public Response delete(String endpoint) {
        Response response = request
                .log().all()
                .when()
                .delete(endpoint)
                .then()
                .log().all()
                .extract()
                .response();

        attachToAllure("DELETE " + endpoint, response);
        return response;
    }

    // =========================
    // Allure Attachment
    // =========================

    private void attachToAllure(String name, Response response) {
        Allure.addAttachment(name, response.asPrettyString());
    }
}