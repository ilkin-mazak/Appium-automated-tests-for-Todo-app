package tests;

import core.BaseTest;
import org.junit.jupiter.api.Test;
import pages.TasksPage;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FilterCompletedTasksTest extends BaseTest {

    @Test
    void should_show_completed_task_only_in_completed_filter() {
        String title = "Task_" + System.currentTimeMillis();
        String description = "Description" + System.currentTimeMillis();

        TasksPage tasks = new TasksPage(driver);

        // create a task
        tasks = tasks.createTask(title, description);
        assertTrue(tasks.isTaskVisible(title), "Task should be visible after creation (save must succeed)");

        // mark task as completed
        tasks.toggleCompleteForTask(title);

        // filter -> completed
        tasks.openFilter();
        tasks.selectFilterOption("Completed");

        assertTrue(
                tasks.isTaskVisible(title),
                "Completed task should be visible in Completed filter"
        );

        // filter -> active
        tasks.openFilter();
        tasks.selectFilterOption("Active");

        assertFalse(
                tasks.isTaskVisible(title),
                "Completed task should NOT be visible in Active filter"
        );

        // back to all
        tasks.openFilter();
        tasks.selectFilterOption("All");

        assertTrue(
                tasks.isTaskVisible(title),
                "Completed task should still be visible in All filter"
        );
    }
}
