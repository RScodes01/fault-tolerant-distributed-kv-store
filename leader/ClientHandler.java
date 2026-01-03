package leader;

import java.io.*;
import java.net.*;

public class ClientHandler implements Runnable {

    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            String request;
            while ((request = in.readLine()) != null) {
                long start = System.nanoTime();
                String response = handleRequest(request);
                long latency = (System.nanoTime() - start) / 1_000_000;
                out.println(response + " | latency=" + latency + "ms");
                System.out.println(
    "[SERVER] Client " + socket.getPort() + " -> " + request
);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String handleRequest(String request) {
        String[] parts = request.split(" ");

        if (parts[0].equals("PUT") && parts.length >= 3) {
    String key = parts[1];
    String value = parts[2];

    ValueObject vo = new ValueObject(value);
    LeaderServer.store.put(key, vo);

    System.out.println("[LEADER] Stored locally: " + key);

    boolean success = ReplicationManager.replicate(key, vo);

    if (success) {
        System.out.println("[LEADER] Majority ACK received");
        return "OK";
    } else {
        return "ERROR replication_failed";
    }
}


        if (parts[0].equals("GET") && parts.length == 2) {
            String key = parts[1];
            ValueObject vo = LeaderServer.store.get(key);
            if (vo == null) return "ERROR key_not_found";
            return "VALUE " + vo.value + " " + vo.version;
        }
        if (parts[0].equals("PUT") && parts.length >= 3) {
        String key = parts[1];
        String value = parts[2];

        ValueObject vo = new ValueObject(value);
        LeaderServer.store.put(key, vo);

        System.out.println("[SERVER] PUT processed for key=" + key);
        return "OK";
    }

    if (parts[0].equals("GET") && parts.length == 2) {
        String key = parts[1];
        ValueObject vo = LeaderServer.store.get(key);

        System.out.println("[SERVER] GET processed for key=" + key);

        if (vo == null) return "ERROR key_not_found";
        return "VALUE " + vo.value + " " + vo.version;
    }

    return "ERROR invalid_command";
}
}
