import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JTextField;

public class Java17{
	public static void main(String[] args) {
		JFrame frame = new JFrame("Java Swing Example");
		frame.setSize(400,300);
		frame.setLocationRelativeTo(null);

		JLabel label = new JLabel("Hello, World");
		frame.add(label,BorderLayout.NORTH);

		JTextField textField = new JTextField();
		frame.add(textField,BorderLayout.CENTER);

		JButton button = new JButton("Submit");
		frame.add(button,BorderLayout.SOUTH);

		JMenuBar menubar = new JMenuBar();
		JMenu menu = new JMenu("File");
		JMenuItem openitem = new JMenuItem("open");
		menu.add(openitem);
			
		JMenuItem saveitem = new JMenuItem("save");
		menu.add(saveitem);
		menubar.add(menu);
		frame.setJMenuBar(menubar);

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
}