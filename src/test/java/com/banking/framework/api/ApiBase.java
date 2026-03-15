package com.banking.framework.api;

import io.restassured.RestAssured;

public class ApiBase {

    public static void setup() {

        RestAssured.baseURI = "https://parabank.parasoft.com/parabank";

    }
}