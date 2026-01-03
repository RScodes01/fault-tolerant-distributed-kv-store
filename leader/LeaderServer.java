package leader;

import java.net.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class LeaderServer {

    private static final int PORT = 5000;
    public static ConcurrentHashMap<String, ValueObject> store =
            new ConcurrentHashMap<>();

    public static void main(String[] args) throws IOException {

        // 🔹 START FAILURE DETECTOR
        List<Integer> followers = Arrays.asList(5000, 6001, 6002);
        new Thread(new FailureDetector(followers, 5000)).start();


        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("Leader started on port " + PORT);

        while (true) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("New client connected");
            new Thread(new ClientHandler(clientSocket)).start();
        }
    }
}
