package Class;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class RegistrationFilledUpForm extends JFrame implements MouseListener, ActionListener
{
	private JPanel panel1;
	private JLabel label1, label2, label3, label4, label5, label6,label7,label8,label9,label10, bg;
	private JTextField tf1;
	private JPasswordField pf;
	private JButton bt, bt1, bt3;
	private ImageIcon img;
	private Color color1, color2;
	private Font f1,f2,f3,f4;
	
	public RegistrationFilledUpForm()
	{
			
		super("RegistrationFilledUpForm");
      	super.setBounds(60,60,1000,600);
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		color1 = new Color(255,255,255);
		color2 = new Color(190,190,190);
		f1 = new Font("Times New Roman", Font.BOLD, 15);
		f2 = new Font("Amasis MT Pro Black", Font.BOLD, 18);
		img = new ImageIcon("Images/2.jpg");
		
		//set_panel....
		panel1 = new JPanel();
		panel1.setLayout(null);
		panel1.setBackground(Color.WHITE);
		panel1.setBounds(15,60,350,450);
		
		//set_backgroud....
		bg = new JLabel("",img,JLabel.CENTER);
		bg.add(panel1);
		bg.setBounds(0,0,1000,600);
		add(bg);
		
		//set_title....
		label1 = new JLabel("Filled Up Form");
		bg.add(label1);
		label1.setBounds(110,15,210,20);
		label1.setFont(f2);
		
		//set_exitButton....
		
		bt1 = new JButton("Exit");
		bt1.setBounds(900,525,60,20);
		bg.add(bt1);
		bt1.setBackground(Color.BLACK);
		bt1.setForeground(Color.WHITE);
   		bt1.addActionListener(this);
		
		//set_BackButton
		bt3 = new JButton("Back");
		bt3.setBounds(15,525,80,20);
		bg.add(bt3);
		bt3.setBackground(Color.BLACK);
		bt3.setForeground(Color.WHITE);
		bt3.addMouseListener(this);
		bt3.addActionListener(this);
		
		//set_DoneButton
		bt = new JButton("Done");
		bt.setBounds(130,320,80,20);
		panel1.add(bt);
		bt.setBackground(Color.BLACK);
		bt.setForeground(Color.WHITE);
		bt.addMouseListener(this);
		bt.addActionListener(this);
		
	}
	
	
	public RegistrationFilledUpForm(String s1,String s2,String s3,String s4,String s5,String s6,String s7,String s8, String s9 ,String s10)
	{
		super("RegistrationFilledUpForm");
		super.setBounds(180,60,1000,600);
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		color1 = new Color(255,255,255);
		color2 = new Color(190,190,190);
		f1 = new Font("Times New Roman", Font.BOLD, 15);
		f2 = new Font("Amasis MT Pro Black", Font.BOLD, 18);
		img = new ImageIcon("Images/2.jpg");
		
		//set_panel....
		panel1 = new JPanel();
		panel1.setLayout(null);
		panel1.setBackground(Color.WHITE);
		panel1.setBounds(15,60,350,450);
		
		//set_backgroud....
		bg = new JLabel("",img,JLabel.CENTER);
		bg.add(panel1);
		bg.setBounds(0,0,1000,600);
		add(bg);
		
		//set_title....
		label1 = new JLabel("Filled Up Form");
		bg.add(label1);
		label1.setBounds(110,15,210,20);
		label1.setFont(f2);
		
		//set_exitButton....
		
		bt1 = new JButton("Exit");
		bt1.setBounds(900,525,60,20);
		bg.add(bt1);
		bt1.setBackground(Color.BLACK);
		bt1.setForeground(Color.WHITE);
   		bt1.addActionListener(this);
		
		//set_BackButton
		bt3 = new JButton("Back");
		bt3.setBounds(15,525,80,20);
		bg.add(bt3);
		bt3.setBackground(Color.BLACK);
		bt3.setForeground(Color.WHITE);
		bt3.addMouseListener(this);
		bt3.addActionListener(this);
		
		//set_DoneButton
		bt = new JButton("Done");
		bt.setBounds(130,320,80,20);
		panel1.add(bt);
		bt.setBackground(Color.BLACK);
		bt.setForeground(Color.WHITE);
		bt.addMouseListener(this);
		bt.addActionListener(this);
		
		//get_Name....
		label2 = new JLabel("Your Name: "+s8);
		label2.setBounds(20,30,500,20);
		panel1.add(label2);
		label2.setFont(f1);
		label2.setBackground(Color.WHITE);
		label2.setForeground(Color.BLACK);
		
		//get_userName....
		label3 = new JLabel("User Name: "+s3);
		label3.setBounds(20,60,500,20);
		panel1.add(label3);
		label3.setFont(f1);
		label3.setBackground(Color.WHITE);
		label3.setForeground(Color.BLACK);
		

		//get_PhoneNumber....
		label4 = new JLabel("Phone Number: "+s5);
		label4.setBounds(20,90,500,20);
		panel1.add(label4);
		label4.setFont(f1);
		label4.setBackground(Color.WHITE);
		label4.setForeground(Color.BLACK);
		
		//get_Yes/No....
		label5 = new JLabel("Are You Graduated?: "+s6);
		label5.setBounds(20,120,300,20);
		panel1.add(label5);
		label5.setFont(f1);
		label5.setBackground(Color.WHITE);
		label5.setForeground(Color.BLACK);
		
		//get_Department....
		label6 = new JLabel("Department: "+s7);
		label6.setBounds(20,150,300,20);
		panel1.add(label6);
		label6.setFont(f1);
		label6.setBackground(Color.WHITE);
		label6.setForeground(Color.BLACK);
	     
		//get_Email....
		label7 = new JLabel("Email: "+s9);
		label7.setBounds(20,180,300,20);
		panel1.add(label7);
		label7.setFont(f1);
		label7.setBackground(Color.WHITE);
		label7.setForeground(Color.BLACK);
		
		//get_Division....
		label8 = new JLabel("Division: "+s10);
		label8.setBounds(20,210,300,20);
		panel1.add(label8);
		label8.setFont(f1);
		label8.setBackground(Color.WHITE);
		label8.setForeground(Color.BLACK);
		
	
	}
	
	
	public void mouseClicked(MouseEvent me) 
	{	
	
	}
	
	public void mousePressed(MouseEvent me) 
	{
		
	}
	
	public void mouseReleased(MouseEvent me) 
	{ 
	
	}
	
	public void mouseEntered(MouseEvent me) 
	{ 
	    if(me.getSource() == bt1) 
		{
			bt1.setBackground(Color.WHITE);
			bt1.setForeground(Color.BLACK);
		}
		else if(me.getSource() == bt) 
		{
			bt.setBackground(Color.WHITE);
			bt.setForeground(Color.BLACK);
		}
		else if(me.getSource() == bt3)
		{
            bt3.setBackground(Color.WHITE);
			bt3.setForeground(Color.BLACK);
		}
    }
	//mouseListener.....
	
	public void mouseExited(MouseEvent me) 
	{ 
	   
		if(me.getSource() == bt1) 
		{
			bt1.setBackground(Color.BLACK);
			bt1.setForeground(Color.WHITE);
		}
		else if(me.getSource() == bt3)
		{
            bt3.setBackground(Color.BLACK);
			bt3.setForeground(Color.WHITE);
		}
		else if(me.getSource() == bt)
		{
            bt.setBackground(Color.BLACK);
			bt.setForeground(Color.WHITE);
		}
	}
	
	
	//ActionListener interface
	public void actionPerformed(ActionEvent me) 
	{   
	    if(me.getSource() == bt1)//exit button b1
		{
			System.exit(0);
		}
		else if(me.getSource() == bt)//Done button
		{  
		  
		  
		   // Account acc = new Account(s3,s4);
		    RegistrationPage rf1 = new RegistrationPage();
			rf1.setVisible(true);
			this.setVisible(false);
				 
			
		}
		else if(me.getSource() == bt3) //if bt3 (Back) button is clicked
		{
			SignIn obj1 = new SignIn();
			obj1.setVisible(true);
			this.setVisible(false);
		}
	}
}