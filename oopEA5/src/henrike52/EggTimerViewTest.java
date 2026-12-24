package henrike52;
import java.awt.*;
import javax.swing.*;

public class EggTimerViewTest {

	public static void main(String[] args) {
		EggTimerModel model60 = new EggTimerModel(60);
		EggTimerView view60 = new EggTimerView(model60);
		
		SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
            	JFrame kurzzeitwecker = new JFrame("Kurzzeitwecker");
            	kurzzeitwecker.setSize(view60.dimension);
            	kurzzeitwecker.setVisible(true);
            	kurzzeitwecker.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            	kurzzeitwecker.add(view60);
            	view60.paintComponent();
            	
            }
		});
	}
}
