public class Counter extends Thread {

	static int count = 1;

	@Override
	public void run() {
		System.out.println("Beginne zu zählen...");
		while (count < 100) {
			System.out.println(count++ + " Erbsen");
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				System.out.println("Unterbrechung beim Pausieren...");
			}
		}
	}

}
