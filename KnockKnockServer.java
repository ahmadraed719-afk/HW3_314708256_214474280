package exe3KnockKnock;
import java.net.*;
import java.io.*;

public class KnockKnockServer {
    public static void main(String[] args) throws IOException {
    	
    	ClientManager cManager=new ClientManager();
    	
        PortListner pListner1=new PortListner(4444, cManager);
        PortListner pListner2=new PortListner(4445, cManager);
        
        Thread thread1=new Thread(pListner1);
        Thread thread2=new Thread(pListner2);
        thread1.start();
        thread2.start();
        
    }
}
