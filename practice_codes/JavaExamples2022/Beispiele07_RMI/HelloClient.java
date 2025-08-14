

import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

/**
 * This class just calls the rmiregistry to get a specific object (in this case
 * of type implementing the Hello interface)
 * 
 */

public class HelloClient {

	/**
	 * @param args
	 *            args[0] server address (e.g. localhost)
	 *            args[1] server port number (e.g. 3434)
	 */
	public static void main(String args[]) throws Exception {
		String serverAddress = null;
		int serverPort = -1;

		if (args.length == 2) {
			try {
				serverAddress = args[0];
				serverPort = Integer.parseInt(args[1]);
			} catch (NumberFormatException e) {
				// don't care now
			}
		}

		if (serverPort < 0) {
			System.err
					.println("Use: java -cp . HelloClient <serverAddress> <serverPort>");
			System.exit(-1);
		}

		String message;
		Hello obj;
		String url = "rmi://" + serverAddress + ":" + serverPort
				+ "/Hello-Server";
		try {

			// Get the object reference from the registry
			obj = (Hello) Naming.lookup(url);

			// call the remote object
			message = obj.sayHello();

			// lets see what we got
			System.out.println(message);

		} catch (RemoteException e) {
			System.out.println("Connection failed: " + e.getMessage());
			e.printStackTrace();
		} catch (NotBoundException e) {
			System.out.println("No such object bound: " + url);
			e.printStackTrace();
		}
	}
}
