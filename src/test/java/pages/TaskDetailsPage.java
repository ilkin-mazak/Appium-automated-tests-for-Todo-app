package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TaskDetailsPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public TaskDetailsPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until Task Details screen is ready
        By editButtonContainer = AppiumBy.androidUIAutomator(
                "new UiSelector().description(\"Edit Task\")"
        );

        wait.until(d -> d.findElement(editButtonContainer));
    }

    public AddEditTaskPage tapEdit() {
        By editContainer = AppiumBy.androidUIAutomator(
                "new UiSelector().description(\"Edit Task\")"
        );

        var el = wait.until(d -> d.findElement(editContainer));

        // Try normal click first
        try {
            el.click();
        } catch (Exception ignored) {
            // Fallback: stable gesture click by elementId
            String elementId = ((org.openqa.selenium.remote.RemoteWebElement) el).getId();
            driver.executeScript(
                    "mobile: clickGesture",
                    java.util.Map.of("elementId", elementId)
            );
        }
        return new AddEditTaskPage(driver);
    }
}
