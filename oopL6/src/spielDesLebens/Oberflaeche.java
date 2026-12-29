package spielDesLebens;
import java.awt.*;

class Oberflaeche extends BaseFrame {
	Welt dieWelt;
	Panel p;
	
	Oberflaeche(Welt dieWelt) {
		this.dieWelt = dieWelt;
		p = new Panel();
		p.setLayout(new GridLayout(dieWelt.MXG, dieWelt.MXG));
		for (int lPos = 0; lPos < dieWelt.MXG; lPos++) {
			for (int b = 0; b < dieWelt.MXG; b++) {
				p.add(new WesenButton(dieWelt, lPos, b));
			}
		}
		add(p);
		setVisible(true);
	}
	
	void aktualisieren(int lPos, int bPos) {
		WesenButton wesenButton = (WesenButton) p.getComponent(lPos * dieWelt.MXG + bPos);
		wesenButton.aktualisieren();
		repaint();
	}
}
