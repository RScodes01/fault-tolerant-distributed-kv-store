package leader;

import java.io.*;
import java.net.*;
import java.util.*;

public class ElectionManager {

    public static void startElection(List<Integer> nodes, int selfPort) {
        int newLeader = selfPort;

        for (int port : nodes) {
            if (port > newLeader) {
                newLeader = port;
            }
        }

        announceLeader(nodes, newLeader);
    }

    private static void announceLeader(List<Integer> nodes, int leaderPort) {
        for (int port : nodes) {
            try (
                Socket socket = new Socket("localhost", port);
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
            ) {
                out.println("LEADER " + leaderPort);
            } catch (Exception ignored) {}
        }

        System.out.println("[ELECTION] New Leader elected: " + leaderPort);
    }
}
