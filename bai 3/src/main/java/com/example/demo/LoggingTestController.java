package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoggingTestController {
    private static final Logger log = LoggerFactory.getLogger(LoggingTestController.class);

    @GetMapping("/test/log-exception")
    public ResponseEntity<String> logException() {
        IllegalStateException exception = new IllegalStateException("Intentional JSON logging test");
        log.error("Test exception for JSON log output", exception);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Intentional test exception was logged as JSON");
    }
}
