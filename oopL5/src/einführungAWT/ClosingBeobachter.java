package einführungAWT;

import java.awt.event.*;

public class ClosingBeobachter extends WindowAdapter {
	@Override
	public void windowClosing(WindowEvent e) {
		System.exit(0);
	}
}
