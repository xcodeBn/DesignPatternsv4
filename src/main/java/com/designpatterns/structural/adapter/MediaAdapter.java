package com.designpatterns.structural.adapter;

/**
 * Adapter class - The heart of the Adapter pattern!
 *
 * This class makes AdvancedMediaPlayer compatible with MediaPlayer interface.
 * It "adapts" the incompatible interface to work with what the client expects.
 *
 * HOW IT WORKS:
 * 1. Implements the target interface (MediaPlayer) that client expects
 * 2. Internally uses the adaptee (AdvancedMediaPlayer) to do the actual work
 * 3. Translates calls from target interface to adaptee's interface
 *
 * Real-world analogy: This is like a power adapter for your laptop when
 * traveling internationally. Your laptop (client) expects a certain plug type,
 * the wall socket (adaptee) is different, and the adapter makes them compatible.
 *
 * BENEFITS:
 * - Client code doesn't need to change
 * - Can work with incompatible interfaces
 * - Follows Open-Closed Principle (open for extension, closed for modification)
 *
 * @author Hassan Bazzoun
 */
public class MediaAdapter implements MediaPlayer {

    /**
     * The adaptee - advanced media player that this adapter wraps.
     * This is the object with incompatible interface that we're adapting.
     */
    private AdvancedMediaPlayer advancedMediaPlayer;

    /**
     * Constructor - Creates appropriate advanced media player based on audio type.
     *
     * This is where we decide which adaptee to use based on the format.
     *
     * @param audioType The type of audio format (vlc, mp4, etc.)
     */
    public MediaAdapter(String audioType) {
        System.out.println("[Adapter] Creating adapter for: " + audioType);

        // Create the appropriate advanced media player based on type
        if (audioType.equalsIgnoreCase("vlc")) {
            advancedMediaPlayer = new VlcPlayer();
        } else if (audioType.equalsIgnoreCase("mp4")) {
            advancedMediaPlayer = new Mp4Player();
        }
    }

    /**
     * Adapts the play() method to work with AdvancedMediaPlayer.
     *
     * This method implements the MediaPlayer interface, but internally
     * delegates to the appropriate method on AdvancedMediaPlayer.
     *
     * This is the "adaptation" - translating from one interface to another!
     *
     * @param audioType The type of audio file
     * @param fileName The name of the file to play
     */
    @Override
    public void play(String audioType, String fileName) {
        // Translate the generic play() call to the specific method
        // on AdvancedMediaPlayer

        if (audioType.equalsIgnoreCase("vlc")) {
            // Adapt: call playVlc() instead of play()
            advancedMediaPlayer.playVlc(fileName);
        } else if (audioType.equalsIgnoreCase("mp4")) {
            // Adapt: call playMp4() instead of play()
            advancedMediaPlayer.playMp4(fileName);
        }
    }
}
