package com.designpatterns.behavioral.iterator;

/**
 * Represents a song - the element that will be iterated over.
 * This is a simple data class that holds song information.
 *
 * @author Hassan Bazzoun
 */
public class Song {
    private final String title;
    private final String artist;
    private final String album;
    private final int durationSeconds;

    public Song(String title, String artist, String album, int durationSeconds) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getAlbum() {
        return album;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    /**
     * Get formatted duration as MM:SS
     */
    public String getFormattedDuration() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        return String.format("%d:%02d", minutes, seconds);
    }

    @Override
    public String toString() {
        return String.format("\"%s\" by %s [%s] - %s",
                title, artist, album, getFormattedDuration());
    }
}
