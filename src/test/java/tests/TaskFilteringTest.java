package tests;

import core.BaseTest;
import org.junit.jupiter.api.Test;
import pages.TasksPage;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TaskFilteringTest extends BaseTest {

    @Test
    void should_filter_tasks_correctly_when_one_active_and_one_completed() {

        String activeTitle = "Active_" + System.currentTimeMillis();
        String activeDesc = "Desc_" + System.currentTimeMillis();

        String completedTitle = "Completed_" + System.currentTimeMillis();
        String completedDesc = "Desc_" + System.currentTimeMillis();

        TasksPage tasks = new TasksPage(driver);

        // create active task
        tasks = tasks.createTask(activeTitle, activeDesc);
        assertTrue(tasks.isTaskVisible(activeTitle), "Active task should be visible after creation");

        // create 2nd task, then complete it
        tasks = tasks.createTask(completedTitle, completedDesc);
        assertTrue(tasks.isTaskVisible(completedTitle), "Second task should be visible after creation");

        tasks.toggleCompleteForTask(completedTitle);

        //filter -> active: should show only activeTitle
        tasks.openFilter();
        tasks.selectFilterOption("Active");

        assertTrue(tasks.isTaskVisible(activeTitle), "Active filter should show active task");
        assertFalse(tasks.isTaskVisible(completedTitle), "Active filter should NOT show completed task");

        // filter -> completed: should show only completedTitle
        tasks.openFilter();
        tasks.selectFilterOption("Completed");

        assertTrue(tasks.isTaskVisible(completedTitle), "Completed filter should show completed task");
        assertFalse(tasks.isTaskVisible(activeTitle), "Completed filter should NOT show active task");

        // filter -> all: should show both
        tasks.openFilter();
        tasks.selectFilterOption("All");

        assertTrue(tasks.isTaskVisible(activeTitle), "All filter should show active task");
        assertTrue(tasks.isTaskVisible(completedTitle), "All filter should show completed task");
    }
}
