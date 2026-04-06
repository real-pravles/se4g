package com.pravles.se4;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Data
public class Task {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private TaskOutcome outcome;
    private int attempts = 1;

    public void increaseAttemptsCount() {
        attempts++;
    }
    public long getDurationInSeconds() {
        return ChronoUnit.SECONDS.between(startTime, endTime);
    }
}
