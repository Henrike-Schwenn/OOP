

/**
 * @author C. Frese
 * Ausgabe hängt vom Scheduler ab, ist 
 * also je nach OS und JVM unterschiedlich.
 * Selbst auf demselben System kommen bei mehrfachen Ausführen unterschiedliche Ergebnisse zustande!!
 * Man könnte auch über Thread.sleep(...) den main-Thread pausieren lassen und so eine Überschneidung
 * verhindern. Alternativ Lock setzen.
 */
public class VierThreads implements Runnable{

	public static void main(String[] args) {
		VierThreads job = new VierThreads();// erzeuge Instanz von Runnable
		//erzeuge 4 Threads mit gleichem Runnable (gleichem Job)
		Thread thread1 = new Thread(job, "Thread_1"); 
		Thread thread2 = new Thread(job, "Thread_2"); 
		Thread thread3 = new Thread(job, "Thread_3"); 
		Thread thread4 = new Thread(job, "Thread_4");
		thread1.start();
		thread2.start();
		thread3.start();
		thread4.start();
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 225; i++) {			
			// Threads geben alle 2ms ihre Namen und den aktuellen Schleifenindex aus
			try {
				Thread.sleep(2);// Stellschraube um Effekte zu sehen (verkleinern)				
			} catch (InterruptedException e) {
				// warum kommt es nie zu folgender Ausgabe???	
				// weil das Unterbrechen durch den Scheduler kein interrupt()-Aufruf ist!!!
				System.out.println("Unterbrechung durch interrupt()-Aufruf! ");				
			}			
			String threadName = Thread.currentThread().getName();
			System.out.println("jetzt läuft der " + threadName
					+ " im Schleifendurchgang: " + i);
		}
	}
}

