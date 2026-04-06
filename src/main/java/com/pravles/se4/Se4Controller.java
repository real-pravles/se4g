package com.pravles.se4;

import com.pravles.se4.listeners.TimerActionListener;
import lombok.extern.slf4j.Slf4j;

import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Slf4j
public class Se4Controller {
    private Se4Model model;
    private Se4Frame frame;
    private Timer sessionTimer;

    public Se4Controller() {

    }

    public void init() {
        log.info("init");
        model = new Se4Model();
    }

    public void start() {
        log.info("start");
        frame = new Se4Frame(this);

        frame.setTitle("SE4 Support Tool");
        this.frame.pack();
        this.frame.setVisible(true);
        updateUi();
        frame.taskTimeValueLabel.setText("00:00");
        this.frame.setMinimumSize(this.frame.getPreferredSize());
        frame.setLocationRelativeTo(null);
        SwingUtilities.invokeLater(() -> {
            this.frame.setVisible(true);
        });
    }

    public void updateUi() {
        if (model.isSessionInProgress()) {
            frame.startSessionButton.setEnabled(false);
            frame.endSessionButton.setEnabled(true);
            frame.sessionNoteTextField.setEditable(false);
            frame.sessionNoteTextField.setEnabled(false);
        } else {
            frame.startSessionButton.setEnabled(true);
            frame.endSessionButton.setEnabled(false);
            frame.sessionNoteTextField.setEditable(true);
            frame.sessionNoteTextField.setEnabled(true);
        }

        if (model.isSessionInProgress() && model.isTaskInProgress()) {
            frame.startTaskButton.setEnabled(false);
            frame.completeTaskButton.setEnabled(true);
            frame.tryAgainButton.setEnabled(true);
            frame.cancelButton.setEnabled(true);
            frame.taskTextField.setEditable(false);
        } else if (model.isSessionInProgress() && !model.isTaskInProgress()) {
            frame.startTaskButton.setEnabled(true);
            frame.completeTaskButton.setEnabled(false);
            frame.tryAgainButton.setEnabled(false);
            frame.cancelButton.setEnabled(false);
            frame.taskTextField.setEditable(true);
            frame.taskTextField.setEnabled(true);
        } else if (!model.isSessionInProgress()) {
            frame.startTaskButton.setEnabled(false);
            frame.completeTaskButton.setEnabled(false);
            frame.tryAgainButton.setEnabled(false);
            frame.cancelButton.setEnabled(false);
            frame.taskTextField.setEnabled(false);
            frame.taskTextField.setEditable(false);
        }

        if (model.getTasksCount() > 0) {
            frame.resetButton.setEnabled(true);
        } else {
            frame.resetButton.setEnabled(false);
        }
    }

    public void startSession(final String note) {
        System.out.println("ctl.startSession");
        model.setSessionNote(note);
        model.getSessionDurationSeconds().set(0);
        model.getTaskDurationSeconds().set(0);

        final LocalDateTime now = LocalDateTime.now();
        model.setSessionStartDateTime(now);
        model.setSessionInProgress(true);

        final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        final String timeString = now.format(formatter);

        frame.sessionStartDateTimeLabel.setText(timeString);

        updateUi();

        sessionTimer = new Timer(1000, new TimerActionListener(this));
        sessionTimer.start();
    }

    public void endSession() {
        final LocalDateTime now = LocalDateTime.now();

        model.setSessionInProgress(false);
        model.setSessionEndDateTime(now);

        if (model.getCurrentTask() != null) {
            cancelTask();
        }

        updateUi();
        if ((sessionTimer != null) &&
        sessionTimer.isRunning()) {
            sessionTimer.stop();
        }
    }

    public void timerTick() {
        model.getSessionDurationSeconds().incrementAndGet();
        if (model.isTaskInProgress()) {
            final int durationInSeconds = model.getTaskDurationSeconds().incrementAndGet();
            final int minutes = durationInSeconds / 60;
            final int seconds = durationInSeconds % 60;

            final String timeString = String.format("%02d:%02d", minutes, seconds);

            frame.taskTimeValueLabel.setText(timeString);


        }
    }

    public void startTask() {
        System.out.println("startTask");
        final Task newTask = new Task();
        newTask.setStartTime(LocalDateTime.now());
        model.getTaskDurationSeconds().set(0);
        model.setTaskInProgress(true);
        model.setCurrentTask(newTask);

        updateUi();
    }

    public void completeTask() {
        endTask(TaskOutcome.COMPLETED);
    }

    private void endTask(final TaskOutcome outcome) {
        final LocalDateTime now = LocalDateTime.now();
        final Task currentTask = model.getCurrentTask();
        currentTask.setOutcome(outcome);
        currentTask.setEndTime(now);

        model.getTasks().addLast(currentTask);
        model.setCurrentTask(null);
        model.setTaskInProgress(false);
        model.getTaskDurationSeconds().set(0);
        frame.taskTextField.setText("");
        frame.taskTimeValueLabel.setText("00:00");

        if (TaskOutcome.COMPLETED == outcome) {
            model.incrementTaskCount();
        }

        frame.counterValueLabel.setText(Long.toString(model.getTasksCount()));
        final String meanTaskDuration = String.format("Mean task duration: %05.2f minutes", model.getMeanTaskDuration()/60.0);
        frame.meanTaskDurationLabel.setText(meanTaskDuration);

        updateUi();
    }

    public void tryAgain() {
        final Task curTask = model.getCurrentTask();
        curTask.increaseAttemptsCount();
        model.getTaskDurationSeconds().set(0);
        frame.taskTimeValueLabel.setText("00:00");
    }

    public void cancelTask() {
        endTask(TaskOutcome.CANCELED);
    }

    public void resetTaskCounter() {
        model.setTasksCount(0);
        frame.counterValueLabel.setText(Integer.toString(model.getTasksCount()));
    }
}
