package client;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class KVClient {

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);
        System.out.println("Connected to KV Store");

        while (true) {
            String cmd = sc.nextLine();
            out.println(cmd);
            System.out.println(in.readLine());
        }
    }
}
