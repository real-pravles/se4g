package com.pravles.se4.listeners;

import com.pravles.se4.Se4Controller;
import lombok.RequiredArgsConstructor;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

@RequiredArgsConstructor
public class CompleteTaskButtonListener implements ActionListener {
    private final Se4Controller ctl;

    @Override
    public void actionPerformed(final ActionEvent e) {
        ctl.completeTask();
    }
}
