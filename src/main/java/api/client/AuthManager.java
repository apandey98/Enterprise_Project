package api.client;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import config.ConfigManager;

public class AuthManager {

    private static String token;

    public static String getToken() {

        if (token == null) {

            Response response = given()
                    .baseUri(ConfigManager.get("apiBaseUrl"))
                    .header("Content-Type", "application/json")
                    .body("{ \"email\": \"test@test.com\", \"password\": \"1234\" }")
                    .post("/login");

            token = response.jsonPath().getString("token");
        }

        return token;
    }
}