import java.io.BufferedReader; 
import java.io.IOException; 
import java.io.InputStream; 
import java.io.InputStreamReader; 
import java.io.OutputStream; 
import java.io.PrintStream; 
import java.net.Socket; 
import java.net.UnknownHostException; 

class StringClient { 

    public static void main(String[] args) { 
        Socket socket = null; 
        try { 
            socket = new Socket("localhost", 3147); 

            OutputStream raus = socket.getOutputStream(); 
            PrintStream ps = new PrintStream(raus, true); 
            ps.println("Hallo Welt!"); 
            ps.println("Hallo Otto!"); 

            InputStream rein = socket.getInputStream(); 
            //System.out.println("verfuegbare Bytes: " + rein.available()); 
            BufferedReader buff = new BufferedReader(new InputStreamReader(rein)); 
            System.out.println("Empfang..."); 
            while (buff.ready()) { 
                System.out.println(buff.readLine()); 
            } 

        } catch (UnknownHostException e) { 
            System.out.println("Unknown Host..."); 
            e.printStackTrace(); 
        } catch (IOException e) { 
            System.out.println("IOProbleme..."); 
            e.printStackTrace(); 
        } finally { 
            if (socket != null) 
                try { 
                    socket.close(); 
                    System.out.println("Socket geschlossen..."); 
                } catch (IOException e) { 
                    System.out.println("Socket nicht zu schliessen..."); 
                    e.printStackTrace(); 
                } 
        } 
    } 
} 
