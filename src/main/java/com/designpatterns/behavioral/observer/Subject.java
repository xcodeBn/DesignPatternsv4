package com.designpatterns.behavioral.observer;

/**
 * Subject interface that defines methods for attaching, detaching, and notifying observers.
 * Concrete subjects must implement these methods to manage their observer lists.
 *
 * @author Hassan Bazzoun
 */
public interface Subject {
    /**
     * Registers an observer to receive updates.
     *
     * @param observer the observer to register
     */
    void registerObserver(Observer observer);

    /**
     * Removes an observer from receiving updates.
     *
     * @param observer the observer to remove
     */
    void removeObserver(Observer observer);

    /**
     * Notifies all registered observers of state changes.
     */
    void notifyObservers();
}
