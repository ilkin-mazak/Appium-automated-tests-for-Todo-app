package tests;

import core.BaseTest;
import org.junit.jupiter.api.Test;
import pages.TasksPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SmokeTest extends BaseTest {

    @Test
    void should_navigate_to_add_task_and_back() {
        TasksPage tasks = new TasksPage(driver);
        assertTrue(tasks.isLoaded(), "Tasks page should load");

        var add = tasks.tapNewTask();
        assertTrue(add.isLoaded(), "Add/Edit page should load");

        tasks = add.goBack();
        assertTrue(tasks.isLoaded(), "Should return to Tasks page");
    }
}