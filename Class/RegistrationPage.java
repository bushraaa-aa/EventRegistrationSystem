package Class;
import java.lang.*;
import javax.swing.*;
import java.awt.*; 
import java.awt.event.*;

public class RegistrationPage extends JFrame implements MouseListener, ActionListener
{ 
    private JPanel panel1;
	private JLabel label1, label2, label3, label4, label5, label6,level7,level8,label9, bg;
	private JTextField tf1,tf2,tf3,tf4,tf5,tf6;
	private JPasswordField pf;
	private JButton bt, bt1, bt2, bt3;
	private JRadioButton rd4,rd5,rd6,rd7;
	private ButtonGroup bg0, bg1, bg2;
	private JCheckBox cb1, cb2, cb3, cb4;
	private JComboBox jb;
	private ImageIcon img;
	private Color color1, color2;
	private Font f1,f2,f3,f4;
	
	
	public RegistrationPage()
	{
		super("Cs Fest Registration");
		super.setBounds(180,60,1000,600);
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		color1 = new Color(255,255,255);
		color2 = new Color(190,190,190);
		
		f1 = new Font("Arial Rounded MT Bold", Font.BOLD, 12);
		f2 = new Font("Times New Roman", Font.BOLD, 15);
		f3 = new Font("Agency FB", Font.BOLD, 13);
		f4 = new Font("Bodoni MT Black", Font.BOLD,28);
		img = new ImageIcon("Images/1.jpg");

		
		//set_panel....
		panel1 = new JPanel();
		panel1.setLayout(null);
		panel1.setBackground(new Color(229,204,255));
		panel1.setBounds(15,60,450,450);
		
		
		//set_backgroud....
		bg = new JLabel("",img,JLabel.CENTER);
		bg.add(panel1);
		bg.setBounds(0,0,1000,600);
		add(bg);
		
		//set_Registration....
		label1 = new JLabel("Registration");
		label1.setBounds(130,20,210,40);
		label1.setFont(new Font("Bodoni MT Black", Font.BOLD,25));
		label1.setForeground(Color.BLACK);
		panel1.add(label1);
		
		//set_FirstName....
		label2 = new JLabel("First Name");
		label2.setBounds(30,75,120,20);
		label2.setFont(f2);
		label2.setForeground(Color.BLACK);
		panel1.add(label2);
		
		//set_NameTextFeild....
		tf1 = new JTextField("");
		tf1.setBounds(160,70,135,20);
		panel1.add(tf1);
		tf1.setBackground(Color.WHITE);
		
		//set_LastName....
		label3 = new JLabel("Last Name");
		label3.setBounds(30,105,120,20);
		label3.setFont(f2);
		label3.setForeground(Color.BLACK);
		panel1.add(label3);
		
		//set_NameTextFeild....
		tf2 = new JTextField("");
		tf2.setBounds(160,100,135,20);
		panel1.add(tf2);
		tf2.setBackground(Color.white);
		
		//set_UserNameAdd....
		label4 = new JLabel("User Name");
		label4.setBounds(30,133,120,20);
		label4.setFont(f2);
		label4.setForeground(Color.BLACK);
		panel1.add(label4);
		
		//set_UserNameAddTextFeild....
		tf3 = new JTextField("");
		tf3.setBounds(160,130,135,20);
		panel1.add(tf3);
		tf3.setBackground(Color.white);
		
		//set_Password....
		label5 = new JLabel("Password");
		label5.setBounds(30,160,120,20);
		label5.setFont(f2);
		label5.setForeground(Color.BLACK);
		panel1.add(label5);
		
		//set_NameTextFeild....
		pf = new JPasswordField("");
		pf.setBounds(160,160,135,20);
		pf.setEchoChar('*');
		panel1.add(pf);
		pf.setBackground(Color.white);
		
		//set_//set_PhoneNumber........
		label5 = new JLabel("Phone Number");
		label5.setBounds(30,190,160,20);
		label5.setFont(new Font("Times New Roman", Font.BOLD, 12));
		label5.setForeground(Color.BLACK);
		panel1.add(label5);
		
		//set_PhoneNumberTextFeild....
		tf5 = new JTextField("");
		tf5.setBounds(160,190,135,20);
		panel1.add(tf5);
		tf5.setBackground(Color.white);
		
		//set_EmailAdd....
		label6 = new JLabel("Email");
		label6.setBounds(30,222,120,20);
		label6.setFont(f2);
		label6.setForeground(Color.BLACK);
		panel1.add(label6);
		
		//set_EmailAdd....
		
		tf6 = new JTextField("");
		tf6.setBounds(160,220,135,20);
		panel1.add(tf6);
		tf6.setBackground(Color.white);
		
		//set_Division....
		label9 = new JLabel("Division");
		label9.setBounds(30,250,150,20);
		label9.setFont(f2);
		panel1.add(label9);
		
		//set_Division....
		String section[] = new String[] { " ","Barishal", "Chattogram", "Dhaka", "Khulna","Rajshahi","Rajshahi","Rangpur","Mymensingh","Sylhet"};
		jb = new JComboBox(section);
		jb.setBounds(160,250,135,20);
		panel1.add(jb);
		jb.setBackground(Color.WHITE);
		jb.setForeground(Color.BLACK);
		
		//set_Yes....
		level7 = new JLabel("Are You Graduated?");
		level7.setBounds(30,290,300,20);
		panel1.add(level7);
		level7.setFont(f3);
		level7.setForeground(Color.BLACK);
		
		//set_CheckYes....
		cb1 = new JCheckBox("Yes");
		cb1.setBounds(150,290,55,20);
		cb1.setFont(f3);
		cb1.setBackground(new Color(229,204,255));
		panel1.add(cb1);
		
		//set_checkNO....
		cb2 = new JCheckBox("No");
		cb2.setBounds(225,290,55,20);
		cb2.setFont(f3);
		cb2.setBackground(new Color(229,204,255));
		panel1.add(cb2);
		
		//set_groupOfCheckBox....
		bg2 = new ButtonGroup();
		bg2.add(cb1);
		bg2.add(cb2);
		
		//set_departmanName....
		level8 = new JLabel("*Department");
		level8.setBounds(28,330,120,20);
		panel1.add(level8);
		level8.setFont(f2);
		level8.setForeground(Color.BLACK);
		
		//set_departmentList....
		rd4 = new JRadioButton("FASS");
		rd4.setBounds(150,330,60,20);
		rd4.setFont(f3);
		rd4.setBackground(new Color(229,204,255));
		panel1.add(rd4);
		
		rd5 = new JRadioButton("FBA");
		rd5.setBounds(225,330,60,20);
		rd5.setFont(f3);
		rd5.setBackground(new Color(229,204,255));
		panel1.add(rd5);
		
		rd6 = new JRadioButton("FST");
		rd6.setBounds(300,330,60,20);
		rd6.setFont(f3);
		rd6.setBackground(new Color(229,204,255));
		panel1.add(rd6);
		
		rd7 = new JRadioButton("FE");
		rd7.setBounds(375,330,50,20);
		rd7.setFont(f3);
		rd7.setBackground(new Color(229,204,255));
		panel1.add(rd7);
	
	    bg1 = new ButtonGroup();
		bg1.add(rd4);
		bg1.add(rd5);
		bg1.add(rd6);
		bg1.add(rd7);
		
		//set_submitButton....
		bt = new JButton("Submit");
		bt.setBounds(140,395,95,30);
		panel1.add(bt);
		bt.setFont(f1);
		bt.setBackground(new Color(0,128,255));
		bt.setForeground(Color.BLACK);
		bt.addMouseListener(this);
		bt.addActionListener(this);
		
		//set_showButton....
		bt1 = new JButton("Show");
		bt1.setBounds(260,395,95,30);
		panel1.add(bt1);
		bt1.setFont(f1);
		bt1.setBackground(new Color(0,128,255));
		bt1.setForeground(Color.BLACK);
		bt1.addMouseListener(this);
		bt1.addActionListener(this);
			
		//set_exitButton....
		
		bt2 = new JButton("Exit");
		bt2.setBounds(900,525,60,20);
		bg.add(bt2);
		bt2.setBackground(Color.WHITE);
		bt2.setForeground(Color.BLACK);	
		bt2.addMouseListener(this);
		bt2.addActionListener(this);
		
		//set_BackButton
		bt3 = new JButton("< Back");
		bt3.setBounds(15,525,80,20);
		bg.add(bt3);
		bt3.setBackground(Color.BLACK);
		bt3.setForeground(Color.WHITE);
		bt3.addMouseListener(this);
		bt3.addActionListener(this);
		
	}
	
	//mouseListener....
	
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
			bt1.setBackground(Color.WHITE);
			bt1.setForeground(Color.BLACK);
		}
		else if(me.getSource() == bt2) 
		{
			bt2.setBackground(Color.BLACK);
			bt2.setForeground(Color.WHITE);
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
	    if(me.getSource() == bt) 
		{
			bt.setBackground(new Color(0,128,255));
			bt.setForeground(Color.BLACK);
		}
		else if(me.getSource() == bt1) 
		{
			bt1.setBackground(new Color(0,128,255));
			bt1.setForeground(Color.BLACK);
		}
		else if(me.getSource() == bt2) 
		{
			bt2.setBackground(Color.WHITE);
			bt2.setForeground(Color.BLACK);
		}
		else if(me.getSource() == bt3)
		{
            bt3.setBackground(Color.BLACK);
			bt3.setForeground(Color.WHITE);
		}
	}
	
	
	//actionlistener......
	
	public void actionPerformed(ActionEvent me) 
	{
		if(me.getSource() == bt2)  //exit button
		{
			System.exit(0);
		}
		else if(me.getSource() == bt) //submit button
		{   
		    String s1,s2,s3,s4,s5,s6,s7,s8,s9,s10;
			
			s1 = tf1.getText();
			s2 = tf2.getText();
			s8 = s1+ " " +s2;      //first name last name
			s3 = tf3.getText();   //username
			s4 = pf.getText();   //password
			s5 = tf5.getText(); //phonenumber
			s9 = tf6.getText();//email	
			
			if(cb1.isSelected())   //graduated
			{
				s6 = cb1.getText(); 
			}
			else if(cb2.isSelected())
			{
				s6 = cb2.getText(); 
			}
			else 
			{
				s6 = "No item to select";
			}
			if(rd4.isSelected())   //graduated
			{
				s7 = rd4.getText(); 
			}
			else if(rd5.isSelected())
			{
				s7 = rd5.getText(); 
			}
			else if(rd6.isSelected())
			{
				s7 = rd6.getText(); 
			}
			else if(rd7.isSelected())
			{
				s7 = rd7.getText(); 
			}
			else
			{
				s7 = "No Department selected!!";
			}
            s10 = jb.getSelectedItem().toString(); //for drop down list/ combo box
			
            if(s3.isEmpty()||s4.isEmpty()||s8.isEmpty()||s5.isEmpty()||s9.isEmpty())
		    {
			    JOptionPane.showMessageDialog(this, "Please Fill Up The Form!!");
		    }	
		
			else
			{
			     Account a1 = new Account(s3,s4);
				 if(a1.checkAccount(s3) == true)
				{
					JOptionPane.showMessageDialog(this, "Account already exist!");
				}
				else
				{
                 a1.addAccount();
                 JOptionPane.showMessageDialog(this, "Registration succesfull!!");	
				 
                 SignIn obj2 = new SignIn();	
                 obj2.setVisible(true);
			     this.setVisible(false);				 
                }
			}			
		}
		
		else if(me.getSource() == bt1)  // show button
		{   
	       String s1,s2,s3,s4,s5,s6,s7,s8,s9,s10;
			
			s1 = tf1.getText();
			s2 = tf2.getText();
			s8 = s1+ " " +s2;      //first name last name
			s3 = tf3.getText();   //username
			s4 = pf.getText();   //password
			s5 = tf5.getText(); //phonenumber
			s9 = tf6.getText();//email	
			
			if(cb1.isSelected())   //graduated
			{
				s6 = cb1.getText(); 
			}
			else if(cb2.isSelected())
			{
				s6 = cb2.getText(); 
			}
			else 
			{
				s6 = "No item to select";
			}
			if(rd4.isSelected())   //graduated
			{
				s7 = rd4.getText(); 
			}
			else if(rd5.isSelected())
			{
				s7 = rd5.getText(); 
			}
			else if(rd6.isSelected())
			{
				s7 = rd6.getText(); 
			}
			else if(rd7.isSelected())
			{
				s7 = rd7.getText(); 
			}
			else
			{
				s7 = "No Department selected!!";
			}
            s10 = jb.getSelectedItem().toString(); //for drop down list/ combo box
		    RegistrationFilledUpForm rf1 = new RegistrationFilledUpForm(s1,s2,s3,s4,s5,s6,s7,s8,s9,s10);
			rf1.setVisible(true);
			this.setVisible(false);
		}	
		
		else if(me.getSource() == bt3) //Back button{}
		{
			SignIn objj1 = new SignIn();
			objj1.setVisible(true);
			this.setVisible(false);
		} 
		
	}
}