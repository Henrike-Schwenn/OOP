package henrike52;

import java.awt.*;
import javax.swing.*;

public class EggTimerCanvas extends Canvas {
	@Override
	public void paint(Graphics g) {
		super.paint(g);
		g.setColor(Color.ORANGE);
		g.fillArc(100,100, 300, 300, 90, 360);
	}
}
