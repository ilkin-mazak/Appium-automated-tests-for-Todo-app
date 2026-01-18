package tests;

import core.BaseTest;
import org.junit.jupiter.api.Test;
import pages.AddEditTaskPage;
import pages.TasksPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TaskValidationTest extends BaseTest {

    @Test
    void should_stay_on_add_edit_screen_when_title_missing() {
        TasksPage tasks = new TasksPage(driver);

        AddEditTaskPage add = tasks.tapNewTask();
        add.enterDescription("Desc_" + System.currentTimeMillis()); // title missing
        add.saveTask();

        assertTrue(add.isLoaded(), "Expected to remain on Add/Edit screen when title is empty");
    }

    @Test
    void should_stay_on_add_edit_screen_when_description_missing() {
        TasksPage tasks = new TasksPage(driver);

        AddEditTaskPage add = tasks.tapNewTask();
        add.enterTitle("Task_" + System.currentTimeMillis()); // description missing
        add.saveTask();

        // pass if still on edit screen
        assertTrue(add.isLoaded(), "Expected to remain on Add/Edit screen when description is empty");
    }
}
