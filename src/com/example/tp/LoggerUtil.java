package com.example.tp;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggerUtil {

    private static final String LOG_FILE = "error.log";

    public static void logError(String message) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            fw.write(timestamp + " - ERROR: " + message + "\n");
        } catch (IOException e) {
            System.err.println("Impossible d'écrire dans le log : " + e.getMessage());
        }
    }

    public static void logError(Exception e) { logError(e.toString()); }
}
