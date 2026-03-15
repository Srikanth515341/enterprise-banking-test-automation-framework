package com.banking.framework.api;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;

public class AccountApiTest {

    @Test
    public void testAccountApi() {

        ApiBase.setup();

        Response response =
                given()
                        .when()
                        .get("/services_proxy/bank/accounts/12345")
                        .then()
                        .extract()
                        .response();

        System.out.println(response.asString());
    }
}