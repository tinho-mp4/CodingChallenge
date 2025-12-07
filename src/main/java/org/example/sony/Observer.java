package org.example.sony;

/**
 * Abstract Observer in the Observer Pattern.
 */
public abstract class Observer {

    protected String name;

    public Observer(String name) {
        this.name = name;
    }

    /**
     * Called by Subject when its state changes.
     *
     * @param state new state of the subject
     * @param from name of the subject
     */
    public abstract void update(MachineState state, String from);

}
