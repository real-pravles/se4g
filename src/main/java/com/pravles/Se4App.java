package com.pravles;

import com.pravles.se4.Se4Controller;

public class Se4App {
    public static void main(final String[] args) {
        final Se4App app = new Se4App();
        app.run(args);
    }

    void run(final String[] args) {
        final Se4Controller ctl = new Se4Controller();
        ctl.init();
        ctl.start();
    }
}
