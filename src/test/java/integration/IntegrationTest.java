package integration;

import apillayer.GenerateApi;
import config.SetUp;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LegalAssistant;

public class IntegrationTest extends SetUp {


@Test(description = "Verify API response matches UI search results")
@Description("This test verifies that the title from the API response is displayed correctly in the UI search results")
@Severity(SeverityLevel.CRITICAL)
    public void testUIAndAPIConsistency() {

        String query = "Intellectual Property Rights Law";
        GenerateApi api = new GenerateApi();
        Response apiResponse = api.generateQuery(query);
        System.out.println("Status Code: " + apiResponse.getStatusCode());
        System.out.println("Response Body: " + apiResponse.asString());

        String apiTitle =
                apiResponse.jsonPath()
                        .getString("data.matched_docs[0].title");

        LegalAssistant assistant = new LegalAssistant(driver);
        assistant.enterQuery(query);
        assistant.clickSearch();
        Assert.assertTrue(assistant.isTextPresent(apiTitle));
    }

}


