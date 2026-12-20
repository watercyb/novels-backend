package com.blueberryjoy.novel;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.context.event.ApplicationFailedEvent;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationListener;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.sql.SQLException;

@SpringBootApplication
@EnableScheduling
@Slf4j
public class NovelApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(NovelApplication.class);
        app.addListeners((ApplicationListener<ApplicationFailedEvent>) event -> {
            if (hasDatabaseException(event.getException())) {
                log.error("Database connection failed during application startup. " +
                        "Check that the database is running and the datasource settings are correct.");
            }
        });
        app.run(args);
    }

    private static boolean hasDatabaseException(Throwable exception) {
        for (Throwable cause = exception; cause != null; cause = cause.getCause()) {
            if (cause instanceof SQLException) {
                return true;
            }
        }
        return false;
    }
}
