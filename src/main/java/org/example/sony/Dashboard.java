package org.example.sony;


/**
 * Concrete Observer in the Observer Pattern.
 */
public class Dashboard extends Observer{

    private final MachineWebSocketServer webSocketServer;

    public Dashboard(String name, MachineWebSocketServer webSocketServer) {
        super(name);
        this.webSocketServer = webSocketServer;
    }

    /**
     * Called by Subject when its state changes.
     *
     * @param state new state of the subject
     * @param from name of the subject
     */
    @Override
    public void update(MachineState state, String from) {
        String message =
                "{\"machineName\":\"" + from + "\",\"state\":\"" + state + "\"}";

        System.out.println(message);
        webSocketServer.broadcast(message);
    }
}
