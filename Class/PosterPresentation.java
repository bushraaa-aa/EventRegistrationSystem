package Class;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class  PosterPresentation  extends JFrame implements MouseListener, ActionListener
{
	//javac Start1.java && java Start1
	 private JPanel panel1;
	private JLabel label1, label2, label3, label4, label5, label6,level7,level8,label9, bg;
	private JTextField tf1,tf2,tf3,tf4,tf5,tf6;
	private JPasswordField pf;
	private JButton bt1, bt2, bt3;
	
	private ImageIcon img;
	private Color color1, color2;
	private Font f1,f2,f3,f4;
	
	public  PosterPresentation  ()
	{
		super("PosterPresentation ");
		super.setBounds(180,60,1000,600);
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		color1 = new Color(255,255,255);
		color2 = new Color(190,190,190);
		
		f1 = new Font("Arial Rounded MT Bold", Font.BOLD, 12);
		f2 = new Font("Times New Roman", Font.BOLD, 20);
		f3 = new Font("Agency FB", Font.BOLD, 13);
		f4 = new Font("Amasis MT Pro Black", Font.BOLD,28);
		img = new ImageIcon("Images/8.jpg");


		//set_backgroud....
		bg = new JLabel("",img,JLabel.CENTER);
		bg.setBounds(0,0,1000,600);
		add(bg);
		
		
		//set_Apply Button....
		bt1 = new JButton("Apply");
		bt1.setBounds(810,420,95,30);
		bg.add(bt1);
		bt1.setFont(f1);
		bt1.setBackground(new Color(255,51,51));
		bt1.setForeground(Color.WHITE);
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
		bt3.setBackground(Color.WHITE);
		bt3.setForeground(Color.BLACK);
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
	    
	    if(me.getSource() == bt1) 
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
            bt3.setBackground(Color.BLACK);
			bt3.setForeground(Color.WHITE);
		}
    }
	//mouseListener.....
	
	public void mouseExited(MouseEvent me) 
	{ 
	     if(me.getSource() == bt1) 
		{
			bt1.setBackground(new Color(255,51,51));
			bt1.setForeground(Color.WHITE);
		}
		else if(me.getSource() == bt2) 
		{
			bt2.setBackground(Color.WHITE);
			bt2.setForeground(Color.BLACK);
		}
		else if(me.getSource() == bt3)
		{
            bt3.setBackground(Color.WHITE);
			bt3.setForeground(Color.BLACK);
		}
	}
	
	//actionlistener......
	
	public void actionPerformed(ActionEvent me) 
	{
		if(me.getSource() == bt2)  //exit button
		{
			System.exit(0);
		}
		else if(me.getSource() == bt1) //apply button
		{   	
		JOptionPane.showMessageDialog(this, "You are applied for Poster Presentation contest");
		}
		else if(me.getSource() == bt3)
		{
			Segment obj1 = new Segment();
			obj1.setVisible(true);
			this.setVisible(false);
		}			//Back button{}
	}	
}		