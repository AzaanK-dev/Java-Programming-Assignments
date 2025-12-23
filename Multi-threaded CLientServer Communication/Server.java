import java.io.*;
import java.net.*;

public class Server {
    public static void main(String args[]) throws Exception {
        ServerSocket serverSocket = new ServerSocket(9090);
        System.out.println("Server is running and waiting for client connection...");
        // Accepting connection
        boolean run = true;
        while (run) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected!");
            ClientManager client = new ClientManager(clientSocket);
            new Thread(client).start();
        }
        serverSocket.close();
    }
}

class ClientManager implements Runnable {
    Socket clientSocket;
    BufferedReader in;
    PrintWriter out;

    public ClientManager(Socket socket) throws Exception {
        clientSocket = socket;
        in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        out = new PrintWriter(clientSocket.getOutputStream(), true);
    }

    @Override
    public void run() {
        try {
            String message = "";
            do {
                message = in.readLine();
                System.out.println("Client says: " + message);
            } while (!message.equalsIgnoreCase("quit"));

            in.close();
            out.close();
            clientSocket.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}