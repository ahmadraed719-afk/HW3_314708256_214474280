package exe3KnockKnock;
import java.io.*;
import java.net.*;

public class KnockKnockClient {
	public static void main(String[] args) throws IOException {

		Socket kkSocket = null;
		PrintWriter out = null;
		BufferedReader in = null;
		int port=4444;
		BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("1 for knock knock");
		System.out.println("2 for registration");
		String choice=stdIn.readLine();
		if (choice.equals("2"))
			port = 4445;

		try {
			kkSocket = new Socket("127.0.0.1", port);
			out = new PrintWriter(kkSocket.getOutputStream(), true);
			in = new BufferedReader(new InputStreamReader(kkSocket.getInputStream()));
		} catch (UnknownHostException e) {
			System.err.println("Don't know about host: your host.");
			System.exit(1);
		} catch (IOException e) {
			System.err.println("Couldn't get I/O for the connection to: your host.");
			System.exit(1);
		}


		String fromServer;
		String fromUser;

		while ((fromServer = in.readLine()) != null) {
			System.out.println("Server: " + fromServer);
			if (fromServer.equals("Bye.") || fromServer.equals("Goodbye.")
					|| fromServer.endsWith("Registration complete.")
					|| fromServer.endsWith("Your information has been updated."))
				break;

			fromUser = stdIn.readLine();
			if (fromUser != null) {
				System.out.println("Client: " + fromUser);
				out.println(fromUser);
			}
		}

		out.close();
		in.close();
		stdIn.close();
		kkSocket.close();
	}
}
