package com.designpatterns.structural.adapter;

/**
 * Target interface - The interface that the client expects to work with.
 *
 * This is the standard media player interface that our application uses.
 * It defines the contract for playing different audio formats.
 *
 * In the Adapter pattern, this is called the "Target" interface because
 * it's what the client code is designed to work with.
 *
 * @author Hassan Bazzoun
 */
public interface MediaPlayer {

    /**
     * Plays audio file of specified type.
     *
     * @param audioType The type of audio file (mp3, mp4, vlc, etc.)
     * @param fileName The name of the file to play
     */
    void play(String audioType, String fileName);
}
