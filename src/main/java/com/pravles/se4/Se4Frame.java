package com.pravles.se4;

import com.pravles.se4.listeners.AlwaysOnTopListener;
import com.pravles.se4.listeners.CancelButtonListener;
import com.pravles.se4.listeners.CompleteTaskButtonListener;
import com.pravles.se4.listeners.EndSessionButtonListener;
import com.pravles.se4.listeners.ResetButtonListener;
import com.pravles.se4.listeners.StartSessionButtonListener;
import com.pravles.se4.listeners.StartTaskButtonListener;
import com.pravles.se4.listeners.TryAgainButtonListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import static java.awt.GridBagConstraints.CENTER;
import static java.awt.GridBagConstraints.WEST;

public class Se4Frame extends JFrame {
    private Se4Controller ctl;
    JTextField taskTextField;
    JButton endSessionButton;
    JButton startSessionButton;
    JButton resetButton;
    JButton startTaskButton;
    JButton completeTaskButton;
    JButton tryAgainButton;
    JButton cancelButton;
    JLabel sessionStartDateTimeLabel;
    JLabel taskTimeValueLabel;
    JTextField sessionNoteTextField;
    JLabel counterValueLabel;
    JLabel meanTaskDurationLabel;

    public Se4Frame(final Se4Controller ctl) {
        this.ctl = ctl;
        setTitle("Metronome Training");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        setAlwaysOnTop(true);

        createTaskPanel();
        createSessionPanel();
        createAlwaysOnTopCheckbox();
    }

    private void createAlwaysOnTopCheckbox() {
        final JCheckBox alwaysOnTopCheckBox = new JCheckBox("Always on top");
        alwaysOnTopCheckBox.setSelected(true);
        alwaysOnTopCheckBox.addItemListener(new AlwaysOnTopListener(this));

        final GridBagConstraints alwaysOnTopCheckBoxGbc = new GridBagConstraints();
        alwaysOnTopCheckBoxGbc.gridx = 0;
        alwaysOnTopCheckBoxGbc.gridy = 2;
        alwaysOnTopCheckBoxGbc.anchor = WEST;

        add(alwaysOnTopCheckBox, alwaysOnTopCheckBoxGbc);
    }

    private void createTaskPanel() {
        final JPanel taskPanel = new JPanel(new GridBagLayout());

        final TitledBorder border = BorderFactory.createTitledBorder("Task");
        taskPanel.setBorder(border);

        final JLabel smallTaskLabel = new JLabel("Small task:");

        final GridBagConstraints smallTaskLabelGbc = new GridBagConstraints();
        smallTaskLabelGbc.gridx = 0;
        smallTaskLabelGbc.gridy = 0;

        taskPanel.add(smallTaskLabel, smallTaskLabelGbc);

        taskTextField = new JTextField("", 10);

        final GridBagConstraints smallTaskTextFieldGbc = new GridBagConstraints();
        smallTaskTextFieldGbc.gridx = 1;
        smallTaskTextFieldGbc.gridy = 0;

        taskPanel.add(taskTextField, smallTaskTextFieldGbc);

        final JLabel taskTimeLabel = new JLabel("Task time:");

        final GridBagConstraints taskTimeGbc = new GridBagConstraints();
        taskTimeGbc.gridx = 0;
        taskTimeGbc.gridy = 1;

        taskPanel.add(taskTimeLabel, taskTimeGbc);

        taskTimeValueLabel = new JLabel("00:00");

        final GridBagConstraints taskTimeValueLabelGbc = new GridBagConstraints();
        taskTimeValueLabelGbc.gridx = 1;
        taskTimeValueLabelGbc.gridy = 1;
        taskTimeValueLabelGbc.anchor = WEST;

        taskPanel.add(taskTimeValueLabel, taskTimeValueLabelGbc);

        final JPanel buttonPanel = new JPanel();

        startTaskButton = new JButton("Start");
        startTaskButton.addActionListener(new StartTaskButtonListener(ctl));
        buttonPanel.add(startTaskButton);

        completeTaskButton = new JButton("Complete");
        completeTaskButton.addActionListener(new CompleteTaskButtonListener(ctl));
        buttonPanel.add(completeTaskButton);

        tryAgainButton = new JButton("Try again");
        tryAgainButton.addActionListener(new TryAgainButtonListener(ctl));
        buttonPanel.add(tryAgainButton);

        cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(new CancelButtonListener(ctl));
        buttonPanel.add(cancelButton);

        final GridBagConstraints buttonPanelGbc = new GridBagConstraints();
        buttonPanelGbc.gridx = 0;
        buttonPanelGbc.gridy = 2;
        buttonPanelGbc.gridwidth = 2;
        buttonPanelGbc.anchor = CENTER;

        taskPanel.add(buttonPanel, buttonPanelGbc);

        final GridBagConstraints taskPanelGbc = new GridBagConstraints();
        taskPanelGbc.gridx = 0;
        taskPanelGbc.gridy = 0;
        taskPanelGbc.anchor = WEST;
        taskPanelGbc.insets = new Insets(10, 10, 10, 10);

        add(taskPanel, taskPanelGbc);
    }

    private void createSessionPanel() {
        // Create JPanel with GridBagLayout
        JPanel sessionPanel = new JPanel(new GridBagLayout());

        // Add titled border
        TitledBorder border = BorderFactory.createTitledBorder("Session");
        sessionPanel.setBorder(border);

       // Add session note
        final JLabel sessionNoteLabel = new JLabel("Title:");

        final GridBagConstraints sessionNoteLabelGbc = new GridBagConstraints();
        sessionNoteLabelGbc.gridx = 0;
        sessionNoteLabelGbc.gridy = 0;
        sessionNoteLabelGbc.anchor = WEST;
        sessionPanel.add(sessionNoteLabel, sessionNoteLabelGbc);

        sessionNoteTextField = new JTextField("", 10);

        final GridBagConstraints sessionNoteTextFieldGbc = new GridBagConstraints();
        sessionNoteLabelGbc.gridx = 1;
        sessionNoteLabelGbc.gridy = 0;
        sessionNoteLabelGbc.anchor = WEST;
        sessionPanel.add(sessionNoteTextField, sessionNoteTextFieldGbc);

        // Create JLabel
        JLabel sessionStartLabel = new JLabel("Session Start:");

        // Add label to panel using GridBagConstraints
        final GridBagConstraints sessionStarLabelGbc = new GridBagConstraints();
        sessionStarLabelGbc.gridx = 0;
        sessionStarLabelGbc.gridy = 1;
        sessionStarLabelGbc.anchor = WEST;
        sessionPanel.add(sessionStartLabel, sessionStarLabelGbc);

        sessionStartDateTimeLabel = new JLabel("");

        final GridBagConstraints sessionStartDateTimeLabelGbc = new GridBagConstraints();
        sessionStartDateTimeLabelGbc.gridx = 1;
        sessionStartDateTimeLabelGbc.gridy = 1;
        sessionStartDateTimeLabelGbc.anchor = WEST;
        sessionPanel.add(sessionStartDateTimeLabel, sessionStartDateTimeLabelGbc);

        final JPanel taskCountPanel = new JPanel();

        final JLabel counterLabel = new JLabel("Tasks completed:");
        taskCountPanel.add(counterLabel);
        counterValueLabel = new JLabel("0");
        taskCountPanel.add(counterValueLabel);
        resetButton = new JButton("Reset");
        resetButton.addActionListener(new ResetButtonListener(ctl));
        taskCountPanel.add(resetButton);

        final GridBagConstraints taskCountPanelGbc = new GridBagConstraints();
        taskCountPanelGbc.gridx = 0;
        taskCountPanelGbc.gridy = 3;
        taskCountPanelGbc.gridwidth = 2;
        taskCountPanelGbc.anchor = WEST;

        sessionPanel.add(taskCountPanel, taskCountPanelGbc);

        meanTaskDurationLabel = new JLabel("Mean task duration: 0.0 minutes");

        final GridBagConstraints meanTaskDurationLabelGbc = new GridBagConstraints();
        meanTaskDurationLabelGbc.gridx = 0;
        meanTaskDurationLabelGbc.gridy = 4;
        meanTaskDurationLabelGbc.gridwidth = 2;
        meanTaskDurationLabelGbc.anchor = WEST;

        sessionPanel.add(meanTaskDurationLabel, meanTaskDurationLabelGbc);

        final JPanel buttonPanel = new JPanel();

        startSessionButton = new JButton("Start Session");
        startSessionButton.addActionListener(new StartSessionButtonListener(ctl, sessionNoteTextField.getText()));

        endSessionButton = new JButton("End Session");
        endSessionButton.addActionListener(new EndSessionButtonListener(ctl));

        buttonPanel.add(startSessionButton);
        buttonPanel.add(endSessionButton);

        final GridBagConstraints buttonPanelGbc = new GridBagConstraints();
        buttonPanelGbc.gridx = 0;
        buttonPanelGbc.gridy = 5;
        buttonPanelGbc.gridwidth = 2;
        buttonPanelGbc.anchor = WEST;

        sessionPanel.add(buttonPanel, buttonPanelGbc);

        final GridBagConstraints sessionPanelGbc = new GridBagConstraints();
        sessionPanelGbc.gridx = 0;
        sessionPanelGbc.gridy = 1;
        sessionPanelGbc.anchor = WEST;
        sessionPanelGbc.insets = new Insets(10, 10, 10, 10);

        add(sessionPanel, sessionPanelGbc);
    }
}
