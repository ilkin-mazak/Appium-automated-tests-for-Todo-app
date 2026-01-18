package tests;

import core.BaseTest;
import org.junit.jupiter.api.Test;
import pages.TasksPage;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EditTaskTest extends BaseTest {

    @Test
    void should_update_task_title_when_edited() {
        String originalTitle = "Task_" + System.currentTimeMillis();
        String originalDesc = "Desc_" + System.currentTimeMillis();

        String newTitle = "Task_EDIT_" + System.currentTimeMillis();
        String newDesc = "Desc_EDIT_" + System.currentTimeMillis();

        TasksPage tasks = new TasksPage(driver);

        // create
        tasks = tasks.createTask(originalTitle, originalDesc);
        assertTrue(tasks.isTaskVisible(originalTitle), "Original task should be visible after creation");

        // list -> details -> edit
        var details = tasks.openTask(originalTitle);
        var edit = details.tapEdit();

        // update and save
        edit.enterTitle(newTitle);
        edit.enterDescription(newDesc);
        tasks = edit.saveTask();

        // verify
        assertTrue(tasks.isTaskVisible(newTitle), "Updated title should be visible");
        assertFalse(tasks.isTaskVisible(originalTitle), "Old title should not be visible after edit");
    }
}
