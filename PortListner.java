package exe3KnockKnock;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class PortListner implements Runnable {
	private int portNumber;
	private ClientManager cManager;
	
	
	public PortListner(int portNumber, ClientManager cManager) {
		super();
		this.portNumber = portNumber;
		this.cManager = cManager;
	}

	@Override
	public void run() {
	      ServerSocket serverSocket = null;
	        try 
		{
	            serverSocket = new ServerSocket(this.portNumber);
	        } 
		catch (IOException e) 
		{
	            System.err.println("Could not listen on port: "+this.portNumber);
	            System.exit(1);
	        }
	        
		

	while(true)
		{
	        Socket clientSocket = null;
	        try {
	            clientSocket = serverSocket.accept();
	        } catch (IOException e) {
	            System.err.println("Accept failed.");
	            System.exit(1);
	        }
	        ClientHandler handler=new ClientHandler(clientSocket,this.portNumber,this.cManager);
	        Thread thread=new Thread(handler);
	        thread.start();
		}   
		
	}
	
}
