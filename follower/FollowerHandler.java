package follower;

import java.io.*;
import java.net.*;

public class FollowerHandler implements Runnable {

    private Socket socket;

    public FollowerHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            String request = in.readLine();
            if (request == null) return;

            String[] parts = request.split("\\s+");

            // Heartbeat
            if (parts[0].equals("PING")) {
                out.println("PONG");
                return;
            }

            // Leader announcement
            if (parts[0].equals("LEADER")) {
                int leaderPort = Integer.parseInt(parts[1]);
                NodeState.leaderPort = leaderPort;
                NodeState.isLeader = false;

                System.out.println("[FOLLOWER] New leader elected: " + leaderPort);
                return;
            }

            // Replication
            if (parts[0].equals("REPL_PUT")) {
                String key = parts[1];
                String value = parts[2];

                FollowerServer.store.put(key, value);
                System.out.println("[FOLLOWER] Stored key=" + key);
                out.println("ACK");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
