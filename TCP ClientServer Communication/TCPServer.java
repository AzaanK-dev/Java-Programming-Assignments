import java.io.*;
import java.net.*;

class TCPServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(1000);
        System.out.print("Waiting for client connection ...");
        Socket s = ss.accept();
        System.out.println("Client connected");
        DataInputStream dis = new DataInputStream(s.getInputStream());
        DataOutputStream dos = new DataOutputStream(s.getOutputStream());

        String rcvdFromClient = dis.readUTF();
        String replyFromServer = "I have received your following message\n\t" + rcvdFromClient;

        System.out.println("Client Said: " + rcvdFromClient);

        dos.writeUTF(replyFromServer);
        dos.flush();

        dis.close();
        dos.close();
        s.close();
        ss.close();
    }
}
