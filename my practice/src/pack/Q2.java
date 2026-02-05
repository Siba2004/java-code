package pack;
import javax.swing.*;

import java.awt.Color;
import java.awt.color.*;
import java.awt.event.*;
public class Q2 implements ActionListener{
	JFrame frame;
	JLabel l1,l2;
	JButton btn1;
	JTextField tf;
	public Q2() {
		frame=new JFrame("Welcome");
		frame.setSize(500,500);
		frame.setLocation(200,300);
		frame.setLayout(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		l1=new JLabel("Enter your name ");
		l1.setBounds(10, 20, 200, 20);
		frame.add(l1);
		
		tf=new JTextField();
		tf.setBounds(10, 50, 200, 20);
		frame.add(tf);
		
		btn1=new JButton("CLICK");
		btn1.setBounds(10, 90, 90, 20);
		btn1.addActionListener(this);
		frame.add(btn1);
		
		l2=new JLabel("Message");
		l2.setBounds(10,110,200,20);
		frame.add(l2);
		
		frame.setVisible(true);
	}
	public static void main(String[] args) {
		new Q2();

	}
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==btn1) {
			String ms=tf.getText();
			if(ms.equals("")) {
				l2.setForeground(Color.RED);
				l2.setText("please enter your name ");
			}else {
				JOptionPane.showMessageDialog(frame,"Welcone  "+ms);
			}
		}
	}

}
