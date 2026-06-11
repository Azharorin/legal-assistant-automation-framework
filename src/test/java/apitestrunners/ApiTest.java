package apitestrunners;

import apillayer.GenerateApi;
import config.BaseApi;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiTest extends BaseApi {

    @Test
    public void testGenerateAPI() {
        GenerateApi api = new GenerateApi();
        Response response = api.generateQuery("Intellectual Property Rights Law");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.jsonPath()
                .getString("data.summary")
                .contains("Found"));
    }

    @Test
    public void testSQLInjection() {
        GenerateApi api = new GenerateApi();
        Response response = api.generateQuery("' OR 1=1 --");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertFalse(response.asString().contains("error"));
    }
}


