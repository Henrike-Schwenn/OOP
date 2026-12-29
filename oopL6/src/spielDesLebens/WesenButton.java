package spielDesLebens;

import java.awt.*;
import java.awt.event.*;

class WesenButton extends Button implements ActionListener {
	private Welt welt;
	private int lPos;
	private int bPos;
	
	WesenButton(Welt welt, int lPos, int bPos) {
		this.welt = welt;
		this.lPos = lPos;
		this.bPos = bPos;
		setBackground(Color.blue);
		addActionListener(this);
	}
	
	public void aktualisieren() {
		Wesen wesen = welt.getWesen(lPos, bPos);
		if (wesen instanceof Lebewesen) {
			setBackground(Color.yellow);
		} else {
			setBackground(Color.blue);
		}
		System.out.println(wesen);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		welt.getWesen(lPos, bPos).interrupt();
	}
	
}
