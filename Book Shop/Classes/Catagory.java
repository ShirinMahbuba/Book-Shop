package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Catagory extends JFrame implements ActionListener
{
	JPanel panel;
	Color myColor;
	ImageIcon img;
	JLabel imgl;
	JCheckBox r1,r2,r3,r4,r5,r6;
	JButton b1,b2;
	
	public Catagory()
	{ super("Catagory");
	  this.setSize(1000,800);
	  myColor=new Color(210,180,140);
	 
	  
	  panel=new JPanel();
	  panel.setLayout(null);
	  panel.setBackground(myColor);
	 
	 
	 
	  r1=new JCheckBox("Science Fiction");
	  r1.setBounds(60,50,150,35);
	  panel.add(r1);
	  
	  r2=new JCheckBox("Islamic Book");
	  r2.setBounds(60,100,150,35);
	  panel.add(r2);
	  
	  r3=new JCheckBox("Novel");
	  r3.setBounds(60,150,150,35);
	  panel.add(r3);
	  
	  r4=new JCheckBox("History");
	  r4.setBounds(60,200,150,35);
	  panel.add(r4);
	  
	 
	  r5=new JCheckBox("Children's Book");
	  r5.setBounds(60,250,150,35);
	  panel.add(r5);
	  
	  r6=new JCheckBox("Thriller");
	  r6.setBounds(60,300,100,35);
	  panel.add(r6);
	  
	 
	  
	  b1=new JButton("Next");
	  b1.setBounds(60,450,100,30);
	  b1.addActionListener(this);
	  panel.add(b1);
	  
	  b2=new JButton("Back");
	  b2.setBounds(200,450,100,30);
	  b2.addActionListener(this);
	  panel.add(b2);
	  
	  img=new ImageIcon("images/catagory.jpg");
	  imgl=new JLabel(img);
	  imgl.setBounds(0,0,1000,800);
	  panel.add(imgl);
	  
	  this.add(panel);
	}
public void actionPerformed(ActionEvent ae)
{
	String command=ae.getActionCommand();
	
	
	
	 if(b1.getText().equals(command))
	{  if(r1.isSelected())
		{ Catagory1 c1=new Catagory1();
	  c1.setVisible(true);
	  this.setVisible(false); 
		}
		
		else if(r2.isSelected())
		{ Catagory2 c2=new Catagory2();
	      c2.setVisible(true);
		  this.setVisible(false);
		}
		
		
		else if(r3.isSelected())
		{ Catagory3 c3=new Catagory3();
	      c3.setVisible(true);
		  this.setVisible(false);
		}
		else if(r4.isSelected())
		{ Catagory4 c4=new Catagory4();
	      c4.setVisible(true);
		  this.setVisible(false);
		}
		else if(r5.isSelected())
		{ Catagory5 c5=new Catagory5();
	      c5.setVisible(true);
		  this.setVisible(false);
		}
		else if (r6.isSelected())
		{ Catagory6 c6=new Catagory6();
	      c6.setVisible(true);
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
	  