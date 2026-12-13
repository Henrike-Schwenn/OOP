package Adhoc5u6;

public class Entry {
	Person element;
	int position;
	Entry next;
	Entry previous;
	public Entry(Person element, Entry next, Entry previous) {
		this.element = element;
		this.position = position;
		this.next = next;
		this.previous = previous;
	}
}
