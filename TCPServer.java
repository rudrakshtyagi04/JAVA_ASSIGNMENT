import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

class TCPServer {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server started... Waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter pw = new PrintWriter(s.getOutputStream(), true);

        String msg = br.readLine();
        System.out.println("Client says: " + msg);

        String reply = msg.toUpperCase(); 
        pw.println("Server reply: " + reply);

        s.close();
        ss.close();
    }
}
