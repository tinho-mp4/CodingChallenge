package org.example.sony;

/**
 * Concrete Observer in the Observer Pattern.
 */
public class Employee extends Observer {

    private final String role;

    public Employee(String name, String role) {
        super(name);
        this.role = role;
    }

    /**
     * Get the employee's role.
     * @return role of the employee
     */
    public String getRole() {
        return role;
    }

    /**
     * Called by Subject when its state changes.
     *
     * @param state new state of the subject
     * @param from name of the subject
     */
    @Override
    public void update(MachineState state, String from) {
        System.out.printf(
                "%s (%s) – Machine '%s' is now %s%n",
                name, role, from, state
        );
    }
}
