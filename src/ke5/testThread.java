/**
 * @author C. Frese
 * soll demonstrieren, dass über run() kein neuer Thread gestartet wird.
 */
public class testThread extends Thread{
	
	public void run(){
		//System.out.println("testThread is working...");
		System.out.println(" who is working ? it's the Thread called: " + currentThread().getName());
	}
	
	public static void main(String[] args) throws InterruptedException {
		testThread test = new testThread();
		test.setName("testThread");
		test.start();
		Thread.sleep(1000);
		test.run();
	}
}
