package com.techframer.client;

import com.techframer.tasktrack.TaskService;

public class ClientApp {
    public static void main(String[] args) {
        TaskService service = new TaskService();
        service.add("Use tasktrack-core from Nexus");
        System.out.println("Client sees: " + service.list());
    }
}
