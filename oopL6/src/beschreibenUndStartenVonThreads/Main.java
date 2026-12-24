package beschreibenUndStartenVonThreads;

public class Main {

	public static void main(String[] args) {
		Thread myThread = new MyThread();
		myThread.start();
		Runnable target = new Berechnung("Wenjie", "Ye", 50, 5);
		Thread myThread2 = new Thread(target);
		myThread2.start();

	}

}
