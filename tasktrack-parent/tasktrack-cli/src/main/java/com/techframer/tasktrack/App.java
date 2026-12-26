package com.techframer.tasktrack;

import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) throws IOException {
        Properties props = new Properties();
        try (InputStream in = App.class.getResourceAsStream("/app.properties")) {
            props.load(in);
        }
        System.out.println("TaskTrack " + props.getProperty("version"));

        TaskService service = new TaskService();
        service.add("Buy bread");
        service.add("Learn Maven");
        String json = new Gson().toJson(service.list());
        System.out.println(json);
    }
}
