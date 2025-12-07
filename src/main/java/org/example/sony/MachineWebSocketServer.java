package org.example.sony;

import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;

import java.net.InetSocketAddress;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Simple WebSocket server to broadcast machine update to connected client.
 */
public class MachineWebSocketServer extends WebSocketServer {

    private final Set<WebSocket> clients =
            Collections.synchronizedSet(new HashSet<>());

    public MachineWebSocketServer(InetSocketAddress address) {
        super(address);
    }

    @Override
    public void onOpen(WebSocket connect, ClientHandshake handshake) {
        clients.add(connect);
        System.out.println("Connected to " + connect.getRemoteSocketAddress());
    }
    @Override
    public void onClose(WebSocket connect, int code, String reason, boolean remote) {
        clients.remove(connect);
        System.out.println("Disconnected from " + connect.getRemoteSocketAddress());
    }

    @Override
    public void onMessage(WebSocket connect, String message) {
        System.out.println("Message from " + connect.getRemoteSocketAddress() + ": " + message);
    }

    @Override
    public void onError(WebSocket connect, Exception ex) {
        System.out.println("Error from " + connect.getRemoteSocketAddress() + ": " + ex);
    }

    @Override
    public void onStart() {
        System.out.println("Server started on " + getAddress());
        setConnectionLostTimeout(0);
        setConnectionLostTimeout(500);
    }

    public void broadcast(String message) {
        synchronized (clients) {
            for (WebSocket client : clients) {
                client.send(message);
            }
        }
    }
}
