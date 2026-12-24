package henrike52;
import java.awt.*;
import javax.swing.*;

public class EggTimerView extends JPanel {
	private static final long serialVersionUID = 1L;
	Dimension dimension = new Dimension(320, 320);
	Graphics g = this.getGraphics();
		
	public EggTimerView(EggTimerModel model){
		this.setPreferredSize(dimension);
		this.setBackground(Color.BLACK);
		this.paintComponent(g);
	}
	
	protected void paintComponent(Graphics g) {
		Graphics2D g2D = (Graphics2D) g;
		g2D.fillArc(300, 300, 300, 300, -90, 270);
	}
		


}
