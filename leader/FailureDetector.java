package leader;

import java.io.*;
import java.net.*;
import java.util.*;

public class FailureDetector implements Runnable {

    private static final long TIMEOUT_MS = 3000;        // 3 seconds
    private static final long HEARTBEAT_INTERVAL = 1000; // 1 second

    private final List<Integer> followers;
    private final int selfPort;   // NEW: port of this node

    private final Map<Integer, Long> lastSeen = new HashMap<>();
    private final Set<Integer> failedNodes = new HashSet<>();

    public FailureDetector(List<Integer> followers, int selfPort) {
        this.followers = followers;
        this.selfPort = selfPort;
    }

    @Override
    public void run() {
        System.out.println("[LEADER] FailureDetector started");

        while (true) {
            for (int port : followers) {
                sendHeartbeat(port);
            }

            detectFailures();
            sleep();
        }
    }

    private void sendHeartbeat(int port) {
        try (
            Socket socket = new Socket("localhost", port);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()))
        ) {
            out.println("PING");
            String response = in.readLine();

            if ("PONG".equals(response)) {
                lastSeen.put(port, System.currentTimeMillis());

                if (failedNodes.contains(port)) {
                    failedNodes.remove(port);
                    System.out.println(
                        "[FAILURE-DETECTOR] Node " + port + " RECOVERED"
                    );
                }
            }

        } catch (Exception e) {
            // unreachable node – handled in detectFailures()
        }
    }

    private void detectFailures() {
        long now = System.currentTimeMillis();

        for (int port : followers) {
            long last = lastSeen.getOrDefault(port, 0L);

            if (now - last > TIMEOUT_MS && !failedNodes.contains(port)) {
                failedNodes.add(port);
                System.out.println(
                    "[FAILURE-DETECTOR] Node " + port + " FAILED"
                );

                // 🔥 PHASE 4: LEADER FAILURE DETECTION
                if (port == 5000) {
                    System.out.println(
                        "[ELECTION] Leader failed. Starting election..."
                    );

                    ElectionManager.startElection(followers, selfPort);
                }
            }
        }
    }

    private void sleep() {
        try {
            Thread.sleep(HEARTBEAT_INTERVAL);
        } catch (InterruptedException ignored) {}
    }
}
