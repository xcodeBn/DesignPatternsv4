package com.designpatterns.structural.facade;

/**
 * Subsystem component - Sound System
 * Manages audio settings and surround sound
 *
 * @author Hassan Bazzoun
 */
public class SoundSystem {
    private int volume;
    private boolean surroundSound;

    public SoundSystem() {
        this.volume = 5;
        this.surroundSound = false;
    }

    public void on() {
        System.out.println("Sound System: Powering on...");
    }

    public void off() {
        System.out.println("Sound System: Powering off...");
    }

    public void setVolume(int level) {
        this.volume = level;
        System.out.println("Sound System: Setting volume to " + level);
    }

    public void setSurroundSound() {
        this.surroundSound = true;
        System.out.println("Sound System: Enabling 5.1 surround sound");
    }

    public void setStereo() {
        this.surroundSound = false;
        System.out.println("Sound System: Setting to stereo mode");
    }

    public void setDVDAudio() {
        System.out.println("Sound System: Setting audio input to DVD Player");
    }

    public void tuneFrequency(String frequency) {
        System.out.println("Sound System: Tuning to " + frequency);
    }
}
