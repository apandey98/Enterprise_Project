package api.utils;

import io.restassured.response.Response;

public class ApiUtils {

    public static int getStatusCode(Response response) {
        return response.getStatusCode();
    }

    public static String getResponseBody(Response response) {
        return response.getBody().asString();
    }
}