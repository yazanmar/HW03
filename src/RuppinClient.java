import java.io.*;
import java.net.*;

public class RuppinClient {

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("127.0.0.1", 4445);
       
       BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);
        BufferedReader stdIn = new BufferedReader(
                new InputStreamReader(System.in));

        String fromServer;
        while ((fromServer = in.readLine()) != null) {
            System.out.println("Server: " + fromServer);
            if (fromServer.equals("Bye.")) break;
            out.println(stdIn.readLine());
        }

        socket.close();
    }
}
