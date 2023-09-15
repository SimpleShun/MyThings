import java.awt.*;
import java.awt.event.*;
public class Java16 extends Frame implements ActionListener{
	Label nameLabel = new Label("Name:");
	TextField nameField = new TextField();
	Button sublmitButton = new Button("Submit");
	Java16(){
		setTitle("Simple Form");
		setLayout(new FlowLayout());
		add(nameLabel);
		nameField.setPreferredSize(new Dimension(50,20));
		add(nameField);
		add(sublmitButton);

		sublmitButton.addActionListener(this);
		setSize(300,100);
		setVisible(true);
	}	
	@Override
	public void actionPerformed(ActionEvent e){
		String name = nameField.getText();

		System.out.println("Name:" + name);
	}
	public static void main(String[] args) {
		new Java16();
	}
}