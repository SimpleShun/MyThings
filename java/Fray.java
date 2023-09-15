import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.*;
import java.awt.event.*;
public class Fray extends JFrame {
	private int a=0;
	public static void main(String[] args) {
		new Fray();
	}
	Fray(){
		this.setSize(600,600);
		JLabel jl = new JLabel("Nothing Yet!!!");
		jl.setSize(300,100);
		//jl.setPreferredSize(new Dimension(300,100));
		JButton jb = new JButton("Can't click this!!!");
		jb.setFocusable(false);
		jb.setSize(300,100);
		jb.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				a++;
				jl.setText("you cliked this lol "+a+" many times");
			}
		});
		this.add(jb);
		this.add(jl);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		this.setLayout(new GridLayout(2,1));
		this.setVisible(true);
	}
	
}