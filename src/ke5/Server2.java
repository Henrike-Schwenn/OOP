


/**
 * @author C. Frese Mentoriat 1618 KE 6
 * Beispiel zur Kommunikation von Threads per interrupt().
 */
public class Server2 extends Thread {
	public void run() {
		System.out.println("Any jobs?...  ");
		while (!isInterrupted())// solange Interruptflag nicht gesetzt
		// funzt genauso mit (!(this.isInterrupted()))
		{
			System.out.println("Server2 is working...");
			try {
				Thread.sleep(500);// Falls hier unterbrochen (höchstwahrscheinlich),
				// wird das interne Interruptflag gesetzt (true) und der Thread 
				// bewirbt sich um den Prozessor. Hat er ihn, wird eine 
				// InterruptedException ausgelöst, die das InterruptFlag leider wieder zurücksetzt!
				// → isInterrupted()-Abfrage meint dann es gäbe keine Unterbrechung...
			} catch (InterruptedException e) {
				interrupt();// Deswegen erneutes Setzen des Flags in der catch-Klausel notwendig!								
				System.out.println("Server2 interrupted while sleeping...");
			}
		}
		System.out.println("Server2 finished working...");
	}
}
