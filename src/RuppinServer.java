import java.net.*;

public class RuppinServer {

    public static void main(String[] args) {

        Options option = Options.RUPPIN_REGISTRATION;

        try (ServerSocket serverSocket = new ServerSocket(4445)) {
            System.out.println("Ruppin Server on port 4445");

            while (true) {
                Socket socket = serverSocket.accept();
                new RuppinHandler(socket).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
