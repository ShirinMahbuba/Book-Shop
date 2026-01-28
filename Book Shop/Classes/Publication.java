package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Publication extends JFrame implements ActionListener
{ JPanel panel;
  JButton b1,b2,b3,backbtn;
  JLabel l1,imgl1,l2,imgl2,l3,imgl3;
  ImageIcon img1,img2,img3;
  Color myColor;
public Publication()
{ super("Publication");
  this.setSize(1100,600);
  myColor=new Color(255,248,220);
  
  panel=new JPanel();
  panel.setLayout(null);
  panel.setBackground(myColor);
  
  
  l1=new JLabel("Publication's List:");
  l1.setBounds(10,10,350,35);
  l1.setFont(new Font("Arial", Font.PLAIN, 25));
  panel.add(l1);
  
  img1=new ImageIcon("images/batighar.jpg");
  imgl1=new JLabel(img1);
  imgl1.setBounds(60,80,250,250);
  panel.add(imgl1);
  
  
  b1=new JButton("Batighar Prokashoni");
  b1.setBounds(60,350,200,35);
  b1.addActionListener(this);
  b1.setFont(new Font("Arial ", Font.BOLD,13));
  panel.add(b1);
  
  img2=new ImageIcon("images/bishowsahitto.jpg");
  imgl2=new JLabel(img2);
  imgl2.setBounds(400,80,250,250);
  panel.add(imgl2);
  
  b2=new JButton("Bishow Sahitto Kendro");
  b2.setBounds(400,350,200,35);
  b2.addActionListener(this);
  b2.setFont(new Font("Arial ", Font.BOLD,13));
  panel.add(b2);
  
  img3=new ImageIcon("images/onno.jpg");
  imgl3=new JLabel(img3);
  imgl3.setBounds(750,80,250,250);
  panel.add(imgl3);
  
  b3=new JButton("Anyaprokash Prokashoni");
  b3.setBounds(750,350,200,35);
  b3.addActionListener(this);
  b3.setFont(new Font("Arial ", Font.BOLD,13));
  panel.add(b3);
  
  
  backbtn=new JButton("Back");
  backbtn.setBounds(800,500,100,50);
  backbtn.addActionListener(this);
  panel.add(backbtn);
  
  
  
  this.add(panel);
}
public void actionPerformed(ActionEvent ae)
{ 
    String command=ae.getActionCommand();
	
	if(b1.getText().equals(command))
	{ Publication1 p1=new Publication1();
      p1.setVisible(true);
	  this.setVisible(false);
	
	}
	else if(b2.getText().equals(command))
	{ Publication2 p2=new Publication2();
      p2.setVisible(true);
	  this.setVisible(false);
	}
	else if(b3.getText().equals(command))
	{ Publication3 p3=new Publication3();
      p3.setVisible(true);
	  this.setVisible(false);
	}
	
	
	else if(backbtn.getText().equals(command))
	{ Home h1=new Home();
     h1.setVisible(true);
	 this.setVisible(false);
	}
}
}
	
	
	
	
	
	
	
	

  