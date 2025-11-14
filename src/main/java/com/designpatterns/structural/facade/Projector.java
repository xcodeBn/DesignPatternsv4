package com.designpatterns.structural.facade;

/**
 * Subsystem component - Projector
 * Handles video projection with various settings
 *
 * @author Hassan Bazzoun
 */
public class Projector {
    private DVDPlayer dvdPlayer;
    private boolean wideScreenMode;

    public Projector(DVDPlayer dvdPlayer) {
        this.dvdPlayer = dvdPlayer;
        this.wideScreenMode = false;
    }

    public void on() {
        System.out.println("Projector: Powering on...");
    }

    public void off() {
        System.out.println("Projector: Powering off...");
    }

    public void setInput(DVDPlayer dvdPlayer) {
        this.dvdPlayer = dvdPlayer;
        System.out.println("Projector: Setting input to DVD Player");
    }

    public void wideScreenMode() {
        this.wideScreenMode = true;
        System.out.println("Projector: Setting to wide screen mode (16:9 aspect ratio)");
    }

    public void normalMode() {
        this.wideScreenMode = false;
        System.out.println("Projector: Setting to normal mode (4:3 aspect ratio)");
    }

    public void focus() {
        System.out.println("Projector: Adjusting focus for optimal clarity");
    }
}
