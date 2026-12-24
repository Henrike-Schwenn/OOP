

/**
 * @author C. Frese Mentoriat 1618 KE 6
 * Beispiel zur Kommunikation von Threads per interrupt().
 */
public class ServerTest {
	public static void main(String[] args)  {
		Server2 s = new Server2();
		s.start();
		try {
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			System.out.println("Unterbrechung beim Schlafen...");
		}// Unterbrechungswunsch
		s.interrupt();// setzt Interruptflag von false auf true
	}
}
