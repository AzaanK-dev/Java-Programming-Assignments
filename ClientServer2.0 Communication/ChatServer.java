import java.io.*;
import java.net.*;
import java.util.Scanner;
public class ChatServer {
    public static void main(String args[]) throws IOException {
        ServerSocket serverSocket = new ServerSocket(9090);
        System.out.println("Server is running and waiting for client connection...");
        Socket clientSocket = serverSocket.accept();
        System.out.println("Client connected!");
        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true); // auto flush enabled
        Scanner read = new Scanner(System.in);

        String message = "", reply = "";
        do {
            message = in.readLine(); // read from client
            System.out.println("Client says: " + message);

            if (message == null || message.equalsIgnoreCase("quit")) break;

            System.out.print("Server reply: ");
            reply = read.nextLine();
            out.println(reply); // send reply to client

        } while (!message.equalsIgnoreCase("quit"));

        System.out.println("Chat ended.");
        clientSocket.close();
        serverSocket.close();
    }
}