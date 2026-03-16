package org.example.loggers;

import org.example.abstractions.Logger;

public enum LoggerType {
    CONSOLE_LOGGER,
    FILE_LOGGER;

    public Logger getLogger() {
        return switch (this) {
            case CONSOLE_LOGGER -> new ConsoleLogger();
            case FILE_LOGGER -> new FileLogger("log.txt");
        };
    }
}
