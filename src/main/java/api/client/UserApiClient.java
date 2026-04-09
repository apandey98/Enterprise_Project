package api.client;

import io.restassured.response.Response;

public class UserApiClient {

    public static Response getUser() {
        return BaseApiClient.sendRequest("GET", "/api/users/2", null);
    }
}