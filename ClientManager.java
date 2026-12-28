package exe3KnockKnock;

import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ClientManager {
	private List<Client> clientState = new ArrayList<>();

	public synchronized boolean isTaken(String username) {
		for (Client client : clientState) {
			if (client.getUserName().equals(username))
				return true;
		}
		return false;
	}

	public synchronized boolean addClient(Client c) {
		if (clientState.contains(c))
			return false;
		clientState.add(c);
		if (clientState.size() % 3 == 0)
			saveBackup();
		return true;
	}

	private void saveBackup() {
		String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
		String fileName = "backup_" + date + "_" + clientState.size() + "clients.csv";
		try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
			writer.println("username,password,status,years");
			for (Client c : clientState) {
				writer.println(c.getUserName() + "," + c.getPassword() + "," + c.getStatus() + "," + c.getYears());
			}
			System.out.println("Backup saved: " + fileName);
		} catch (IOException e) {
			System.err.println("Could not save backup: " + e.getMessage());
		}
	}

	public synchronized Client logInClient(String username, String password) {
		for (Client client : clientState) {
			if (client.getUserName().equals(username) && client.getPassword().equals(password))
				return client;
		}
		return null;
	}

	public synchronized boolean changeUserName(Client c, String username) {
		if (isTaken(username))
			return false;
		c.setUserName(username);
		return true;
	}

	public synchronized void changePass(Client c, String password) {
		c.setPassword(password);
	}

	public synchronized void changeYears(Client c, int years) {
		c.setYears(years);
	}
}