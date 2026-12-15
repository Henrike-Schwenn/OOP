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
	
	public void paintComponent() {
		timer.paint(getGraphics());
	}
}
