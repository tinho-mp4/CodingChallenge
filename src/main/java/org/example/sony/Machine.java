package org.example.sony;

/**
 * Concrete Subject representing a manufacturing machine.
 */
public class Machine extends Subject{

    private final String name;

    public Machine(String name) {
        this.name = name;
        this.state = MachineState.IDLE;
    }

    /**
     * Get the machine name.
     *
     * @return name of the machine
     */
    public String getName() {
        return name;
    }

    /**
     * Change the state of the machine.
     * @param state new state of the machine
     */
    public void setState(MachineState state) {
        super.setState(state, name);
    }
}
