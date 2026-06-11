package config;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseApi {

    @BeforeClass
    public void setupAPI() {
        RestAssured.baseURI = "http://localhost:8000";

    }
}
