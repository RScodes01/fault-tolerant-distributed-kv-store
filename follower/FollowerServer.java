package follower;

import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class FollowerServer {

    public static ConcurrentHashMap<String, String> store =
            new ConcurrentHashMap<>();

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(args[0]);
        ServerSocket serverSocket = new ServerSocket(port);

        System.out.println("Follower started on port " + port);

        while (true) {
            Socket socket = serverSocket.accept();
            new Thread(new FollowerHandler(socket)).start();
        }
    }
}
