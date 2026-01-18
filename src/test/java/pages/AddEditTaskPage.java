package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddEditTaskPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By saveTaskButton = AppiumBy.accessibilityId("Save task");
    private final By backButton = AppiumBy.accessibilityId("Back");

    private final By titleInput = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.EditText\").instance(0)"
    );

    private final By descriptionInput = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.EditText\").instance(1)"
    );

    public AddEditTaskPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(d -> d.findElement(saveTaskButton));
        // page loaded
    }

    public AddEditTaskPage enterTitle(String title) {
        var el = wait.until(d -> d.findElement(titleInput));
        el.click();
        el.clear();
        el.sendKeys(title);
        return this;
    }

    public AddEditTaskPage enterDescription(String description) {
        var el = wait.until(d -> d.findElement(descriptionInput));
        el.click();
        el.clear();
        el.sendKeys(description);
        return this;
    }

    public TasksPage saveTask() {
        wait.until(d -> d.findElement(saveTaskButton)).click();
        return new TasksPage(driver);
    }

    public boolean isLoaded() {
        return !driver.findElements(saveTaskButton).isEmpty();
    }

    public TasksPage goBack() {
        wait.until(d -> d.findElement(backButton)).click();
        return new TasksPage(driver);
    }
}
