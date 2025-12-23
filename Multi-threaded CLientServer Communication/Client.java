import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String args[]) throws IOException {
        Socket socket = new Socket("localhost", 9090);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        // Send message
        Scanner read = new Scanner(System.in);
        String input = "";
        String check = "";

        do {
            System.out.println("Type command");
            input = read.nextLine();
            check = input.toLowerCase().trim();
            out.println(input);
            
        } while (!check.equals("quit"));

        // Receive response
        String response = in.readLine();
        System.out.println("Server says: " + response);

        // Close the socket
        socket.close();
        read.close();
    }
}