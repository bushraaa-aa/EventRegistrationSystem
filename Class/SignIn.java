package Class;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class SignIn extends JFrame implements ActionListener ,MouseListener
{
	JLabel background,label,label1,label2,label3;
	JPanel panel,login;
	JPasswordField p1;
	JTextField username;
	JButton signup,loginbtn,backBtn,bt2;
	ImageIcon img,img1;
	Color color1,color2,color3,color4;
	Font f1,f3;
	
public SignIn()
 {
		super("SignIn");
		super.setBounds(180,60,1000,600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		super.setLocationRelativeTo(null);
		
		panel=new JPanel();
	    panel.setLayout(null);
		
		
		ImageIcon img = new ImageIcon("Images/About.png");
	    background = new JLabel("", img, JLabel.CENTER);
		background.setBounds(0,0,1000,600);
	    add(background);
	   
	   img1 = new ImageIcon("Images/Login.png");
	   label1= new JLabel(img1);
	   label1.setBounds(10,10,500,500);
	   background.add(label1);
	   
	   JPanel login = new JPanel();
	   login.setBounds(540,120,430,300);
	   login.setLayout(null);
	  
	    background.add(login);
	    color2= new Color(204,255,229);
		login.setBackground(color2);
	   
	   label2=new JLabel(" Username : ");
		label2.setBounds(20,60,200,40);
		panel.add(label2);
		login.add(label2);
		label2.setForeground(Color.BLUE);
		f1= new Font("Lucida Fax", Font.BOLD, 25);
		label2.setFont(f1);
		
	   	username= new JTextField("");
		username.setBounds(180,60,200,40);
		login.add(username);
		color3= new Color(255,204,204);
		username.setBackground(color3);
		username.addActionListener(this);
	//	username.addMouseListener(this);
	   
	   
	   	label3=new JLabel(" Password : ");
		label3.setBounds(20,120,200,40);
		panel.add(label3);
		login.add(label3);
		label3.setForeground(Color.BLUE);
		f1= new Font("Lucida Fax", Font.BOLD, 25);
		label3.setFont(f1);
		
		p1= new JPasswordField("");
		p1.setBounds(180,120,200,40);
		login.add(p1);
		color3= new Color(255,204,204);
		p1.setBackground(color3);
		p1.setEchoChar('*');
		p1.addActionListener(this);
	 
	 	label=new JLabel("LOGIN");
		label.setBounds(730,50,600,60);
		panel.add(label);
		background.add(label);
	    color1= new Color(153,204,255);
		label.setForeground(color1);
		f1= new Font("Lucida Fax", Font.BOLD, 25);
		label.setFont(f1);
		
		
		signup = new JButton("Register");
		signup.setBounds(60,220,90,60);
		login.add(signup);    
        signup.addActionListener(this);		//sign-up
		color3= new Color(255,204,204);
		signup.setBackground(color3);
		signup.addMouseListener(this);
		f3= new Font("Lucida Fax", Font.BOLD, 12);
		signup.setFont(f3);
		
		loginbtn = new JButton("Sign In");
		loginbtn.setBounds(280,220,80,60);
		login.add(loginbtn); 
		f3= new Font("Lucida Fax", Font.BOLD, 12);
		loginbtn.setFont(f3);
		
	    loginbtn.addMouseListener(this);
	    loginbtn.addActionListener(this);
	 
	 
	 	color3= new Color(255,204,204);
		loginbtn.setBackground(color3);
	 
	
		backBtn = new JButton("Back");
		backBtn.setBounds(730,450,70,30);
		backBtn.addActionListener(this);
		background.add(backBtn);
		color4= new Color(204,204,255);
		backBtn.setBackground(Color.WHITE);
		backBtn.setForeground(Color.BLACK);
		backBtn.addMouseListener(this);
		
		
		//set_exitButton....
		
		bt2 = new JButton("Exit");
		bt2.setBounds(730,490,70,30);
		background.add(bt2);
		bt2.setBackground(Color.WHITE);
		bt2.setForeground(Color.BLACK);	
		bt2.addMouseListener(this);
		bt2.addActionListener(this);
	 

	}
	
	
	 
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	
	
	 	public void mouseEntered(MouseEvent me)
	{
		if(me.getSource()==signup)
		{
		 signup.setBackground(Color.RED);
		}
		else if(me.getSource()==loginbtn)
		{
			loginbtn.setBackground(Color.RED);
		}
		else if(me.getSource()==bt2)
		{
			bt2.setBackground(Color.BLACK);
			bt2.setForeground(Color.WHITE);
		}
		else if(me.getSource()== backBtn)
		{
			backBtn.setBackground(Color.BLACK);
			backBtn.setForeground(Color.WHITE);
		}
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==loginbtn)
		{
			loginbtn.setBackground(color3);
		}
		else if(me.getSource()==signup)
		{
			signup.setBackground(color3);
		}
		else if(me.getSource()==bt2)
		{
			bt2.setBackground(Color.WHITE);
			bt2.setForeground(Color.BLACK);
		}
		else if(me.getSource()== backBtn)
		{
			backBtn.setBackground(Color.WHITE);
			backBtn.setForeground(Color.BLACK);
		}
		
	}
	 
	 	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource() == bt2)  //exit button
		{
			System.exit(0);
		}
		
		 else if(ae.getSource() == backBtn) //backbutton
		{
			About obj1= new About();
			obj1.setVisible(true);
			this.setVisible(false);
		}
	
	
         else if(ae.getSource() == loginbtn)  //loginbtn
	{
			String s1,s2;
			s1=username.getText();
			s2=p1.getText();
			if(s1.isEmpty() && s2.isEmpty())
			 {
				 
				 JOptionPane.showMessageDialog(this,"Please fill up the information");
				 
				 
			 }
			else
		{
			Account a1 = new Account(s1,s2);
			if(a1.checkAData(s1,s2)==true)
			{
				JOptionPane.showMessageDialog(this, "Login Successfull");
				
				Segment ss1 = new Segment();
				ss1.setVisible(true);
				this.setVisible(false);
			}
			else
			{
				JOptionPane.showMessageDialog(this, "Login credentials does not match");
			}
		}	
	}
			
       else if(ae.getSource() == signup)  //register button
		{  
	        JOptionPane.showMessageDialog(SignIn.this,"Please fill up all the information");
			RegistrationPage obj1=new RegistrationPage();
			obj1.setVisible(true);
			this.setVisible(false);
			
			}
			
			
	 }

	
	}
	
