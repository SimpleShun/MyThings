import java.awt.Graphics;
import java.awt.Image;
import javax.swing.JFrame;
import javax.swing.JPanel;
public class Ani extends JFrame{
	public static void main(String[] args){
		new Ani();
	}
	Ani(){
		this.setSize(500,500);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JPanel panel = new JPanel();
		this.add(panel);
		this.setVisible(true);
	}
	public void paintComponent(Graphics g){
		g.drawImage(Image(), 0, 0, observer);
	}
}

