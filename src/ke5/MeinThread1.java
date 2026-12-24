public class MeinThread1 extends Thread{
	public void run(){
		System.out.println(" BlaBla...... ");
	}
	
	public static void main(String[] args) throws InterruptedException {
		MeinThread1 t = new MeinThread1();	
		t.start();		
		t.run();
	}
}
