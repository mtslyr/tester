package manzherok.at.service;

import io.restassured.specification.RequestSpecification;
import manzherok.at.core.http.HttpClient;

public class DemoApi {

    private static final String BASE_URL = "https://petstore.swagger.io/v2/";
    private static final String STORE_INVENTORY = "store/inventory";
    public static void getInventory(RequestSpecification spec) {
        HttpClient.sendGet(
                request -> request.spec(spec),
                BASE_URL + STORE_INVENTORY
        );
    }
}
