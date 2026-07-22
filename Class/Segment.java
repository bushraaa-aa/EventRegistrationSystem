package Class;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Segment extends JFrame implements MouseListener, ActionListener
{
	JPanel panel1 ;
	JLabel background, label1,label2,label3,label4,label5,label6,label7;
	Color color1,color2;
	ImageIcon img,img1,img2,img3,img4,img5,img6;
	JButton bt,bt1,bt2,bt3,bt4,bt5,bt6,bt7;
	Font f1,f2,f3,f4;
	
	public Segment()
	{	
		super("Segments");
		super.setBounds(180,60,1000,600); 
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		f1 = new Font("Arial Rounded MT Bold", Font.BOLD, 12);
		f2 = new Font("Times New Roman", Font.BOLD, 15);
		f3 = new Font("Agency FB", Font.BOLD, 13);
		f4 = new Font("Bodoni MT Black", Font.BOLD,14);
		
		img = new ImageIcon("Images/segment-bg.jpg");
		img1 = new ImageIcon("Images/MathOlympiad.png");
		img2 = new ImageIcon("Images/Drone.png");
		img3 = new ImageIcon("Images/poster.png");
		img4 = new ImageIcon("Images/Programming.png");
		img5 = new ImageIcon("Images/Robot.png");
		img6 = new ImageIcon("Images/LOGO.png");
		
		
		//set_panel....
		panel1 = new JPanel();
		panel1.setLayout(null);
		panel1.setBackground(new Color(0,0,0,80));
		panel1.setBounds(15,25,955,475);
		
		
		//set_backgroud....
		background = new JLabel("",img,JLabel.CENTER);
		background.add(panel1);
		background.setBounds(0,0,1000,600);
		add(background);
		
		bt = new JButton(img1);    //Math olympid button...
		bt.setBounds(30,50,170,170);
		panel1.add(bt);	
		//bt.addMouseListener(this);
		bt.addActionListener(this);
		
		label1 = new JLabel("Math Olympid");
		label1.setBounds(40,225,170,20);
		label1.setFont(f4);
		label1.setForeground(Color.WHITE);
		panel1.add(label1); 
		
		bt1 = new JButton(img2);    //Drone button...
		bt1.setBounds(400,50,170,170);
		panel1.add(bt1);	
		//bt1.addMouseListener(this);
		bt1.addActionListener(this);
		
		label2 = new JLabel("Drone Race");
		label2.setBounds(420,225,170,20);
		label2.setFont(f4);
		label2.setForeground(Color.WHITE);
		panel1.add(label2); 
		
		bt2 = new JButton(img3);    //Poster button...
		bt2.setBounds(755,50,170,170);
		panel1.add(bt2);	
		//bt2.addMouseListener(this);
		bt2.addActionListener(this);
		
		label3 = new JLabel("Poster Presentation");
		label3.setBounds(755,225,200,20);
		label3.setFont(new Font("Bodoni MT Black", Font.BOLD,12));
		label3.setForeground(Color.WHITE);
		panel1.add(label3); 
		
		bt3 = new JButton(img4);    //Programming button...
		bt3.setBounds(30,265,170,170);
		panel1.add(bt3);	
		//bt3.addMouseListener(this);
		bt3.addActionListener(this);
		
		label4 = new JLabel("Programming Contest");
		label4.setBounds(30,445,220,20);
		label4.setFont(new Font("Bodoni MT Black", Font.BOLD,12));
		label4.setForeground(Color.WHITE);
		panel1.add(label4);
		
		bt4 = new JButton(img5);    //Robot button...
		bt4.setBounds(400,265,170,170);
		panel1.add(bt4);	
		//bt4.addMouseListener(this);
		bt4.addActionListener(this);
		
		label5 = new JLabel("Robot Soccer");
		label5.setBounds(400,445,220,20);
		label5.setFont(f4);
		label5.setForeground(Color.WHITE);
		panel1.add(label5);
		
		bt5 = new JButton(img6);    //LOgo button...
		bt5.setBounds(755,265,170,170);
		panel1.add(bt5);	
		//bt5.addMouseListener(this);
		bt5.addActionListener(this);
		
		label6 = new JLabel("Logo Design");
		label6.setBounds(770,445,220,20);
		label6.setFont(f4);
		label6.setForeground(Color.WHITE);
		panel1.add(label6);
		
		
		bt6 = new JButton("Exit");  //Exit
		bt6.setBounds(900,525,60,20);
		background.add(bt6);
		bt6.setBackground(Color.BLACK);
		bt6.setForeground(Color.WHITE);	
		bt6.addMouseListener(this);
		bt6.addActionListener(this);
		
		//set_BackButton
		bt7 = new JButton("< Back");  //Back
		bt7.setBounds(15,525,80,20);
		background.add(bt7);
		bt7.setBackground(Color.BLACK);
		bt7.setForeground(Color.WHITE);
		bt7.addMouseListener(this);
		bt7.addActionListener(this);
		
		label7 = new JLabel("SEGMENTS");
		label7.setBounds(430,15,170,20);
		label7.setFont(new Font("Bodoni MT Black", Font.BOLD,17));
		label7.setForeground(Color.WHITE);
		panel1.add(label7); 
		
	}
	
	
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me){
		
		if(me.getSource() == bt6) 
		{
			bt6.setBackground(Color.WHITE);
			bt6.setForeground(Color.BLACK);
		}
		else if(me.getSource() == bt7) 
		{
			bt7.setBackground(Color.WHITE);
			bt7.setForeground(Color.BLACK);
		}
	}
	public void mouseExited(MouseEvent me){
		if(me.getSource() == bt6) 
		{
			bt6.setBackground(Color.BLACK);
			bt6.setForeground(Color.WHITE);
		}
		else if(me.getSource() == bt7) 
		{
			bt7.setBackground(Color.BLACK);
			bt7.setForeground(Color.WHITE);
		}
	}
	
	public void actionPerformed(ActionEvent me)
	{
		if(me.getSource() == bt6) //if bt6 (Exit) button is clicked
		{
			System.exit(0);
		}
		else if(me.getSource() == bt7) //if bt6 (Back) button is clicked
		{
			About obj1 = new About();
			obj1.setVisible(true);
			this.setVisible(false);
		}
		else if(me.getSource() == bt) //if bt6 (matholympid) button is clicked
		{
			MathOlympiad a1 = new MathOlympiad();
			a1.setVisible(true);
			this.setVisible(false);
		}
		else if(me.getSource() == bt1) //if bt6 (drone) button is clicked
		{
			DroneRacing b1 = new DroneRacing();
			b1.setVisible(true);
			this.setVisible(false);
		}
		else if(me.getSource() == bt2) //if bt6 (Poster) button is clicked
		{
			PosterPresentation c1 = new PosterPresentation();
			c1.setVisible(true);
			this.setVisible(false);
		}
		else if(me.getSource() == bt3) //if bt6 (programming) button is clicked
		{
			ProgrammingContest d1 = new ProgrammingContest();
			d1.setVisible(true);
			this.setVisible(false);
		}
		else if(me.getSource() == bt4) //if bt6 (Robot) button is clicked
		{
			Robotsoccer e1 = new Robotsoccer();
			e1.setVisible(true);
			this.setVisible(false);
		}
		else if(me.getSource() == bt5) //if bt6 (Logo) button is clicked
		{
			Logodesign f1 = new Logodesign();
			f1.setVisible(true);
			this.setVisible(false);
		}
		
	}	
}