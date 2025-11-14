package com.designpatterns.structural.facade;

/**
 * Subsystem component - DVD Player
 * Represents a complex subsystem with multiple operations
 *
 * @author Hassan Bazzoun
 */
public class DVDPlayer {
    private String currentMovie;

    public void on() {
        System.out.println("DVD Player: Powering on...");
    }

    public void off() {
        System.out.println("DVD Player: Powering off...");
        currentMovie = null;
    }

    public void insertDVD(String movie) {
        this.currentMovie = movie;
        System.out.println("DVD Player: Inserting DVD '" + movie + "'");
    }

    public void eject() {
        if (currentMovie != null) {
            System.out.println("DVD Player: Ejecting DVD '" + currentMovie + "'");
            currentMovie = null;
        } else {
            System.out.println("DVD Player: No DVD to eject");
        }
    }

    public void play() {
        if (currentMovie != null) {
            System.out.println("DVD Player: Playing '" + currentMovie + "'");
        } else {
            System.out.println("DVD Player: No DVD inserted");
        }
    }

    public void pause() {
        if (currentMovie != null) {
            System.out.println("DVD Player: Pausing '" + currentMovie + "'");
        }
    }

    public void stop() {
        if (currentMovie != null) {
            System.out.println("DVD Player: Stopping '" + currentMovie + "'");
        }
    }
}
