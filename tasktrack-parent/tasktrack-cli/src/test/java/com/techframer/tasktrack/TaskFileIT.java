package com.techframer.tasktrack;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.Gson;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

public class TaskFileIT {

    @Test
    public void savesAndLoadsTasks() throws IOException {
        TaskService service = new TaskService();
        service.add("Buy bread");
        service.add("Learn Maven");

        Path file = Path.of("target", "tasks-it.json");
        Files.writeString(file, new Gson().toJson(service.list()));

        String[] loaded = new Gson().fromJson(Files.readString(file), String[].class);
        assertEquals(2, loaded.length);
    }
}
