package com.designpatterns.structural.adapter;

/**
 * Demo class to demonstrate the Adapter pattern in action.
 *
 * The Adapter pattern allows incompatible interfaces to work together.
 * It acts as a bridge between two incompatible interfaces.
 *
 * SCENARIO:
 * We have an AudioPlayer that was designed to play MP3 files.
 * Now we want to add support for VLC and MP4 formats, but these
 * formats use a different interface (AdvancedMediaPlayer).
 *
 * Instead of changing the AudioPlayer or creating duplicate code,
 * we use an adapter to make these formats compatible!
 *
 * REAL-WORLD EXAMPLES OF ADAPTER PATTERN:
 * - Power adapters for international travel
 * - Card readers (SD to USB)
 * - HDMI to VGA converters
 * - Java's Arrays.asList() - adapts array to List interface
 * - InputStreamReader - adapts InputStream to Reader interface
 *
 * @author Hassan Bazzoun
 */
public class AdapterDemo {

    public static void main(String[] args) {
        System.out.println("=== Adapter Pattern Demo ===\n");
        System.out.println("Scenario: Universal Audio Player with Multiple Format Support\n");

        // Demo 1: Basic usage with different formats
        demonstrateBasicUsage();

        System.out.println("\n" + "=".repeat(70) + "\n");

        // Demo 2: Real-world playlist scenario
        demonstratePlaylist();

        System.out.println("\n" + "=".repeat(70) + "\n");

        // Demo 3: Show the benefits of adapter pattern
        demonstrateBenefits();

        System.out.println("\n" + "=".repeat(70) + "\n");

        // Demo 4: Error handling
        demonstrateErrorHandling();
    }

    /**
     * Demo 1: Shows basic usage with different audio formats.
     */
    private static void demonstrateBasicUsage() {
        System.out.println("Demo 1: Playing Different Audio Formats");
        System.out.println("-".repeat(60));

        AudioPlayer audioPlayer = new AudioPlayer();

        // Play MP3 - native support, no adapter needed
        System.out.println("\n1. Playing MP3 (Native Support):");
        System.out.println("   " + "-".repeat(40));
        audioPlayer.play("mp3", "song.mp3");

        // Play MP4 - requires adapter
        System.out.println("\n2. Playing MP4 (Through Adapter):");
        System.out.println("   " + "-".repeat(40));
        audioPlayer.play("mp4", "video.mp4");

        // Play VLC - requires adapter
        System.out.println("\n3. Playing VLC (Through Adapter):");
        System.out.println("   " + "-".repeat(40));
        audioPlayer.play("vlc", "movie.vlc");

        System.out.println("\n✓ Notice: Client code (AudioPlayer) works seamlessly with all formats!");
        System.out.println("✓ The adapter handles the complexity of different interfaces.");
    }

    /**
     * Demo 2: Simulates playing a mixed-format playlist.
     */
    private static void demonstratePlaylist() {
        System.out.println("Demo 2: Playing a Mixed-Format Playlist");
        System.out.println("-".repeat(60));

        AudioPlayer audioPlayer = new AudioPlayer();

        // Simulated playlist with different formats
        String[][] playlist = {
            {"mp3", "01-intro.mp3"},
            {"mp4", "02-music-video.mp4"},
            {"vlc", "03-concert.vlc"},
            {"mp3", "04-outro.mp3"}
        };

        System.out.println("\nPlaylist Queue:");
        for (int i = 0; i < playlist.length; i++) {
            System.out.println((i + 1) + ". " + playlist[i][1] + " [" + playlist[i][0].toUpperCase() + "]");
        }

        System.out.println("\nNow Playing:");
        System.out.println("=".repeat(60));

        for (int i = 0; i < playlist.length; i++) {
            System.out.println("\nTrack " + (i + 1) + " of " + playlist.length);
            System.out.println("-".repeat(60));
            audioPlayer.play(playlist[i][0], playlist[i][1]);

            // Simulate playback time
            if (i < playlist.length - 1) {
                System.out.println("  [...playback complete...]");
            }
        }

        System.out.println("\n✓ Playlist completed successfully!");
        System.out.println("✓ All formats played using the same interface!");
    }

    /**
     * Demo 3: Highlights the benefits of using the Adapter pattern.
     */
    private static void demonstrateBenefits() {
        System.out.println("Demo 3: Benefits of Adapter Pattern");
        System.out.println("-".repeat(60));

        System.out.println("\n🎯 Key Benefits Demonstrated:");
        System.out.println();
        System.out.println("1. SINGLE INTERFACE FOR CLIENT");
        System.out.println("   ✓ AudioPlayer only knows about MediaPlayer interface");
        System.out.println("   ✓ Doesn't need to know about VlcPlayer or Mp4Player classes");
        System.out.println();

        System.out.println("2. NO CLIENT CODE CHANGES");
        System.out.println("   ✓ AudioPlayer code didn't change when adding VLC/MP4 support");
        System.out.println("   ✓ New formats added without modifying existing code");
        System.out.println();

        System.out.println("3. REUSABILITY");
        System.out.println("   ✓ VlcPlayer and Mp4Player can be used elsewhere");
        System.out.println("   ✓ MediaAdapter can be extended for new formats");
        System.out.println();

        System.out.println("4. LOOSE COUPLING");
        System.out.println("   ✓ Client depends on abstraction (MediaPlayer)");
        System.out.println("   ✓ Easy to swap implementations without breaking client");
        System.out.println();

        System.out.println("5. FOLLOWS SOLID PRINCIPLES");
        System.out.println("   ✓ Single Responsibility: Each class has one job");
        System.out.println("   ✓ Open-Closed: Open for extension, closed for modification");
        System.out.println("   ✓ Dependency Inversion: Depend on abstractions");

        // Demonstrate with volume control
        System.out.println("\n" + "-".repeat(60));
        System.out.println("Example: Extended Functionality (Volume Control)");
        System.out.println("-".repeat(60));

        AudioPlayer player = new AudioPlayer();
        player.playWithVolume("mp4", "action-movie.mp4", 75);
    }

    /**
     * Demo 4: Shows error handling for unsupported formats.
     */
    private static void demonstrateErrorHandling() {
        System.out.println("Demo 4: Error Handling");
        System.out.println("-".repeat(60));

        AudioPlayer audioPlayer = new AudioPlayer();

        System.out.println("\nTrying to play unsupported format:");
        System.out.println("-".repeat(40));
        audioPlayer.play("avi", "video.avi");

        System.out.println("\n✓ Graceful error handling!");
        System.out.println("✓ To support new formats, simply:");
        System.out.println("  1. Create new AdvancedMediaPlayer implementation");
        System.out.println("  2. Update MediaAdapter to handle the new format");
        System.out.println("  3. No changes needed in AudioPlayer (client)!");
    }

    /**
     * Shows how adapter pattern compares to alternative approaches.
     */
    @SuppressWarnings("unused")
    private static void showAlternativeComparison() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("Alternative Approaches vs Adapter Pattern");
        System.out.println("=".repeat(70));

        System.out.println("\nWITHOUT ADAPTER PATTERN:");
        System.out.println("-".repeat(60));
        System.out.println("❌ Option 1: Modify AudioPlayer directly");
        System.out.println("   Problem: Violates Open-Closed Principle");
        System.out.println("   Problem: Client class becomes bloated");
        System.out.println();
        System.out.println("❌ Option 2: Create separate classes for each format");
        System.out.println("   Problem: Code duplication");
        System.out.println("   Problem: Hard to maintain consistency");
        System.out.println();
        System.out.println("❌ Option 3: Force VlcPlayer/Mp4Player to implement MediaPlayer");
        System.out.println("   Problem: Can't modify third-party/legacy code");
        System.out.println("   Problem: May break existing functionality");

        System.out.println("\n\nWITH ADAPTER PATTERN:");
        System.out.println("-".repeat(60));
        System.out.println("✅ Client code unchanged");
        System.out.println("✅ Existing classes unchanged");
        System.out.println("✅ Easy to extend");
        System.out.println("✅ Follows SOLID principles");
        System.out.println("✅ Clean separation of concerns");
    }
}
