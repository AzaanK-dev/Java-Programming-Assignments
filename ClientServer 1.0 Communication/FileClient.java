import java.io.*;
import java.net.*;
import java.util.Scanner;

public class FileClient {
    public static void main(String args[]) throws IOException {
        Socket socket = new Socket("localhost", 9090);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        Scanner read = new Scanner(System.in);
        String input = "", response = "";
        do {
            System.out.println("Type command (files / get <filename> / quit):");
            input = read.nextLine();
            out.println(input);
            if (input.equalsIgnoreCase("quit")) break;
            
            while ((response = in.readLine()) != null) {
                if (response.equals("END")) break;
                System.out.println(response);
            }

        } while (!input.equalsIgnoreCase("quit"));

        socket.close();
        read.close();
    }
}