package testrunners;

import config.SetUp;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LegalAssistant;

public class LegalTestRunner extends SetUp {
    @Test
    public void testSearchUI() {

        LegalAssistant assistant = new LegalAssistant(driver);
        assistant.enterQuery("Intellectual Property Rights Law");
        assistant.clickSearch();
        Assert.assertTrue(assistant.isTextPresent("Intellectual Property Rights Law"));
    }
}
