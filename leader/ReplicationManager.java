package leader;

import java.io.*;
import java.net.*;
import java.util.*;

public class ReplicationManager {

    private static List<Integer> followers =
            Arrays.asList(6001, 6002);

    public static boolean replicate(String key, ValueObject vo) {
        int ackCount = 1; // leader itself
        int majority = (followers.size() + 1) / 2 + 1;

        for (int port : followers) {
            try (
                Socket socket = new Socket("localhost", port);
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()))
            ) {
                out.println("REPL_PUT " + key + " " + vo.value + " " + vo.version);
                String response = in.readLine();
                if ("ACK".equals(response)) {
                    ackCount++;
                }
            } catch (Exception e) {
                System.out.println("[LEADER] Follower " + port + " unreachable");
            }
        }
        return ackCount >= majority;
    }
}
