package org.example.sony;

/**
 * Enum representing the possible states of a Machine.
 * Used in the Observer pattern to provide type-safe state management.
 * Each state transition triggers notifications to all registered Observers.
 */
public enum MachineState {
    PRODUCING,
    IDLE,
    STARVED
}
