package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

public class TasksPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // Top bar actions
    private final By newTask = AppiumBy.accessibilityId("New Task");
    private final By filter = AppiumBy.accessibilityId("Filter");
    private final By more = AppiumBy.accessibilityId("More");

    public TasksPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public TasksPage createTask(String title, String description) {
        AddEditTaskPage add = tapNewTask();
        add.enterTitle(title);
        add.enterDescription(description);
        return add.saveTask();
    }

    public boolean isLoaded() {
        try {
            wait.until(d -> d.findElement(newTask));
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public AddEditTaskPage tapNewTask() {
        wait.until(d -> d.findElement(newTask)).click();
        return new AddEditTaskPage(driver);
    }

    public void openFilter() {
        wait.until(d -> d.findElement(filter)).click();
    }

    public void selectFilterOption(String optionText) {
        // options: all, active, completed
        By option = AppiumBy.androidUIAutomator("new UiSelector().text(\"" + optionText + "\")");
        wait.until(d -> d.findElement(option)).click();
    }

    public void openMore() {
        wait.until(d -> d.findElement(more)).click();
    }

    public void tapMoreMenuItem(String itemText) {
        // menu items in app: clear completed, refresh
        By item = AppiumBy.androidUIAutomator("new UiSelector().text(\"" + itemText + "\")");
        wait.until(d -> d.findElement(item)).click();
    }

    public void clearCompleted() {
        openMore();
        tapMoreMenuItem("Clear completed");
    }

    public boolean isTaskVisible(String title) {
        By taskTitle = AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"" + title + "\")"
        );

        try {
            return wait.until(d -> !d.findElements(taskTitle).isEmpty());
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public boolean waitUntilTaskNotVisible(String title) {
        By taskTitle = AppiumBy.androidUIAutomator("new UiSelector().text(\"" + title + "\")");
        try {
            return wait.until(d -> d.findElements(taskTitle).isEmpty());
        } catch (TimeoutException e) {
            return false; // still visible after timeout
        }
    }

    public TaskDetailsPage openTask(String title) {
        By taskTitle = AppiumBy.androidUIAutomator("new UiSelector().text(\"" + title + "\")");
        wait.until(d -> d.findElement(taskTitle)).click();
        return new TaskDetailsPage(driver);
    }

    public void toggleCompleteForTask(String title) {
        By checkbox = AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"" + title + "\")" +
                        ".fromParent(new UiSelector().className(\"android.widget.CheckBox\"))"
        );

        var el = wait.until(d -> d.findElement(checkbox));

        try {
            el.click();
        } catch (Exception ignored) {
            String elementId = ((org.openqa.selenium.remote.RemoteWebElement) el).getId();
            driver.executeScript(
                    "mobile: clickGesture",
                    java.util.Map.of("elementId", elementId)
            );
        }
    }
}
