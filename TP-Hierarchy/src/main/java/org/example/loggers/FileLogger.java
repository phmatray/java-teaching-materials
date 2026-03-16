package org.example.loggers;

import org.example.abstractions.Logger;

import java.util.Date;

public class FileLogger implements Logger {

    private final String filePath;

    public FileLogger(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void log(String message) {
        Date date = new Date();
        message = date + " " + message;
        System.out.println("Writing to file: " + message);
    }
}
