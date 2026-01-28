package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import java.awt.event.*;

public class Stationaryiteam extends JFrame implements ActionListener
{ 
JPanel panel;
Color myColor;
JCheckBox r1, r2, r3;
JButton b1,b2;
 JLabel imgl1;
ImageIcon img1;

	
   
  public Stationaryiteam ()
{ 
super("Stationaryiteam");
  this.setSize(1100,600);
  myColor = new Color( 240,248,250  );
  
  panel=new JPanel();
  panel.setLayout(null);
  panel.setBackground(myColor);
  
  
  
   img1=new ImageIcon( "images/Stationarybackgrund.jpg");
	imgl1=new JLabel(img1);
	 imgl1.setBounds(0,0,561,900);
		panel.add(imgl1);
  
  

		r1 = new JCheckBox("Clip Board,Pencil Box & Desk Pencil Pen Holder");
		r1.setBounds(600, 300, 400, 35);
		panel.add(r1);
		r2 = new JCheckBox("Eraser,Sharpener & Diary");
		r2.setBounds(600, 340, 200, 35);
		panel.add(r2);

		r3 = new JCheckBox("Pen & Pencil");
		r3.setBounds(600, 380, 200, 35);
		panel.add(r3);

		
		

		b1 = new JButton("Next");
		b1.setBounds(600, 550, 100, 30);
		b1.addActionListener(this);
		panel.add(b1);

		b2 = new JButton("Back");
		b2.setBounds(740, 550, 100, 30);
		
		b2.addActionListener(this);
		panel.add(b2);

		this.add(panel);
	}
	public void actionPerformed(ActionEvent ae)
	{
	String command=ae.getActionCommand();
	
	if(b1.getText().equals(command))
	
		{  if(r1.isSelected())
			{
			Stationaryiteam1 q1=new Stationaryiteam1();
		  q1.setVisible(true);
		  this.setVisible(false); 
		
		}
		
		else if(r2.isSelected())
			{
				Stationaryiteam2 q2=new Stationaryiteam2();
		  q2.setVisible(true);
		  this.setVisible(false); 
		}
		else if(r3.isSelected())
			{
				Stationaryiteam3 q3=new Stationaryiteam3();
		  q3.setVisible(true);
		  this.setVisible(false); 
		}
			
		}
			
			else if(b2.getText().equals(command))
			{
			Home h1=new Home();
			h1.setVisible(true);
			this.setVisible(false);
			
		}
		

	}
}


