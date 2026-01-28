package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener
{
	JLabel l1,imgl,l2;
	JPanel panel;
	JButton i1,i2,i3,i4,b3,b4;
	
	JComboBox combo;
	Color myColor;
	ImageIcon img;
	
	public Home()
	{
		super("Home Page");
		this.setSize(1000,800);
		
	   myColor=new Color(255,248,220);
		
		panel=new JPanel();
		panel.setLayout(null);
		panel.setBackground(myColor);
		
		
		l1=new JLabel("Wellcome to our book shop!!");
		l1.setBounds(100,50,500,50);
		l1.setFont(new Font("Arial BLACK", Font.BOLD, 30)); 
		panel.add(l1);
		
		
		
		
		img=new ImageIcon("images/home.jpg");
        imgl=new JLabel(img);
        imgl.setBounds(450,20,500,600);
        panel.add(imgl);
		
		
		i1=new JButton("Catagory");
		i1.setBounds(80,200,150,50);
		i1.addActionListener(this);
		i1.setFont(new Font("Calibri", Font.BOLD, 20)); 
		panel.add(i1);
		
		i2=new JButton("Writer");
		i2.setBounds(80,300,150,50);
		i2.addActionListener(this);
		i2.setFont(new Font("Calibri", Font.BOLD, 20));
		panel.add(i2);
		
		i3=new JButton("Publication");
		i3.setBounds(80,400,150,50);
		i3.setFont(new Font("Calibri", Font.BOLD, 20));
		i3.addActionListener(this);
		panel.add(i3);
		
		i4=new JButton("Stationary");
		i4.setBounds(80,500,150,50);
		i4.addActionListener(this);
		i4.setFont(new Font("Calibri", Font.BOLD, 20));
		panel.add(i4);
		

        b4=new JButton("Back");
		b4.setBounds(350,550,100,50);
		b4.addActionListener(this);
		b4.setFont(new Font("Calibri", Font.BOLD, 20));
		panel.add(b4);
		
		
		
		this.add(panel);
	}
	public void actionPerformed(ActionEvent ae)
	
	{  
		String command=ae.getActionCommand();
		
		 
	     if(i1.getText().equals(command))
		 {
	
	      Catagory c=new Catagory();
	      c.setVisible(true);
		  this.setVisible(false);
		}
		else if(i2.getText().equals(command))
		{ Writer w=new Writer();
	      w.setVisible(true);
		  this.setVisible(false);
		}
		else if(i3.getText().equals(command))
		{ Publication p=new Publication();
	      p.setVisible(true);
		  this.setVisible(false);
		}
		else if(i4.getText().equals(command))
		{ Stationaryiteam s=new Stationaryiteam();
	      s.setVisible(true);
		  this.setVisible(false);
		}
	
		
		else if(b4.getText().equals(command))
		{
			Frame1 f1=new Frame1();
			f1.setVisible(true);
			this.setVisible(false);
		}
		
		
	}
}