package com.pravles.se4;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;

@Data
public class Se4Model {
    private boolean sessionInProgress;
    private int tasksCount = 0;
    private boolean taskInProgress;
    private LocalDateTime sessionStartDateTime;
    private LocalDateTime sessionEndDateTime;
    private AtomicInteger sessionDurationSeconds = new AtomicInteger();
    private AtomicInteger taskDurationSeconds = new AtomicInteger();
    private Task currentTask;
    private ConcurrentLinkedDeque<Task> tasks = new ConcurrentLinkedDeque<>();
    private String sessionNote;

    public void incrementTaskCount() {
        tasksCount++;
    }

    public double getMeanTaskDuration() {
        final long tasksCount = getCompletedTasksCount();
        if (tasksCount < 1) {
            return 0.0;
        }
        final double sum = (double) tasks.stream()
                .filter(task -> TaskOutcome.COMPLETED == task.getOutcome())
                .mapToLong(task -> task.getDurationInSeconds())
                .sum();
        return sum / tasksCount;
    }
    public long getCompletedTasksCount() {
        return tasks.stream()
                .filter(task -> task.getOutcome() == TaskOutcome.COMPLETED)
                .count();
    }
}
