package com.designpatterns.behavioral.iterator;

/**
 * Playlist interface - represents an aggregate (collection) of songs.
 * This interface defines the contract for all playlist implementations.
 *
 * The key method is createIterator(), which returns an iterator for traversing
 * the playlist. This allows different playlist implementations to use different
 * internal storage mechanisms (array, list, etc.) while providing a uniform
 * traversal interface.
 *
 * @author Hassan Bazzoun
 */
public interface Playlist {

    /**
     * Creates an iterator for traversing the songs in this playlist.
     * This is the factory method for creating iterators.
     *
     * @return an iterator for this playlist
     */
    Iterator<Song> createIterator();

    /**
     * Adds a song to the playlist.
     *
     * @param song the song to add
     */
    void addSong(Song song);

    /**
     * Gets the name of this playlist.
     *
     * @return the playlist name
     */
    String getName();

    /**
     * Gets the total number of songs in this playlist.
     *
     * @return the song count
     */
    int getSize();
}
