package apillayer;



import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class GenerateApi {



        public Response generateQuery(String query) {

            String body = String.format("{\"query\": \"%s\"}", query);


            return given()
                    .header("Content-Type", "application/json")
                    .body(body)
                    .when()
                    .post("/generate")
                    .then()
                    .extract()
                    .response();
        }
    }

