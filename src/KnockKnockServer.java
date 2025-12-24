import java.net.*;

public class KnockKnockServer {

    public static void main(String[] args) {

        Options option = Options.KNOCK_KNOCK;

        try (ServerSocket serverSocket = new ServerSocket(4444)) {
            System.out.println("KnockKnock Server on port 4444");

            while (true) {
                Socket socket = serverSocket.accept();
                new ClientHandler(socket).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
