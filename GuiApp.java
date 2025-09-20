import javax.swing.*;
import java.awt.*;

public class GuiApp {
	public static void main(String[] args) {
		JFrame f=new JFrame();
		f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		f.setSize(400, 300); //w,h
		f.setTitle("Mera Pehla Frame");
		f.setLocationRelativeTo(null);
//		f.getContentPane().setBackground(Color.YELLOW);
		f.getContentPane().setBackground(new Color(11, 108, 115));
		
		f.setLayout(null);
		
		
		JButton b1=new JButton("OK");
		b1.setBounds(50, 70, 80, 40); //x,y,w,h
		f.add(b1);
		JButton b2=new JButton("OK 2");
		b2.setBounds(150, 70, 80, 40);
		f.add(b2);
		
		Font font1=new Font(Font.MONOSPACED,Font.BOLD,20);
		
		JLabel l=new JLabel("Hello INCAPP");
		l.setForeground(Color.white);
		l.setBounds(50,120,200,20);
		l.setFont(font1);
		f.add(l);
		
		JTextField t=new JTextField();
		t.setBounds(50,150,150,30);
		t.setForeground(Color.RED);
		t.setFont(font1);
		t.setHorizontalAlignment(JTextField.CENTER);
		f.add(t);
		
		f.setVisible(true);
		
		
	}
}