//package server; 

import java.io.BufferedReader; 
import java.io.IOException; 
import java.io.InputStreamReader; 
import java.io.PrintStream; 
import java.net.ServerSocket; 
import java.net.Socket; 

public class StringServer { 
    private final ServerSocket server; 
	String s = new String("xyz"); 
	String s1 = new String("xyz");
	
    public StringServer(int port) throws IOException { 
        server = new ServerSocket(port); 
    } 

    private void verbinde() { 

        while (true) { 
            Socket socket = null; 
            try { 
                socket = server.accept(); 
                reinRaus(socket); 
            } 

            catch (IOException e) { 
                e.printStackTrace(); 
            } finally { 
                if (socket != null) 
                    try { 
                        socket.close(); 
                    } catch (IOException e) { 
                        e.printStackTrace(); 
                    } 
            } 
        } 
    } 

    private void reinRaus(Socket socket) throws IOException { 
        BufferedReader rein = new BufferedReader(new InputStreamReader(socket.getInputStream())); 
        PrintStream raus = new PrintStream(socket.getOutputStream()); 

		Integer i;
        i=0;
        while(rein.ready()) { 
            s = rein.readLine(); 
			System.out.println("Server received:");
			System.out.println(s);
			//s.replaceAll("ll","rr");
			//s1=s+"27";
			//s = s +" " + String.valueOf(i); 
            //System.out.println(s1);
			raus.println(s); 
			i++;
        } 
    } 

    public static void main(String[] args) throws IOException { 
        StringServer server = new StringServer(3147); 
        server.verbinde(); 
    } 
} 