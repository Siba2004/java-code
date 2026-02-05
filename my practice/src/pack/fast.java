package pack;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class fast implements ActionListener{
	JFrame frame;
	JLabel l;
	JButton btn1,btn2,btn3;
	public fast() {
		frame=new JFrame("COLLER CHENGE");
		frame.setSize(500,500);
		frame.setLocation(400,300);
		frame.setLayout(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		l=new JLabel("click for chenge color");
		l.setBounds(10, 20, 200, 20);
		frame.add(l);
		
		btn1=new JButton("Red");
		btn1.setBounds(10, 50, 100, 20);
		btn1.setBackground(Color.GREEN);
		btn1.addActionListener(this);
		frame.add(btn1);
		
		btn2=new JButton("Green");
		btn2.setBounds(120, 50, 100, 20);
		btn2.setBackground(Color.RED);
		btn2.addActionListener(this);
		frame.add(btn2);
		
		btn3=new JButton("Blue");
		btn3.setBounds(220, 50, 100, 20);
		btn3.setBackground(Color.CYAN);
		btn3.addActionListener(this);
		frame.add(btn3);
		
		
		frame.setVisible(true);
	}
	public static void main(String[] args) {
		new fast();
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==btn1) {
			frame.getContentPane().setBackground(Color.RED);
		}else if(e.getSource()==btn2) {
			frame.getContentPane().setBackground(Color.GREEN);
		}else if(e.getSource()==btn3) {
			frame.getContentPane().setBackground(Color.BLUE);
		}
		
	}

}
