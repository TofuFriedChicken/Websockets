


import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Remotes interface implemented by the HelloServer.
 */

public interface Hello extends Remote
{
	/**
	 * @return a String
	 * @throws RemoteException in case the connection breaks at some point.
	 */
	String sayHello() throws RemoteException;
}
