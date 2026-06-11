package abstarctcomponents;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AbstarctComponents {
    WebDriver driver;

    public AbstarctComponents(WebDriver driver) {
        this.driver = driver;

    }

    public void waitForElementToAppearBY(By findby) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(findby));
    }

    public void waitForElementToAppearBy(WebElement findBY) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(findBY));

    }
    public void takeScreenshot(String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File folder = new File("screenshots");
            if (!folder.exists()) folder.mkdir();
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            File dest = new File("screenshots/" + testName + "_" + timestamp + ".png");
            FileUtils.copyFile(src, dest);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
