package com.designpatterns.structural.facade;

/**
 * Demonstration of the Facade Design Pattern
 *
 * This demo shows the difference between:
 * 1. Using subsystems directly (complex, error-prone)
 * 2. Using the Facade pattern (simple, clean)
 *
 * The Facade pattern provides a unified interface to a set of interfaces in a subsystem.
 * It defines a higher-level interface that makes the subsystem easier to use.
 *
 * @author Hassan Bazzoun
 */
public class FacadeDemo {

    public static void main(String[] args) {
        // Initialize all subsystem components
        DVDPlayer dvdPlayer = new DVDPlayer();
        Projector projector = new Projector(dvdPlayer);
        SoundSystem soundSystem = new SoundSystem();
        Lights lights = new Lights();

        System.out.println("╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║          FACADE PATTERN DEMO - HOME THEATER SYSTEM            ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");

        // ============================================================
        // SCENARIO 1: Without Facade (Complex and Error-Prone)
        // ============================================================
        System.out.println("\n" + "=".repeat(65));
        System.out.println("SCENARIO 1: WITHOUT FACADE (Direct Subsystem Interaction)");
        System.out.println("=".repeat(65));
        System.out.println("Problem: Client must know and manage all subsystem components");
        System.out.println("         in the correct order. This is complex and error-prone.\n");

        watchMovieWithoutFacade(dvdPlayer, projector, soundSystem, lights, "The Matrix");

        System.out.println("\n" + "-".repeat(65) + "\n");

        endMovieWithoutFacade(dvdPlayer, projector, soundSystem, lights);

        // ============================================================
        // SCENARIO 2: With Facade (Simple and Clean)
        // ============================================================
        System.out.println("\n" + "=".repeat(65));
        System.out.println("SCENARIO 2: WITH FACADE (Simplified Interface)");
        System.out.println("=".repeat(65));
        System.out.println("Solution: Facade provides a simple interface that handles all");
        System.out.println("          the complexity internally.\n");

        // Create the facade
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(dvdPlayer, projector,
                                                               soundSystem, lights);

        // Watch a movie with just one simple call!
        homeTheater.watchMovie("Inception");

        // Pause functionality
        homeTheater.pauseMovie();

        // Resume functionality
        homeTheater.resumeMovie();

        // Adjust volume
        homeTheater.adjustVolume(5);

        // End the movie with just one simple call!
        homeTheater.endMovie();

        // ============================================================
        // Summary
        // ============================================================
        System.out.println("=".repeat(65));
        System.out.println("SUMMARY: Benefits of Facade Pattern");
        System.out.println("=".repeat(65));
        System.out.println("✓ Simplicity: Client code is much simpler and cleaner");
        System.out.println("✓ Decoupling: Client doesn't need to know about subsystems");
        System.out.println("✓ Ease of Use: Single point of interaction");
        System.out.println("✓ Maintainability: Changes to subsystems don't affect clients");
        System.out.println("✓ Flexibility: Still allows direct subsystem access if needed");
        System.out.println("=".repeat(65));
    }

    /**
     * Demonstrates watching a movie WITHOUT using the Facade pattern
     * Notice how complex and tedious this is!
     */
    private static void watchMovieWithoutFacade(DVDPlayer dvdPlayer, Projector projector,
                                                SoundSystem soundSystem, Lights lights,
                                                String movie) {
        System.out.println("Client must manually control each subsystem:\n");

        // Client needs to know about all components and their correct order
        lights.dim(10);

        projector.on();
        projector.setInput(dvdPlayer);
        projector.wideScreenMode();
        projector.focus();

        soundSystem.on();
        soundSystem.setDVDAudio();
        soundSystem.setSurroundSound();
        soundSystem.setVolume(8);

        dvdPlayer.on();
        dvdPlayer.insertDVD(movie);
        dvdPlayer.play();

        System.out.println("\nResult: Movie is playing, but it took many steps!");
    }

    /**
     * Demonstrates ending a movie WITHOUT using the Facade pattern
     * Again, notice the complexity!
     */
    private static void endMovieWithoutFacade(DVDPlayer dvdPlayer, Projector projector,
                                             SoundSystem soundSystem, Lights lights) {
        System.out.println("Client must manually shut down each subsystem:\n");

        // Client needs to remember to shut down everything properly
        dvdPlayer.stop();
        dvdPlayer.eject();
        dvdPlayer.off();

        projector.off();

        soundSystem.off();

        lights.on();

        System.out.println("\nResult: Everything is shut down, but required many steps!");
    }
}
