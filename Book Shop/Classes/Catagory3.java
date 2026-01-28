package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import java.awt.event.*;

public class Catagory3 extends JFrame implements ActionListener
{
	JPanel panel;
	Color myColor;
	JButton bk1,bk2,bk3,b1,b2,b3,backbtn;
	JLabel l1,imgl1,imgl2,imgl3;
	ImageIcon img1,img2,img3;
	
	
	public Catagory3()
	{
		super("Novel");
	  this.setSize(1200,800);
	 myColor = new Color(240,248,250);
	 
	 
	 panel=new JPanel();
	 panel.setLayout(null);
	 panel.setBackground(myColor);
	 
	 bk1=new JButton("Pather Panchali");
	 bk1.setBounds(60,400,200,35);
     bk1.addActionListener(this);
	 panel.add(bk1);
	 
	
		b1=new JButton("price 500tk");
	    b1.setBounds(60, 450, 200, 35);
		panel.add(b1);
		
		img1=new ImageIcon(  "images/Patherpachali.jpg" );
		imgl1=new JLabel(img1);
		imgl1.setBounds(50,80,220,310);
		panel.add(imgl1);
		
		

		
	
		bk2=new JButton("Shonkhonil Karagar");
		bk2.setBounds(380,400,200,35);
		bk2.addActionListener(this);
		panel.add(bk2);
	 
	 
		b2=new JButton("price 1500tk");
	    b2.setBounds(380, 450, 200, 35);
		panel.add(b2);
		
		img2=new ImageIcon( "images/Shngkhonilkaragar.jpg");
		imgl2=new JLabel(img2);
		imgl2.setBounds(380,90,210,302);
		panel.add(imgl2);
		
		
		
		bk3=new JButton("Jane Eyre Charlotte Brontë");
	    bk3.setBounds(700,400,250,35);
		bk3.addActionListener(this);
		panel.add(bk3);
		
		b3=new JButton("price 1500tk");
	    b3.setBounds(700, 450, 200, 35);
		panel.add(b3);

		img3=new ImageIcon("images/janeeyre.jpg" );
		imgl3=new JLabel(img3);
		imgl3.setBounds(700,90,200,310);
		panel.add(imgl3);
		
		
        
		
		
		backbtn=new JButton("Back");
		backbtn.setBounds(850,550,100,50);
	    backbtn.addActionListener(this);
		panel.add(backbtn);
		
		this.add(panel);
	}
	public void actionPerformed(ActionEvent ae)
	{
	String command=ae.getActionCommand();
		if(bk1.getText().equals(command))
		{
			Book7 d7=new Book7();
			d7.setVisible(true);
			this.setVisible(false);
		}
		else if(bk2.getText().equals(command))
		{
			Book8 d8=new Book8();
			d8.setVisible(true);
			this.setVisible(false);
		}
		
		else if(bk3.getText().equals(command))
		{
			Book9 d9=new Book9();
			d9.setVisible(true);
			this.setVisible(false);
		}
		
		else if(backbtn.getText().equals(command))
		{
			Catagory c=new Catagory();
			c.setVisible(true);
			this.setVisible(false);
			
		}
		
		
		
	}
	
		
		
		
	
	}
	
	
		
		
		
	
	
	
