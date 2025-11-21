package com.designpatterns.behavioral.iterator;

import java.util.NoSuchElementException;

/**
 * ArrayPlaylist - a playlist implementation using a fixed-size array.
 * This represents a "Classic MP3 Player" playlist with limited capacity.
 *
 * This class demonstrates how the Iterator pattern can work with array-based collections.
 * The internal storage is an array, but clients don't need to know this -
 * they just use the iterator to traverse songs.
 *
 * @author Hassan Bazzoun
 */
public class ArrayPlaylist implements Playlist {
    private static final int MAX_SONGS = 50;
    private final Song[] songs;
    private int numberOfSongs;
    private final String name;

    public ArrayPlaylist(String name) {
        this.name = name;
        this.songs = new Song[MAX_SONGS];
        this.numberOfSongs = 0;
    }

    /**
     * Adds a song to the playlist.
     * Note: This implementation has a fixed capacity.
     */
    @Override
    public void addSong(Song song) {
        if (numberOfSongs >= MAX_SONGS) {
            System.out.println("⚠️  Playlist is full! Cannot add: " + song.getTitle());
            return;
        }
        songs[numberOfSongs] = song;
        numberOfSongs++;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return numberOfSongs;
    }

    /**
     * Creates an iterator for this array-based playlist.
     * The iterator knows how to traverse the internal array structure.
     */
    @Override
    public Iterator<Song> createIterator() {
        return new ArrayPlaylistIterator();
    }

    /**
     * Inner class - Iterator for ArrayPlaylist.
     * This class knows the internal structure of ArrayPlaylist (it's an array)
     * and provides methods to traverse it sequentially.
     *
     * The Iterator pattern encapsulates the traversal logic, so clients don't
     * need to know about the array implementation.
     */
    private class ArrayPlaylistIterator implements Iterator<Song> {
        private int currentPosition = 0;

        @Override
        public boolean hasNext() {
            return currentPosition < numberOfSongs && songs[currentPosition] != null;
        }

        @Override
        public Song next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more songs in the playlist");
            }
            Song song = songs[currentPosition];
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

            // Shift elements left to fill the gap
            for (int i = removeIndex; i < numberOfSongs - 1; i++) {
                songs[i] = songs[i + 1];
            }

            songs[numberOfSongs - 1] = null;
            numberOfSongs--;
            currentPosition--;
        }
    }
}
