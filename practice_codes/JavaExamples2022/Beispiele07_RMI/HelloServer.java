


import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.UnknownHostException;
import java.rmi.ConnectException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

/**
 * This server just creates a String and give it back. It registers itself to
 * the rmiregistry when started from the console (main(String[]) method)
 * 
 */

public class HelloServer extends UnicastRemoteObject implements Hello {
	/** This helps into deciding if we are really referring to the same class. */
	private static final long serialVersionUID = -5752480485835372330L;

	/**
	 * This constructor is required as the default one does not throw any
	 * Exception at all.
	 * 
	 * @throws RemoteException
	 *             If connection breaks
	 */
	public HelloServer() throws RemoteException {
	}

	/**
	 * The inheritDoc tag tells the javaDoc program (used for documentation
	 * generation) that it should write right there the information of the
	 * implemented class (i.e. the one in the Hello.sayHello() interface)
	 * {@inheritDoc}
	 */
	public String sayHello() {
		System.out.println("Hello-Server called");
		return "Hallo World!";
	}

	/**
	 * @param args
	 *            args[0] port where the rmiregistry runs or where it should be
	 *            created if it wasn't running.
	 */
	public static void main(String args[]) {
		int port = -1;
		if (args.length > 0 && args[0].length() > 0) {
			try {
				port = Integer.parseInt(args[0]);
			} catch (NumberFormatException e) {
				//don't care now
			}
		}
		
		if (port < 0) {
			System.err.println("Invalid or no port provided.");
			System.exit(-1);
		}
		
		String url = "rmi://localhost:" + port + "/Hello-Server";
		
		try {
			// Create the server object
			HelloServer obj = new HelloServer();
			
			//create the registry directly here
			Registry reg = 	LocateRegistry.getRegistry(port);
			try {
				//check if the rmi registry really exists 
				reg.list();
				
				//if here we have one
				System.out.println("Attaching to existing rmi Registry.");
				
			}catch (ConnectException e) {
				//no registry found, start a new one
				LocateRegistry.createRegistry(port);
				System.out.println("Creating new rmi Registry.");
			}

			
			// Bind the object's in the registry.
			Naming.rebind(url, obj);

			System.out.println("Hello-Server registered: "
					+ (InetAddress.getLocalHost()).toString() + ":"
					+ port);

		} catch (RemoteException e) {
			System.err.println("Connection failed: " + e.getMessage());
			e.printStackTrace();
		} catch (UnknownHostException e) {
			System.err.println("Cannot retrive Local Host address: " + e.getMessage());
			e.printStackTrace();
		} catch (MalformedURLException e) {
			System.err.println("Malformed url: " + url);
			e.printStackTrace();
		}

		// when this program ends, the created object remain on the rmiregistry.
	}
}
