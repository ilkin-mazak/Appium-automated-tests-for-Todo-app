package tests;

import core.BaseTest;
import org.junit.jupiter.api.Test;
import pages.TasksPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreateTaskTest extends BaseTest {

    @Test
    void should_show_task_in_list_when_created() {
        String title = "Task_" + System.currentTimeMillis();
        String desc = "Desc_" + System.currentTimeMillis();

        TasksPage tasks = new TasksPage(driver);
        TasksPage backToList = tasks.createTask(title, desc);

        assertTrue(backToList.isTaskVisible(title), "Expected created task to be visible in list");
    }
}
