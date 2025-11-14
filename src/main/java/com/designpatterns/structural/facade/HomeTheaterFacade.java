package com.designpatterns.structural.facade;

/**
 * Facade Pattern Implementation
 *
 * Provides a simplified interface to a complex subsystem of home theater components.
 * This facade hides the complexity of multiple subsystem components (DVDPlayer,
 * Projector, SoundSystem, Lights) and provides easy-to-use methods for common operations.
 *
 * Benefits:
 * - Simplifies the interface for client code
 * - Reduces coupling between clients and subsystems
 * - Makes the subsystem easier to use
 * - Provides a single point of control for complex operations
 *
 * @author Hassan Bazzoun
 */
public class HomeTheaterFacade {
    private DVDPlayer dvdPlayer;
    private Projector projector;
    private SoundSystem soundSystem;
    private Lights lights;

    /**
     * Constructor initializes all subsystem components
     *
     * @param dvdPlayer the DVD player component
     * @param projector the projector component
     * @param soundSystem the sound system component
     * @param lights the lighting component
     */
    public HomeTheaterFacade(DVDPlayer dvdPlayer, Projector projector,
                            SoundSystem soundSystem, Lights lights) {
        this.dvdPlayer = dvdPlayer;
        this.projector = projector;
        this.soundSystem = soundSystem;
        this.lights = lights;
    }

    /**
     * Simplified method to watch a movie
     * Orchestrates multiple subsystem calls in the correct order
     *
     * @param movie the name of the movie to watch
     */
    public void watchMovie(String movie) {
        System.out.println("\n=== Get ready to watch a movie... ===\n");

        // Prepare the theater environment
        lights.dim(10);

        // Setup projector
        projector.on();
        projector.wideScreenMode();
        projector.focus();

        // Setup sound system
        soundSystem.on();
        soundSystem.setDVDAudio();
        soundSystem.setSurroundSound();
        soundSystem.setVolume(8);

        // Setup and play DVD
        dvdPlayer.on();
        dvdPlayer.insertDVD(movie);
        dvdPlayer.play();

        System.out.println("\n=== Movie is now playing! Enjoy! ===\n");
    }

    /**
     * Simplified method to end the movie
     * Properly shuts down all subsystems in the correct order
     */
    public void endMovie() {
        System.out.println("\n=== Shutting down the movie theater... ===\n");

        // Stop and cleanup DVD
        dvdPlayer.stop();
        dvdPlayer.eject();
        dvdPlayer.off();

        // Turn off projector
        projector.off();

        // Turn off sound system
        soundSystem.off();

        // Turn on lights
        lights.on();

        System.out.println("\n=== Movie theater is shut down. ===\n");
    }

    /**
     * Pause the currently playing movie
     */
    public void pauseMovie() {
        System.out.println("\n=== Pausing the movie... ===\n");
        dvdPlayer.pause();
    }

    /**
     * Resume the currently paused movie
     */
    public void resumeMovie() {
        System.out.println("\n=== Resuming the movie... ===\n");
        dvdPlayer.play();
    }

    /**
     * Adjust volume during movie playback
     *
     * @param level the volume level (0-10)
     */
    public void adjustVolume(int level) {
        System.out.println("\n=== Adjusting volume... ===\n");
        soundSystem.setVolume(level);
    }
}
