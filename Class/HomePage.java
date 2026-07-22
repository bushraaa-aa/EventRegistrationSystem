package Class;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*; 
public class HomePage extends JFrame implements MouseListener, ActionListener
{
	JPanel panel;
	JLabel background,label1,label2,label3,label4,label8,label9,label10;
	JButton bt,bt1;
	ImageIcon img,img2,img3,img4;
	Color color1,color2;
	Font f1,f2;
	public HomePage()
	{
		
		super("Cs Fest");
		super.setBounds(180,60,1000,600);//(x,y,width,height)
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		super.setLocationRelativeTo(null);
      
	    panel = new JPanel();
		panel.setLayout(null);
	
	   ImageIcon img = new ImageIcon("Images/CsFest.png");
	    background = new JLabel("", img, JLabel.CENTER);
		background.setBounds(0,0,1000,600);
	   add(background);
	   background.add(panel);
	   
	    img2 = new ImageIcon("Images/Osa.png");
		label8 = new JLabel(img2);
		label8.setBounds(0,0, 200,100);
		panel.add(label8);
        background.add(label8);
		
		img3 = new ImageIcon("Images/AIUB.png");
		label9 = new JLabel(img3);
		label9.setBounds(200,0, 200,100);
		panel.add(label9);
        background.add(label9);
		
		img4 = new ImageIcon("Images/Acc.png");
		label10 = new JLabel(img4);
		label10.setBounds(800,0, 200,100);
		panel.add(label10);
        background.add(label10);
	   
	   
	   

	   
	
	    JLabel label1 = new JLabel("WELCOME!");
		label1.setBounds(600,130,300,200);
		panel.add(label1);
		background.add(label1);//must
		
		f1 = new Font("Georgia", Font.BOLD, 35);
		label1.setFont(f1);
		color1= new Color(255,0,0);
		label1.setForeground(color1);
		//label1.setForeground(color1);
		label1.setBackground(Color.WHITE);
		//label1.setOpaque(true);
		
		JLabel label2 = new JLabel("Date: 15 May, 2024");
		label2.setBounds(550,200,300,200);
		panel.add(label2);
		background.add(label2);
		f2 = new Font("Cambria", Font.BOLD, 25);
		label2.setFont(f2);
		color1= new Color(255,200,14);
		label2.setForeground(color1);

		JLabel label3 = new JLabel("Registration deadline:14 May,2024");
		label3.setBounds(550,240,450,200);
		panel.add(label3);
		background.add(label3);
		f2 = new Font("Cambria", Font.BOLD, 25);
		label3.setFont(f2);
		color1= new Color(255,200,14);
		label3.setForeground(color1);

       JLabel label4= new JLabel("Venue: AIUB premises");
		label4.setBounds(550,280,450,200);
		panel.add(label4);
		background.add(label4);
		f2 = new Font("Cambria", Font.BOLD, 25);
		label4.setFont(f2);
		color1= new Color(255,200,14);
		label4.setForeground(color1);
		
	  bt = new JButton("NEXT");
		bt.setBounds(750,500,100,40);
		background.add(bt);
		color2= new Color(137,242,246);
	  bt.setBackground(color2);
		bt.setForeground(Color.BLACK);
		//bt.addMouseListener(this);
		bt.addActionListener(this);
	
	  bt1 = new JButton("EXIT");
		bt1.setBounds(150,500,100,40);
		background.add(bt1);
		color2= new Color(137,242,246);
	  bt1.setBackground(color2);
		bt1.setForeground(Color.BLACK);
		bt1.addActionListener(this);
	
	super.add(panel);
}

    public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me){}
		public void mouseExited(MouseEvent me){}

public void actionPerformed(ActionEvent me) 
	{ 
		if(me.getSource() == bt1) //if bt1 (Exit) button is clicked
		{
			System.exit(0);
		}
	else if(me.getSource() == bt) //if bt (Go) button is clicked
		{
			About obj1 = new About();
			obj1.setVisible(true);
			this.setVisible(false);
		}
		
	}
}
