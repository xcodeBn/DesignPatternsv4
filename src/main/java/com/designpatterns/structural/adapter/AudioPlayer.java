package com.designpatterns.structural.adapter;

/**
 * Client class - Uses the MediaPlayer interface.
 *
 * This is the main audio player in our application. It was originally designed
 * to play only MP3 files, but now we want to add support for VLC and MP4
 * without changing the client code.
 *
 * KEY POINT: This class doesn't know about VlcPlayer or Mp4Player!
 * It only knows about the MediaPlayer interface. The adapter handles
 * the complexity of working with different formats.
 *
 * This demonstrates the power of the Adapter pattern:
 * - Client code remains unchanged
 * - New functionality added through adaptation
 * - Loose coupling between client and adaptees
 *
 * @author Hassan Bazzoun
 */
public class AudioPlayer implements MediaPlayer {

    /**
     * Adapter instance - used for formats this player doesn't natively support.
     * Created only when needed (lazy initialization).
     */
    private MediaAdapter mediaAdapter;

    /**
     * Plays audio files of various formats.
     *
     * Native support: MP3 (built-in)
     * Adapted support: VLC, MP4 (through MediaAdapter)
     *
     * This method demonstrates how the client uses the adapter without
     * knowing the details of VlcPlayer or Mp4Player.
     *
     * @param audioType The type of audio file (mp3, mp4, vlc)
     * @param fileName The name of the file to play
     */
    @Override
    public void play(String audioType, String fileName) {

        // Native support for MP3 - no adapter needed
        if (audioType.equalsIgnoreCase("mp3")) {
            System.out.println("Playing MP3 file: " + fileName);
            System.out.println("  [Built-in Player] Decoding MP3 audio...");
            System.out.println("  [Built-in Player] Audio streaming...");
        }
        // For VLC and MP4, use the adapter
        else if (audioType.equalsIgnoreCase("vlc") || audioType.equalsIgnoreCase("mp4")) {
            // Create adapter for the specific format
            mediaAdapter = new MediaAdapter(audioType);

            // Use the adapter to play the file
            // Notice: We're calling the same play() method!
            // The adapter handles the translation to playVlc() or playMp4()
            mediaAdapter.play(audioType, fileName);
        }
        // Unsupported format
        else {
            System.out.println("Invalid media type: " + audioType);
            System.out.println("Supported formats: mp3, mp4, vlc");
        }
    }

    /**
     * Plays with volume control - demonstrates extended functionality.
     *
     * @param audioType The type of audio file
     * @param fileName The name of the file to play
     * @param volume Volume level (0-100)
     */
    public void playWithVolume(String audioType, String fileName, int volume) {
        System.out.println("\n[AudioPlayer] Setting volume to: " + volume + "%");
        play(audioType, fileName);
    }
}
