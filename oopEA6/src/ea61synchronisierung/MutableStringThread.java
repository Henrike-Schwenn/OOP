package ea61synchronisierung;

public class MutableStringThread extends Thread {
	MutableString ms;
	String s;
	String t;
	
	public MutableStringThread(MutableString ms, String s) {
		this.ms = ms;
		this.s = s;
	}
	
	@Override
	public void run() {
		ms.append(s);
		t = ms.toString();
		System.out.println(t);
	}
}
