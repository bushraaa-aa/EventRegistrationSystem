package Class;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class AdminPanel extends JFrame implements MouseListener, ActionListener
{
	//javac Start1.java && java Start1
	 private JPanel panel1;
	private JLabel label1, label2, label3, label4, label5, label6,level7,level8,label9, bg;
	private JTextField tf1,tf2,tf3,tf4,tf5,tf6;
	private JPasswordField pf;
	private JButton bt, bt1, bt2;
	
	private ImageIcon img;
	private Color color1, color2;
	private Font f1,f2,f3,f4;
	
	public AdminPanel()
	{
		super("Admin Panel");
		super.setBounds(180,60,1000,600);
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		color1 = new Color(255,255,255);
		color2 = new Color(190,190,190);
		
		f1 = new Font("Arial Rounded MT Bold", Font.BOLD, 12);
		f2 = new Font("Times New Roman", Font.BOLD, 20);
		f3 = new Font("Agency FB", Font.BOLD, 13);
		f4 = new Font("Bodoni MT Black", Font.BOLD,28);
		img = new ImageIcon("Images/1.jpg");

		
		//set_panel....
		panel1 = new JPanel();
		panel1.setLayout(null);
		panel1.setBackground(new Color(0,128,255));
		panel1.setBounds(15,135,460,300);
		
		
		//set_backgroud....
		bg = new JLabel("",img,JLabel.CENTER);
		bg.add(panel1);
		bg.setBounds(0,0,1000,600);
		add(bg);
		
		//set_admin panel....
		label1 = new JLabel("Admin Panel");
		label1.setBounds(100,35,300,30);
		label1.setFont(new Font("Bodoni MT Black", Font.BOLD,28)); 
		label1.setForeground(Color.BLACK);
		panel1.add(label1);
		
		//set_username....
		label2 = new JLabel("Username");
		label2.setBounds(30,100,200,30);
		label2.setFont(f2);
		label2.setForeground(Color.BLACK);
		panel1.add(label2);
		
		
		
		//set_NameTextFeild....
		tf1 = new JTextField("");
		tf1.setBounds(30,130,400,35);
		panel1.add(tf1);
		tf1.setBackground(Color.WHITE);
		
		//set_Password....
		label2 = new JLabel("Password");
		label2.setBounds(30,165,200,30);
		label2.setFont(f2);
		label2.setForeground(Color.BLACK);
		panel1.add(label2);
		
		
		//set passfield
		pf = new JPasswordField("");
		pf.setBounds(30,195,400,35);
		panel1.add(pf);
		pf.setEchoChar('*');
		pf.setBackground(Color.WHITE);
		
		
		//set_submitButton....
		bt = new JButton("Submit");
		bt.setBounds(335,250,95,30);
		panel1.add(bt);
		bt.setFont(f1);
		bt.setBackground(Color.BLACK);
		bt.setForeground(Color.WHITE);
		bt.addMouseListener(this);
		bt.addActionListener(this);
		
        //set_exitButton....
		
		bt1 = new JButton("Exit");
		bt1.setBounds(900,525,60,20);
		bg.add(bt1);
		bt1.setBackground(Color.BLACK);
		bt1.setForeground(Color.WHITE);	
		bt1.addMouseListener(this);
		bt1.addActionListener(this);
		
		//set_BackButton
		bt2 = new JButton("< Back");
		bt2.setBounds(15,525,80,20);
		bg.add(bt2);
		bt2.setBackground(Color.BLACK);
		bt2.setForeground(Color.WHITE);
		bt2.addMouseListener(this);
		bt2.addActionListener(this);
		
		//mouseListener....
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
	    if(me.getSource() == bt) 
		{
			bt.setBackground(Color.WHITE);
			bt.setForeground(Color.BLACK);
		}
		
		else if(me.getSource() == bt1) 
		{
			bt1.setBackground(Color.BLACK);
			bt1.setForeground(Color.WHITE);
		}
		else if(me.getSource() == bt2)
		{
            bt2.setBackground(Color.WHITE);
			bt2.setForeground(Color.BLACK);
		}
    }
	//mouseListener.....
	
	public void mouseExited(MouseEvent me) 
	{ 
	    if(me.getSource() == bt) 
		{
			bt.setBackground(Color.BLACK);
			bt.setForeground(Color.WHITE);
		}
		
		else if(me.getSource() == bt1) 
		{
			bt1.setBackground(Color.WHITE);
			bt1.setForeground(Color.BLACK);
		}
		else if(me.getSource() == bt2)
		{
            bt2.setBackground(Color.BLACK);
			bt2.setForeground(Color.WHITE);
		}
	}
	//actionlistener......
	
	public void actionPerformed(ActionEvent me) 
	{
		if(me.getSource() == bt1)  //exit button
		{
			System.exit(0);
		}
		else if(me.getSource() == bt) //submit button
		{   	
		   String s1,s2;
		   s1 = tf1.getText();
		   s2 = pf.getText();
		   
		   
		   if(s1.isEmpty() && s2.isEmpty())
			 {
				 
				 JOptionPane.showMessageDialog(this,"Please fill up the information");
				 
				 
			 }
			else
		{ 
			AdAccount ad1 = new AdAccount(s1,s2);
			if(ad1.checkAData(s1,s2)==true)
			{
				JOptionPane.showMessageDialog(this, "Login Sccessfull");
				
				AdminList ss1 = new AdminList();
				ss1.setVisible(true);
				this.setVisible(false);
			}
			else
			{
				JOptionPane.showMessageDialog(this, "Login credentials does not match");
			}
		}
		}
		else if(me.getSource() == bt2) //back
		{
			About obj1 = new About();
			obj1.setVisible(true);
			this.setVisible(false);
		}			//Back button{}
		
	}
}
		
		