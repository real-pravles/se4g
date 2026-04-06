package com.pravles.se4.listeners;

import javax.swing.JFrame;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class AlwaysOnTopListener implements ItemListener {
    private final JFrame parentFrame;

    public AlwaysOnTopListener(JFrame parentFrame) {
        this.parentFrame = parentFrame;
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            // Checkbox is checked - set always on top
            parentFrame.setAlwaysOnTop(true);
        } else if (e.getStateChange() == ItemEvent.DESELECTED) {
            // Checkbox is unchecked - remove always on top
            parentFrame.setAlwaysOnTop(false);
        }
    }
}
