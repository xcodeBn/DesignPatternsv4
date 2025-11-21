package com.designpatterns.behavioral.iterator;

/**
 * Iterator interface - defines the operations for traversing a collection.
 * This interface provides a uniform way to access elements of different collections
 * without exposing their underlying representation.
 *
 * The Iterator pattern lets you traverse elements of a collection without exposing
 * the collection's internal structure (array, list, tree, etc.).
 *
 * @author Hassan Bazzoun
 * @param <T> the type of elements returned by this iterator
 */
public interface Iterator<T> {

    /**
     * Returns true if there are more elements to iterate over.
     *
     * @return true if the iteration has more elements
     */
    boolean hasNext();

    /**
     * Returns the next element in the iteration.
     *
     * @return the next element
     * @throws java.util.NoSuchElementException if there are no more elements
     */
    T next();

    /**
     * Removes the last element returned by this iterator (optional operation).
     * This method can be called only once per call to next().
     *
     * @throws UnsupportedOperationException if the remove operation is not supported
     * @throws IllegalStateException if next has not yet been called, or remove has
     *         already been called after the last call to next
     */
    default void remove() {
        throw new UnsupportedOperationException("Remove operation is not supported");
    }

    /**
     * Resets the iterator to the beginning of the collection (optional operation).
     *
     * @throws UnsupportedOperationException if the reset operation is not supported
     */
    default void reset() {
        throw new UnsupportedOperationException("Reset operation is not supported");
    }
}
