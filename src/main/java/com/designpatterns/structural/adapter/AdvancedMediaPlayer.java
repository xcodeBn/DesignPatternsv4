package com.designpatterns.structural.adapter;

/**
 * Adaptee interface - The incompatible interface that needs to be adapted.
 *
 * This interface represents advanced media players (VLC, MP4) that have
 * different methods than our standard MediaPlayer interface.
 *
 * In the Adapter pattern, this is called the "Adaptee" interface - it's the
 * interface that exists but is incompatible with what the client expects.
 *
 * Problem: Our application uses MediaPlayer interface, but these advanced
 * players have their own specific methods (playVlc, playMp4) instead of
 * a generic play() method.
 *
 * Solution: We'll create an adapter to make these compatible with MediaPlayer.
 *
 * @author Hassan Bazzoun
 */
public interface AdvancedMediaPlayer {

    /**
     * Plays VLC format files.
     *
     * @param fileName The VLC file to play
     */
    void playVlc(String fileName);

    /**
     * Plays MP4 format files.
     *
     * @param fileName The MP4 file to play
     */
    void playMp4(String fileName);
}
