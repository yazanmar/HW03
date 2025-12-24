import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
public class ClientHandler extends Thread {
	 private Socket clientSocket;

	    public ClientHandler(Socket socket) {
	        this.clientSocket = socket;
	    }

	    @Override
	    public void run() {
	        try (
	            BufferedReader in = new BufferedReader(
	                new InputStreamReader(clientSocket.getInputStream())
	            );
	            PrintWriter out = new PrintWriter(
	                clientSocket.getOutputStream(), true
	            );
	        ) {
	            KnockKnockProtocol kkp = new KnockKnockProtocol();

	            String outputLine = kkp.processInput(null);
	            out.println(outputLine);

	            String inputLine;
	            while ((inputLine = in.readLine()) != null) {
	                outputLine = kkp.processInput(inputLine);
	                out.println(outputLine);

	                if (outputLine.equals("Bye."))
	                    break;
	            }

	            clientSocket.close();

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
}

