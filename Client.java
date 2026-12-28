package exe3KnockKnock;

public class Client {
	private String userName;
	private String password;
	private String status;
	private int years;
	
	public Client(String userName, String password, String status, int years) {
		super();
		this.userName = userName;
		this.password = password;
		this.status = status;
		this.years = years;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getYears() {
		return years;
	}

	public void setYears(int years) {
		this.years = years;
	}
	
	
	@Override
	public boolean equals(Object obj) {
		if(obj==null) 
			return false;
		if(!(obj instanceof Client)) 
			return false;
		Client c=(Client)obj;
		return this.userName.equals(c.getUserName());
	}
	@Override
	public int hashCode() {
		return getUserName().hashCode();
	}
		
	

}
