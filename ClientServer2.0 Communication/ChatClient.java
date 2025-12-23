import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {
    public static void main(String args[]) throws IOException {
        Socket socket = new Socket("localhost", 9090);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true); // auto flush
        Scanner read = new Scanner(System.in);
        String input = "", response = "";
        do {
            System.out.print("Client says: ");
            input = read.nextLine();
            out.println(input);
            if (input.equalsIgnoreCase("quit")) break;
            response = in.readLine();
            System.out.println("Server reply: " + response);

        } while (!input.equalsIgnoreCase("quit"));
        System.out.println("Chat ended.");
        socket.close();
        read.close();
    }
}