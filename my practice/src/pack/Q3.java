package pack;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class Q3 implements ActionListener{
	JFrame frame;
	JLabel l1,l2,l3;
	JButton btn1,btn2,btn3,btn4;
	JTextField tf1,tf2;
	Q3(){
		frame=new JFrame("Calculator");
		frame.setSize(500,500);
		frame.setLocation(300,200);
		frame.setLayout(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		l1=new JLabel("Enter fast number : ");
		l1.setBounds(10, 20, 300, 20);
		frame.add(l1);
		
		tf1=new JTextField();
		tf1.setBounds(10,50,300,20);
		frame.add(tf1);
		
		l2=new JLabel("Enter second number : ");
		l2.setBounds(10, 80,300, 20);
		frame.add(l2);
		
		tf2=new JTextField();
		tf2.setBounds(10,110,300,20);
		frame.add(tf2);
		
		btn1=new JButton("+");
		btn1.setBounds(10,140,50,20);
		btn1.addActionListener(this);
		frame.add(btn1);
		
		btn2=new JButton("-");
		btn2.setBounds(70,140,50,20);
		btn2.addActionListener(this);
		frame.add(btn2);
		
		btn3=new JButton("*");
		btn3.setBounds(130,140,50,20);
		btn3.addActionListener(this);
		frame.add(btn3);
		
		btn4=new JButton("/");
		btn4.setBounds(190,140,50,20);
		btn4.addActionListener(this);
		frame.add(btn4);
		
		l3=new JLabel("Result : ");
		l3.setBounds(10, 170, 300, 20);
		frame.add(l3);
		
		frame.setVisible(true);
	}
	public static void main(String[] args) {
		new Q3();
	}
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==btn1) {
			try {
				double a=Double.parseDouble(tf1.getText());
				double b=Double.parseDouble(tf2.getText());
				double c=a+b;
				l3.setText(" "+c);
				tf1.setText(" ");
				tf2.setText(" ");
			}catch(Exception ex) {
				JOptionPane.showMessageDialog(frame,"enter number fast");
			}
		}else if(e.getSource()==btn2) {
			try {
				double a=Double.parseDouble(tf1.getText());
				double b=Double.parseDouble(tf2.getText());
				double c=a-b;
				l3.setText(" "+c);
				tf1.setText(" ");
				tf2.setText(" ");
			}catch(Exception ex) {
				JOptionPane.showMessageDialog(frame,"enter number fast");
			}
		}else if(e.getSource()==btn3) {
			try {
				double a=Double.parseDouble(tf1.getText());
				double b=Double.parseDouble(tf2.getText());
				double c=a*b;
				l3.setText(" "+c);
				tf1.setText(" ");
				tf2.setText(" ");
			}catch(Exception ex) {
				JOptionPane.showMessageDialog(frame,"enter number fast");
			}
		}else if(e.getSource()==btn4) {
			try {
				double a=Double.parseDouble(tf1.getText());
				double b=Double.parseDouble(tf2.getText());
				double c=a/b;
				l3.setText(" "+c);
				tf1.setText(" ");
				tf2.setText(" ");
			}catch(Exception ex) {
				JOptionPane.showMessageDialog(frame,"enter number fast");
			}
		}
	}
}
