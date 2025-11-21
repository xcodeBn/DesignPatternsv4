package com.designpatterns.behavioral.iterator;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * StreamingPlaylist - a playlist implementation using ArrayList.
 * This represents a modern "Streaming Service" playlist with unlimited capacity.
 *
 * This class demonstrates how the Iterator pattern can work with List-based collections.
 * The internal storage is an ArrayList, but clients don't need to know this -
 * they just use the iterator to traverse songs.
 *
 * Even though this uses ArrayList internally (which has its own iterator), we create
 * our own iterator to demonstrate the pattern and maintain consistent interface
 * with ArrayPlaylist.
 *
 * @author Hassan Bazzoun
 */
public class StreamingPlaylist implements Playlist {
    private final List<Song> songs;
    private final String name;

    public StreamingPlaylist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    /**
     * Adds a song to the playlist.
     * Note: This implementation has unlimited capacity (limited only by memory).
     */
    @Override
    public void addSong(Song song) {
        songs.add(song);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return songs.size();
    }

    /**
     * Creates an iterator for this List-based playlist.
     * The iterator knows how to traverse the internal ArrayList structure.
     */
    @Override
    public Iterator<Song> createIterator() {
        return new StreamingPlaylistIterator();
    }

    /**
     * Inner class - Iterator for StreamingPlaylist.
     * This class knows the internal structure of StreamingPlaylist (it's an ArrayList)
     * and provides methods to traverse it sequentially.
     *
     * Notice how this iterator implementation is different from ArrayPlaylistIterator,
     * yet both implement the same Iterator interface. This is the power of the
     * Iterator pattern - clients can use the same interface to traverse different
     * collection types.
     */
    private class StreamingPlaylistIterator implements Iterator<Song> {
        private int currentPosition = 0;

        @Override
        public boolean hasNext() {
            return currentPosition < songs.size();
        }

        @Override
        public Song next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more songs in the playlist");
            }
            Song song = songs.get(currentPosition);
            currentPosition++;
            return song;
        }

        @Override
        public void reset() {
            currentPosition = 0;
        }

        @Override
        public void remove() {
            if (currentPosition <= 0) {
                throw new IllegalStateException("Cannot remove before calling next()");
            }

            int removeIndex = currentPosition - 1;
            songs.remove(removeIndex);
            currentPosition--;
        }
    }
}
