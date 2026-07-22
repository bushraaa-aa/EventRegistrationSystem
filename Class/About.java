package Class;
import java.lang.*;
import javax.swing.*;
import java.awt.*;                                //this package is used for coloring & font changing
import java.awt.event.*;                          //used for Interface (MouseListener, ActionListener)

public class About extends JFrame implements ActionListener
{
	private JLabel background,label1,label2,label3,label4,label5,label6,label7,label8,label9,label10,label11;
	private JPanel panel;
	private Color color1,color2;
	private ImageIcon img1,img2,img3,img4,img5;
	private JButton bt2,bt3,bt4,bt5;
    private Font f1,f2,f3;
	
public About()
	{
		
		super("About Page");
		
		super.setBounds(500,250,1000,600); 
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		super.setLocationRelativeTo(null);
		color1= new Color(255,153,204);
		f2 = new Font("Cambria", Font.BOLD, 25);
	
		panel = new JPanel();
		panel.setLayout(null);
		panel.setSize(1000,600);
		
		// set background image 
		ImageIcon img1 = new ImageIcon("Images/About.png");
	    background = new JLabel("", img1, JLabel.CENTER);
		background.setBounds(0,0,1000,600);
	    add(background);
	   
	    JLabel label1 = new JLabel("ABOUT");
		label1.setBounds(450,15,300,200);
		panel.add(label1);
		background.add(label1);
		f2 = new Font("Cambria", Font.BOLD, 25);
		label1.setFont(f2);
		color1= new Color(255,153,204);
		label1.setForeground(color1);
		
		JLabel label2 = new JLabel("Office Of Student Affairs presents AIUB CS Fest 2024 organized by AIUB Computer Club is not just an event;");
		label2.setBounds(10,80,1200,200);
		panel.add(label2);
		background.add(label2);
		f1 = new Font("Cambria", Font.BOLD,18);
		label2.setFont(f1);
		label2.setForeground(Color.WHITE);
		
		JLabel label3 = new JLabel("This festival is a testament to the club foundational goal: to create a nurturing ground where computer science ");
		label3.setBounds(10,120,1200,200);
		panel.add(label3);
		background.add(label3);
		f1 = new Font("Cambria", Font.BOLD,18);
		label3.setFont(f1);
		label3.setForeground(Color.WHITE);
		
		JLabel label4 = new JLabel("students can illuminate the world with technological innovations. Join us at Office Of Student Affairs presents ");
		label4.setBounds(10,160,1200,200);
		panel.add(label4);
		background.add(label4);
		f1 = new Font("Cambria", Font.BOLD,18);
		label4.setFont(f1);
		label4.setForeground(Color.WHITE);
		//Let’s stride forward on this path together, blending the wisdom of the experienced with the dynamism of the youth, and witnessing the impact they can make.
		
		JLabel label5 = new JLabel(" AIUB CS Fest 2024 organized by AIUB Computer Club and be a part of the change you wish to see. ");
		label5.setBounds(10,200,1200,200);
		panel.add(label5);
		background.add(label5);
		f1 = new Font("Cambria", Font.BOLD,18);
		label5.setFont(f1);
		label5.setForeground(Color.WHITE);
		
		JLabel label6 = new JLabel(" Let all stride forward on this path together, blending the wisdom of the experienced with the dynamism of ");
		label6.setBounds(10,240,1200,200);
		panel.add(label6);
		background.add(label6);
		f1 = new Font("Cambria", Font.BOLD,18);
		label6.setFont(f1);
		label6.setForeground(Color.WHITE);
		
		JLabel label7 = new JLabel("the youth, and witnessing the impact they can make. If you are interested please login as participant.");
		label7.setBounds(10,280,1200,200);
		panel.add(label7);
		background.add(label7);
		f1 = new Font("Cambria", Font.BOLD,18);
		label7.setFont(f1);
		label7.setForeground(Color.WHITE);
		
		img5 = new ImageIcon("Images/Arrow.png");
		label11 = new JLabel(img5);
		label11.setBounds(440,450, 100,40);
		panel.add(label11);
        background.add(label11);
		
		
		
		//Back button 
		bt2 = new JButton("BACK");
		bt2.setBounds(15,500,100,40);
		panel.add(bt2);
		background.add(bt2);
		f3 = new Font("Cambria", Font.BOLD, 20);
		bt2.setFont(f3);
		bt2.setBackground(color1);
		bt2.setForeground(Color.BLUE);
		bt2.addActionListener(this);
		
		
		//set exit button
		bt4 = new JButton("EXIT");
		bt4.setBounds(850,500,100,40);
		panel.add(bt4);
		background.add(bt4);
		f3 = new Font("Cambria", Font.BOLD, 20);
		bt4.setFont(f3);
		bt4.setBackground(color1);
		bt4.setForeground(Color.BLUE);
		bt4.addActionListener(this);
		
		
		
		img2 = new ImageIcon("Images/Osa.png");
		label8 = new JLabel(img2);
		label8.setBounds(0,0, 200,100);
		panel.add(label8);
        background.add(label8);
		
		img3 = new ImageIcon("Images/AIUB.png");
		label9 = new JLabel(img3);
		label9.setBounds(150,0, 200,100);
		panel.add(label9);
        background.add(label9);
		
		img4 = new ImageIcon("Images/Acc.png");
		label10 = new JLabel(img4);
		label10.setBounds(800,0, 200,100);
		panel.add(label10);
        background.add(label10);
		
		
		
		// set Next button
		bt3 = new JButton("User Login");
		bt3.setBounds(550,450,150,40);
		//panel.add(bt3);
		background.add(bt3);
		color2= new Color(255,153,204);
	    bt3.setBackground(color2);
		bt3.setForeground(Color.BLUE);
		//f1 = new Font("Cambria", Font.BOLD, 22);
		bt3.setFont(f3);
		//bt.addMouseListener(this);
		bt3.addActionListener(this);
		
		
		bt5 = new JButton("Admin Login");
		bt5.setBounds(260,450,170,40);
		//panel.add(bt5);
		background.add(bt5);
		color2= new Color(255,153,204);
	    bt5.setBackground(color2);
		bt5.setForeground(Color.BLUE);
		//f1 = new Font("Cambria", Font.BOLD, 22);
		bt5.setFont(f3);
		//bt.addMouseListener(this);
		bt5.addActionListener(this);
		
		super.add(panel);
	}

public void actionPerformed(ActionEvent ae) 
	{ 
		if(ae.getSource() == bt2) //if bt2 (Back) button is clicked
		{
			HomePage bj1 = new HomePage();
			bj1.setVisible(true);
			this.setVisible(false);
		}
		
		else if(ae.getSource() == bt3) //if bt3 (User) button is clicked
		{
			//String s1=text.getText();
			//String s2=passfield.getText();


			//JOptionPane.showMessageDialog(this,"Go to Login page");
			SignIn mj1 = new SignIn();
			mj1.setVisible(true);
			this.setVisible(false);
		}
		
		else if(ae.getSource() == bt4) //if bt4 (Exit) button is clicked
		{
			System.exit(0);
		}
		else if(ae.getSource() == bt5) //if bt4 (Admin) button is clicked
		{
			AdminPanel obj1 = new AdminPanel();
			obj1.setVisible(true);
			this.setVisible(false);
		}
		
	}
}
