package henrike52;
import java.awt.*;
import javax.swing.*;

public class EggTimerView extends JPanel {
	private static final long serialVersionUID = 1L;
	Dimension dimension = new Dimension(320, 320);
	EggTimerCanvas timer = new EggTimerCanvas();
		
	public EggTimerView(EggTimerModel model){
		this.setPreferredSize(dimension);
		this.setBackground(Color.BLACK);
		this.add(timer);
	}
	
<<<<<<< HEAD
	protected void paintComponent(Graphics g) {
		Graphics2D g2D = (Graphics2D) g;
		g2D.fillArc(300, 300, 300, 300, -90, 270);
=======
	public void paintComponent() {
		timer.paint(getGraphics());
>>>>>>> origin/main
	}
}
