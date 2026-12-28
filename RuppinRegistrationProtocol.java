package exe3KnockKnock;

public class RuppinRegistrationProtocol {
	private static final int WAITING = 0;
	private static final int ASK_REGISTER = 1;
	
	private static final int ASK_USERNAME = 2;
	private static final int ASK_PASSWORD = 3;
	private static final int ASK_STATUS = 4;
	private static final int ASK_YEARS = 5;
	
	private static final int LOGIN_USERNAME = 6;
	private static final int LOGIN_PASSWORD = 7;
	private static final int ASK_UPDATE = 8;
	private static final int ASK_CHANGE_NAME = 9;
	private static final int NEW_NAME = 10;
	private static final int ASK_CHANGE_PASSWORD = 11;
	private static final int NEW_PASSWORD = 12;
	private static final int ASK_CHANGE_YEARS = 13;
	private static final int NEW_YEARS = 14;
	private static final int FINISHED = 15;

	private static final String NAME_TAKEN = "Name not OK. Username exists. Choose a different name:";
	private static final String WEAK_PASSWORD = "Password not OK. Use at least 9 characters, with an uppercase letter, a lowercase letter and a digit. Try again:";
	private static final String CHANGE_PASSWORD_QUESTION = "Do you want to change your password? (yes/no)";
	private static final String CHANGE_YEARS_QUESTION = "Do you want to update your years of study? (yes/no)";
	private static final String UPDATE_DONE = "Thanks. Your information has been updated.";

	private int state = WAITING;
	private ClientManager manager;
	private String userName;
	private String password;
	private String status;
	private Client client; // the logged-in user

	public RuppinRegistrationProtocol(ClientManager manager) {
		this.manager = manager;
	}

	public boolean isFinished() {
		return state == FINISHED;
	}

	public String processInput(String input) {
		switch (state) {
		case WAITING:
			state = ASK_REGISTER;
			return "Do you want to register? (yes/no)";

		case ASK_REGISTER:
			if (input.equals("yes")) {
				state = ASK_USERNAME;
				return "Enter a username:";
			}
			state = LOGIN_USERNAME;
			return "Username:";

		// ----- new user -----
		case ASK_USERNAME:
			if (manager.isTaken(input))
				return NAME_TAKEN;
			userName = input;
			state = ASK_PASSWORD;
			return "Checking name... OK. Enter a strong password:";

		case ASK_PASSWORD:
			if (!isStrong(input))
				return WEAK_PASSWORD;
			password = input;
			state = ASK_STATUS;
			return "Password accepted. What is your academic status? (student/teacher/other)";

		case ASK_STATUS:
			status = input;
			state = ASK_YEARS;
			return "How many years have you been at Ruppin?";

		case ASK_YEARS:
			Client newClient = new Client(userName, password, status, Integer.parseInt(input));
			if (manager.addClient(newClient)) {
				state = FINISHED;
				return "Registration complete.";
			}
			// someone else took the name during the conversation
			state = ASK_USERNAME;
			return NAME_TAKEN;

		// ----- existing user -----
		case LOGIN_USERNAME:
			userName = input;
			state = LOGIN_PASSWORD;
			return "Password:";

		case LOGIN_PASSWORD:
			client = manager.logInClient(userName, input);
			if (client == null) {
				state = LOGIN_USERNAME;
				return "Wrong username or password. Username:";
			}
			state = ASK_UPDATE;
			return "Welcome back, " + client.getUserName() + ". Last time you defined yourself as "
					+ client.getStatus() + " for " + client.getYears()
					+ " years. Do you want to update your information? (yes/no)";

		case ASK_UPDATE:
			if (input.equals("yes")) {
				state = ASK_CHANGE_NAME;
				return "Do you want to change your username? (yes/no)";
			}
			state = FINISHED;
			return "Goodbye.";

		case ASK_CHANGE_NAME:
			if (input.equals("yes")) {
				state = NEW_NAME;
				return "Enter new username:";
			}
			state = ASK_CHANGE_PASSWORD;
			return CHANGE_PASSWORD_QUESTION;

		case NEW_NAME:
			if (!manager.changeUserName(client, input))
				return NAME_TAKEN;
			state = ASK_CHANGE_PASSWORD;
			return "Username updated successfully. " + CHANGE_PASSWORD_QUESTION;

		case ASK_CHANGE_PASSWORD:
			if (input.equals("yes")) {
				state = NEW_PASSWORD;
				return "Enter new password:";
			}
			state = ASK_CHANGE_YEARS;
			return CHANGE_YEARS_QUESTION;

		case NEW_PASSWORD:
			if (!isStrong(input))
				return WEAK_PASSWORD;
			manager.changePass(client, input);
			state = ASK_CHANGE_YEARS;
			return "Password updated successfully. " + CHANGE_YEARS_QUESTION;

		case ASK_CHANGE_YEARS:
			if (input.equals("yes")) {
				state = NEW_YEARS;
				return "Enter number of years:";
			}
			state = FINISHED;
			return UPDATE_DONE;

		case NEW_YEARS:
			manager.changeYears(client, Integer.parseInt(input));
			state = FINISHED;
			return "Years of study updated successfully. " + UPDATE_DONE;

		default:
			return "Goodbye.";
		}
	}

	private boolean isStrong(String pass) {
		if (pass.length() < 9)
			return false;
		boolean upper = false, lower = false, digit = false;
		for (char ch : pass.toCharArray()) {
			if (Character.isUpperCase(ch))
				upper = true;
			else if (Character.isLowerCase(ch))
				lower = true;
			else if (Character.isDigit(ch))
				digit = true;
		}
		return upper && lower && digit;
	}
}