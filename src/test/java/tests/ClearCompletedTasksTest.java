package tests;

import core.BaseTest;
import org.junit.jupiter.api.Test;
import pages.TasksPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClearCompletedTasksTest extends BaseTest {

    @Test
    void should_remove_completed_tasks_when_clear_completed_selected() {
        String title = "Task_" + System.currentTimeMillis();
        String desc = "Desc_" + System.currentTimeMillis();

        TasksPage tasks = new TasksPage(driver);

        // create a task
        tasks = tasks.createTask(title, desc);
        assertTrue(tasks.isTaskVisible(title), "Task should be visible after creation");

        // mark it completed
        tasks.toggleCompleteForTask(title);

        // filter -> Completed (should show it)
        tasks.openFilter();
        tasks.selectFilterOption("Completed");
        assertTrue(tasks.isTaskVisible(title), "Completed task should be visible in Completed filter");

        // clear completed
        tasks.clearCompleted();

        // still in completed -> task should be gone
        assertTrue(tasks.waitUntilTaskNotVisible(title),
                "After Clear completed, task should disappear from list");

        // back to all -> still gone
        tasks.openFilter();
        tasks.selectFilterOption("All");
        assertTrue(tasks.waitUntilTaskNotVisible(title),
                "After Clear completed, task should not appear in All filter either");    }
}
