package org.example.loggers;

import org.example.abstractions.Logger;

import java.util.Date;

public class ConsoleLogger implements Logger {

    @Override
    public void log(String message) {
        Date date = new Date();
        message = date.toString() + " " + message;
        System.out.println(message);
    }
}
