package com.pravles.se4.listeners;

import com.pravles.se4.Se4Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartSessionButtonListener implements ActionListener {
    private final Se4Controller ctl;
    private final String note;

    public StartSessionButtonListener(final Se4Controller ctl, final String note) {
        this.ctl = ctl;
        this.note = note;
    }

    @Override
    public void actionPerformed(final ActionEvent e) {
        ctl.startSession(note);
    }
}
