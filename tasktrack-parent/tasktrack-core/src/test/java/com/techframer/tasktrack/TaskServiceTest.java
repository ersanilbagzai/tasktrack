package com.techframer.tasktrack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class TaskServiceTest {

    @Test
    public void addsTask() {
        TaskService service = new TaskService();
        service.add("Buy bread");
        assertEquals(2, service.list().size());
    }

    @Test
    public void startsEmpty() {
        TaskService service = new TaskService();
        assertTrue(service.list().isEmpty());
    }
}
