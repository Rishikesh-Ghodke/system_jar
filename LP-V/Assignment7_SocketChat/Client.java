import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

            String msg;
            while (true) {
                if (userInput.ready()) {
                    String send = userInput.readLine();
                    out.println(send);
                }

                if ((msg = in.readLine()) != null) {
                    System.out.println("Server: " + msg);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
