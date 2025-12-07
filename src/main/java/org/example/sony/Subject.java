package org.example.sony;

import java.util.ArrayList;
import java.util.List;

/**
 *  Subject in the Observer Pattern
 *  Holds a state and list of observers.
*/
public abstract class Subject {

    protected MachineState state;
    private final List<Observer> observers = new ArrayList<>();

    public MachineState getState() {
        return state;
    }

    /**
     * Change the state and notify observers.
     *
     * @param state new machine state
     * @param from identifier of the subject
     */
    public void setState(MachineState state, String from) {
        this.state = state;
        notifyAllObservers(from);
    }

    /**
     * Register an observer's interest.
     */
    public void attach(Observer observer) {
        observers.add(observer);
    }

    /**
     * Notify all observers.
     */
    protected void notifyAllObservers(String from) {
        for (Observer observer : observers) {
            observer.update(state, from);
        }
    }
}
