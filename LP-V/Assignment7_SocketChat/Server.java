import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5000);
            System.out.println("Server started...");

            Socket socket = server.accept();
            System.out.println("Client connected");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

            String msg;
            while (true) {
                if ((msg = in.readLine()) != null) {
                    System.out.println("Client: " + msg);
                }

                if (userInput.ready()) {
                    String reply = userInput.readLine();
                    out.println(reply);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
