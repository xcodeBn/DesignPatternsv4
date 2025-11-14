package com.designpatterns.structural.adapter;

/**
 * Concrete Adaptee - VLC Player implementation.
 *
 * This is a concrete implementation of AdvancedMediaPlayer for VLC format.
 * It can only play VLC files and has its own specific method.
 *
 * Real-world analogy: Think of this as a European electrical device that
 * only works with European plugs (220V). It won't work directly in America
 * without an adapter.
 *
 * @author Hassan Bazzoun
 */
public class VlcPlayer implements AdvancedMediaPlayer {

    /**
     * Plays VLC format files.
     * This is the VLC-specific implementation.
     */
    @Override
    public void playVlc(String fileName) {
        System.out.println("Playing VLC file: " + fileName);
        System.out.println("  [VLC Player] Initializing VLC codec...");
        System.out.println("  [VLC Player] Streaming video with audio...");
        System.out.println("  [VLC Player] Playback in progress...");
    }

    /**
     * VLC player cannot play MP4 files.
     * This method does nothing for VLC player.
     */
    @Override
    public void playMp4(String fileName) {
        // VLC player doesn't support MP4 through this method
        // Do nothing
    }
}
