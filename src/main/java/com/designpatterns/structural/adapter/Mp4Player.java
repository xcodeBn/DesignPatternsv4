package com.designpatterns.structural.adapter;

/**
 * Concrete Adaptee - MP4 Player implementation.
 *
 * This is a concrete implementation of AdvancedMediaPlayer for MP4 format.
 * It can only play MP4 files and has its own specific method.
 *
 * Real-world analogy: This is like a modern USB-C device. It has great
 * features, but it won't work with older USB-A ports without an adapter.
 *
 * @author Hassan Bazzoun
 */
public class Mp4Player implements AdvancedMediaPlayer {

    /**
     * MP4 player cannot play VLC files.
     * This method does nothing for MP4 player.
     */
    @Override
    public void playVlc(String fileName) {
        // MP4 player doesn't support VLC
        // Do nothing
    }

    /**
     * Plays MP4 format files.
     * This is the MP4-specific implementation.
     */
    @Override
    public void playMp4(String fileName) {
        System.out.println("Playing MP4 file: " + fileName);
        System.out.println("  [MP4 Player] Loading H.264 codec...");
        System.out.println("  [MP4 Player] Buffering high-quality video...");
        System.out.println("  [MP4 Player] Playing in 1080p...");
    }
}
