public class Server1 extends Thread {
	public void run() {
		System.out.println("Any jobs?...  ");
		while (!isInterrupted())// solange Interruptflag nicht gesetzt
		// funzt genauso mit (!(this.isInterrupted()))
		{
			System.out.println("Server1 is working...");
		}
		System.out.println("Server1 finished working...");
	}
}
