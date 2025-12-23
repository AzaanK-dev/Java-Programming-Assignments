import java.io.*;
import java.net.*;
import java.io.File;
import java.awt.Desktop;

public class FileServer {
    public static void main(String args[]) throws IOException {
        ServerSocket serverSocket = new ServerSocket(9090);
        System.out.println("Server is running and waiting for client connection...");
        Socket clientSocket = serverSocket.accept();
        System.out.println("Client connected!");
        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true); // auto flush

        String message = "";
        File currDir = new File(".");
        File[] fileNames = currDir.listFiles();
        Desktop desktop = Desktop.getDesktop();
        do {
            message = in.readLine();
            if (message == null) break;
            System.out.println("Client says: " + message);
            if (message.equalsIgnoreCase("files")) {
                out.println("Files in current directory:");
                for (File file : fileNames) {
                    if (file.isFile()) {
                        out.println(file.getName());
                    }
                }
                out.println("END"); // indicate end of list
            }
            else if (message.toLowerCase().trim().startsWith("get")) {
                String reqFile = message.replace("get", "").trim();
                boolean found = false;

                for (File file : fileNames) {
                    if (file.getName().equals(reqFile)) {
                        desktop.open(file);
                        found = true;
                        out.println("File opened successfully: " + file.getName());
                        break;
                    }
                }
                if (!found) {
                    out.println("File not found!");
                }
            }

        } while (!message.equalsIgnoreCase("quit"));
        out.println("Connection closed.");
        clientSocket.close();
        serverSocket.close();
    }
}
