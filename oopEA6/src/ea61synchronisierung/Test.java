package ea61synchronisierung;

public class Test {

	public static void main(String[] args) throws InterruptedException {
		try {
			MutableString blob = new MutableString("blob");
			String blobtest = blob.toString();
			for (int i = 0; i <= 5; i++) {
				System.out.println(blobtest);
				System.out.println(blob.length());
				blob.append("blob");
				blobtest = blob.toString();
			}
			Thread a = new MutableStringThread(blob, "A");
			Thread b = new MutableStringThread(blob, "B");
			Thread c = new MutableStringThread(blob, "C");
			a.start();
			Thread.sleep(2000);
			b.start();
			c.start();
			a.join();
			b.join();
			c.join();
		} catch (InterruptedException ie) {
			System.out.println("Seht! Eine Inkonsistenz wurde beschworen!");
		}
	}
}
