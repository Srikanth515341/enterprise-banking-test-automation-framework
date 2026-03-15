package com.banking.framework.utils;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;

public class TestDataReader {

    public static String getLoginUsername() {

        try {

            JSONParser parser = new JSONParser();

            JSONObject jsonObject =
                    (JSONObject) parser.parse(
                            new FileReader("src/test/resources/testdata/loginData.json")
                    );

            return (String) jsonObject.get("username");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public static String getLoginPassword() {

        try {

            JSONParser parser = new JSONParser();

            JSONObject jsonObject =
                    (JSONObject) parser.parse(
                            new FileReader("src/test/resources/testdata/loginData.json")
                    );

            return (String) jsonObject.get("password");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}