package com.techframer.tasktrack;

import java.util.ArrayList;
import java.util.List;

public class TaskService {
    private final List<String> tasks = new ArrayList<>();

    public void add(String title) {
        tasks.add(title);
    }

    public List<String> list() {
        return tasks;
    }
}
