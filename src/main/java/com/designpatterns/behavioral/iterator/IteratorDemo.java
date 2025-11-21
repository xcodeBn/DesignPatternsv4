package com.designpatterns.behavioral.iterator;

/**
 * Demo class demonstrating the Iterator Design Pattern.
 * Shows how to traverse different collection types using a uniform interface.
 *
 * The Iterator pattern provides a way to access elements of an aggregate object
 * sequentially without exposing its underlying representation.
 *
 * @author Hassan Bazzoun
 */
public class IteratorDemo {

    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("       ITERATOR PATTERN - MUSIC PLAYLIST DEMO");
        System.out.println("==========================================================");
        System.out.println("\nThe Iterator pattern provides a way to access elements of");
        System.out.println("a collection sequentially without exposing its internal structure.");
        System.out.println("\nIn this demo, we have two different playlist implementations:");
        System.out.println("1. ArrayPlaylist - Uses a fixed-size array (classic MP3 player)");
        System.out.println("2. StreamingPlaylist - Uses ArrayList (modern streaming service)");
        System.out.println("\nBoth provide the same iterator interface for traversing songs!");
        System.out.println("==========================================================\n");

        // Create playlists
        Playlist rockClassics = new ArrayPlaylist("Rock Classics");
        Playlist streamingHits = new StreamingPlaylist("Streaming Hits");

        // Scenario 1: Populate playlists
        System.out.println("##########################################################");
        System.out.println("SCENARIO 1: Creating and Populating Playlists");
        System.out.println("##########################################################\n");

        System.out.println("Adding songs to '" + rockClassics.getName() + "' (Array-based):");
        rockClassics.addSong(new Song("Bohemian Rhapsody", "Queen", "A Night at the Opera", 354));
        rockClassics.addSong(new Song("Stairway to Heaven", "Led Zeppelin", "Led Zeppelin IV", 482));
        rockClassics.addSong(new Song("Hotel California", "Eagles", "Hotel California", 391));
        rockClassics.addSong(new Song("Sweet Child O' Mine", "Guns N' Roses", "Appetite for Destruction", 356));
        System.out.println("✓ Added " + rockClassics.getSize() + " songs\n");

        System.out.println("Adding songs to '" + streamingHits.getName() + "' (ArrayList-based):");
        streamingHits.addSong(new Song("Blinding Lights", "The Weeknd", "After Hours", 200));
        streamingHits.addSong(new Song("Shape of You", "Ed Sheeran", "÷", 233));
        streamingHits.addSong(new Song("Someone Like You", "Adele", "21", 285));
        streamingHits.addSong(new Song("Uptown Funk", "Mark Ronson ft. Bruno Mars", "Uptown Special", 269));
        streamingHits.addSong(new Song("Levitating", "Dua Lipa", "Future Nostalgia", 203));
        System.out.println("✓ Added " + streamingHits.getSize() + " songs\n");

        // Scenario 2: Basic iteration
        System.out.println("\n##########################################################");
        System.out.println("SCENARIO 2: Basic Iteration - Traversing Playlists");
        System.out.println("##########################################################\n");

        System.out.println("Playing: " + rockClassics.getName());
        System.out.println("--------------------------------------------------");
        printPlaylist(rockClassics);

        System.out.println("\nPlaying: " + streamingHits.getName());
        System.out.println("--------------------------------------------------");
        printPlaylist(streamingHits);

        // Scenario 3: Polymorphism - treating different playlists uniformly
        System.out.println("\n##########################################################");
        System.out.println("SCENARIO 3: Polymorphism - Uniform Interface");
        System.out.println("##########################################################\n");

        System.out.println("Creating a music player that can play ANY playlist:");
        System.out.println("(Works with both Array and ArrayList implementations!)\n");

        MusicPlayer player = new MusicPlayer();

        System.out.println(">>> Adding playlists to music player...");
        player.addPlaylist(rockClassics);
        player.addPlaylist(streamingHits);

        System.out.println(">>> Playing all playlists:");
        player.playAllPlaylists();

        // Scenario 4: Iterator operations (reset, hasNext)
        System.out.println("\n##########################################################");
        System.out.println("SCENARIO 4: Iterator Operations");
        System.out.println("##########################################################\n");

        System.out.println("Demonstrating iterator reset functionality:\n");

        Iterator<Song> iterator = rockClassics.createIterator();

        System.out.println("First pass through playlist:");
        System.out.println("--------------------------------------------------");
        int count = 0;
        while (iterator.hasNext()) {
            Song song = iterator.next();
            count++;
            System.out.println(count + ". " + song.getTitle() + " - " + song.getArtist());
        }

        System.out.println("\n>>> Resetting iterator...\n");
        iterator.reset();

        System.out.println("Second pass through same playlist:");
        System.out.println("--------------------------------------------------");
        count = 0;
        while (iterator.hasNext()) {
            Song song = iterator.next();
            count++;
            System.out.println(count + ". " + song.getTitle() + " - " + song.getArtist());
        }

        // Scenario 5: Remove operation
        System.out.println("\n##########################################################");
        System.out.println("SCENARIO 5: Iterator Remove Operation");
        System.out.println("##########################################################\n");

        Playlist editablePlaylist = new StreamingPlaylist("Workout Mix");
        editablePlaylist.addSong(new Song("Eye of the Tiger", "Survivor", "Eye of the Tiger", 246));
        editablePlaylist.addSong(new Song("We Will Rock You", "Queen", "News of the World", 122));
        editablePlaylist.addSong(new Song("Thunderstruck", "AC/DC", "The Razors Edge", 292));

        System.out.println("Original playlist (" + editablePlaylist.getSize() + " songs):");
        printPlaylist(editablePlaylist);

        System.out.println("\n>>> Removing songs that are shorter than 200 seconds...");

        Iterator<Song> removeIterator = editablePlaylist.createIterator();
        while (removeIterator.hasNext()) {
            Song song = removeIterator.next();
            if (song.getDurationSeconds() < 200) {
                System.out.println("  Removing: " + song.getTitle() + " (" + song.getFormattedDuration() + ")");
                removeIterator.remove();
            }
        }

        System.out.println("\nUpdated playlist (" + editablePlaylist.getSize() + " songs):");
        printPlaylist(editablePlaylist);

        // Scenario 6: Benefits demonstration
        System.out.println("\n##########################################################");
        System.out.println("SCENARIO 6: Benefits of Iterator Pattern");
        System.out.println("##########################################################\n");

        System.out.println("✅ BENEFIT 1: Uniform Access");
        System.out.println("   • Client code doesn't need to know if playlist uses array or list");
        System.out.println("   • Same iteration code works for both implementations\n");

        System.out.println("✅ BENEFIT 2: Encapsulation");
        System.out.println("   • Internal structure (array/list) is hidden from clients");
        System.out.println("   • Can change implementation without affecting client code\n");

        System.out.println("✅ BENEFIT 3: Single Responsibility");
        System.out.println("   • Playlist manages song storage");
        System.out.println("   • Iterator manages traversal logic\n");

        System.out.println("✅ BENEFIT 4: Multiple Iterators");
        System.out.println("   • Can have multiple iterators on same collection");
        System.out.println("   • Each maintains its own traversal state\n");

        // Demonstrate multiple concurrent iterators
        System.out.println(">>> Demonstrating multiple concurrent iterators:");
        Iterator<Song> iter1 = rockClassics.createIterator();
        Iterator<Song> iter2 = rockClassics.createIterator();

        System.out.println("Iterator 1: " + (iter1.hasNext() ? iter1.next().getTitle() : ""));
        System.out.println("Iterator 1: " + (iter1.hasNext() ? iter1.next().getTitle() : ""));
        System.out.println("Iterator 2: " + (iter2.hasNext() ? iter2.next().getTitle() : ""));
        System.out.println("Iterator 1: " + (iter1.hasNext() ? iter1.next().getTitle() : ""));
        System.out.println("(Both iterators maintain independent state!)");

        // Summary
        System.out.println("\n==========================================================");
        System.out.println("       ITERATOR PATTERN DEMO COMPLETE");
        System.out.println("==========================================================");
        System.out.println("\nKey Takeaways:");
        System.out.println("1. Iterator provides uniform way to traverse different collections");
        System.out.println("2. Hides internal structure of collections from clients");
        System.out.println("3. Supports multiple simultaneous traversals");
        System.out.println("4. Separates collection management from traversal logic");
        System.out.println("5. Makes it easy to add new collection types");
        System.out.println("\nReal-world Applications:");
        System.out.println("• File system navigation (files and folders)");
        System.out.println("• Database result sets (iterating through query results)");
        System.out.println("• Social media feeds (scrolling through posts)");
        System.out.println("• E-commerce product catalogs");
        System.out.println("• Graph and tree traversals");
        System.out.println("==========================================================\n");
    }

    /**
     * Helper method to print all songs in a playlist using its iterator.
     * Notice how this method doesn't care whether the playlist uses an array or list!
     */
    private static void printPlaylist(Playlist playlist) {
        Iterator<Song> iterator = playlist.createIterator();
        int position = 1;

        if (!iterator.hasNext()) {
            System.out.println("(empty playlist)");
            return;
        }

        while (iterator.hasNext()) {
            Song song = iterator.next();
            System.out.println(position + ". " + song);
            position++;
        }
    }

    /**
     * Simple music player class that can play any playlist,
     * demonstrating polymorphism with the Iterator pattern.
     */
    static class MusicPlayer {
        private final java.util.List<Playlist> playlists = new java.util.ArrayList<>();

        public void addPlaylist(Playlist playlist) {
            playlists.add(playlist);
            System.out.println("  Added: " + playlist.getName() + " (" + playlist.getSize() + " songs)");
        }

        public void playAllPlaylists() {
            System.out.println();
            for (Playlist playlist : playlists) {
                System.out.println("▶️  Now playing: " + playlist.getName());
                System.out.println("   --------------------------------------------------");

                // Use the iterator - works for ANY playlist implementation!
                Iterator<Song> iterator = playlist.createIterator();
                int position = 1;
                while (iterator.hasNext()) {
                    Song song = iterator.next();
                    System.out.println("   " + position + ". " + song.getTitle() + " - " + song.getArtist());
                    position++;
                }
                System.out.println();
            }
        }
    }
}
