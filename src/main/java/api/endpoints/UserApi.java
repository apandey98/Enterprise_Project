package api.endpoints;

import api.client.ApiClient;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class UserApi {

    private ApiClient client;

    public UserApi() {
        client = new ApiClient();
    }

    // =========================
    // GET USER BY ID
    // =========================
    public Response getUserById(int userId) {
        return client.get("/users/" + userId);
    }

    // =========================
    // GET ALL USERS
    // =========================
    public Response getAllUsers() {
        return client.get("/users");
    }

    // =========================
    // CREATE USER
    // =========================
    public Response createUser(Object requestBody) {
        return client
                .setBody(requestBody)
                .post("/users");
    }

    // =========================
    // UPDATE USER
    // =========================
    public Response updateUser(int userId, Object requestBody) {
        return client
                .setBody(requestBody)
                .put("/users/" + userId);
    }

    // =========================
    // DELETE USER
    // =========================
    public Response deleteUser(int userId) {
        return client.delete("/users/" + userId);
    }

    // =========================
    // WITH QUERY PARAMS
    // =========================
    public Response getUsersWithQuery(String role) {

        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("role", role);

        return client
                .addQueryParams(queryParams)
                .get("/users");
    }
}