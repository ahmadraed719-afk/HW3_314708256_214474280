package exe3KnockKnock;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {
	private Socket clientSocket;
	private int port;
	private ClientManager manager;

	public ClientHandler(Socket clientSocket, int port, ClientManager manager) {
		this.clientSocket = clientSocket;
		this.port = port;
		this.manager = manager;
	}

	@Override
	public void run() {
		log("connected");
		// closes everything automatically at the end, even after an error
		try (Socket socket = clientSocket;
				PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
				BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
			if (port == 4445)
				runRegistration(in, out);
			else
				runKnockKnock(in, out);
		} catch (IOException e) {
			System.err.println("Client connection error.");
		}
		log("disconnected");
	}

	private void runKnockKnock(BufferedReader in, PrintWriter out) throws IOException {
		KnockKnockProtocol kkp = new KnockKnockProtocol();
		send(out, kkp.processInput(null));
		String inputLine;
		while ((inputLine = in.readLine()) != null) {
			log("Client: " + inputLine);
			if (inputLine.equals("q"))
				break;
			send(out, kkp.processInput(inputLine));
		}
	}

	private void runRegistration(BufferedReader in, PrintWriter out) throws IOException {
		RuppinRegistrationProtocol protocol = new RuppinRegistrationProtocol(manager);
		send(out, protocol.processInput(null));
		String inputLine;
		while (!protocol.isFinished() && (inputLine = in.readLine()) != null) {
			log("Client: " + inputLine);
			send(out, protocol.processInput(inputLine));
		}
	}

	private void send(PrintWriter out, String line) {
		log("Server: " + line);
		out.println(line);
	}

	// prints the conversation on the server side, with the client's own port to tell clients apart
	private void log(String text) {
		System.out.println("[" + port + " / client " + clientSocket.getPort() + "] " + text);
	}
}
