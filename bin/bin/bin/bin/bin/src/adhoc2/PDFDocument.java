package adhoc2;

public class PDFDocument implements Printable{
	
	private String content;
	
	public PDFDocument(String content) {
		this.content = content;
	}
	
	public String getContent() {
		System.out.print(content);
		return content;
	}
}
