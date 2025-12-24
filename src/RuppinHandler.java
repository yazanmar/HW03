import java.io.*;
import java.net.Socket;

public class RuppinHandler extends Thread {

    private Socket socket;

    public RuppinHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true)
        ) {
            RuppinRegistrationProtocol protocol =
                    new RuppinRegistrationProtocol();

            String input;
            String output;

            output = protocol.processInput(null);
            out.println(output);

            while ((input = in.readLine()) != null) {
                output = protocol.processInput(input);
                out.println(output);

                if ("Bye.".equals(output))
                    break;
            }

        } catch (IOException e) {
            System.out.println("Client Is Disconnected");
        }
    }
}
