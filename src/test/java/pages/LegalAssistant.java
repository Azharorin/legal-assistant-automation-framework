package pages;

import abstarctcomponents.AbstarctComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LegalAssistant extends AbstarctComponents {
    public WebDriver driver;
    @FindBy(xpath = "//input[@placeholder=\"Search for legal documents...\"]")
    public WebElement inputField;
    @FindBy(xpath = "//button[contains(text(),'Search')]")
    public WebElement searchButton;

    public LegalAssistant(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterQuery(String query) {
        inputField.clear();
        inputField.sendKeys(query);
    }

    public void clickSearch() {
        (searchButton).click();

    }

    public boolean isTextPresent(String text) {
        return driver.getPageSource().contains(text);
    }
}



