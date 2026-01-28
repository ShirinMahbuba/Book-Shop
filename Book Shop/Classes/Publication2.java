package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Publication2 extends JFrame implements ActionListener
{
	JPanel panel;
	JLabel l1,imgl1,l2,imgl2,l3,imgl3;
	ImageIcon img1,img2,img3;
	JButton nextbtn,backbtn,b1,p1,b2,p2,b3,p3;
	Color myColor;
	
	public Publication2()
	{ super("Bishow Sahitto Kendro");
	  this.setSize(1100,600);
	  myColor=new Color(255,248,220);
	  
	  panel=new JPanel();
	  panel.setLayout(null);
	  panel.setBackground(myColor);
	  
	  l1=new JLabel("Bishow Sahitto Kendro's Book List:");
	  l1.setBounds(10,10,530,50);
	  l1.setFont(new Font("Arial", Font.PLAIN, 30)); 
	  panel.add(l1);
	  
	  
	  img1=new ImageIcon("images/ruposhi.jpg");
	  imgl1=new JLabel(img1);
	  imgl1.setBounds(5,100,300,250);
	  panel.add(imgl1);
	  
	  b1=new JButton("Ruposhi Bangla ");
	  b1.setBounds(50,400,150,35);
	  b1.addActionListener(this);
	  b1.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b1);
	  
	  p1=new JButton("Price: 420 BDT");
	  p1.setBounds(50,450,150,25);
	  p1.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(p1);
	  
	  
	  img2=new ImageIcon("images/bangladeshmujtoba.jpg");
	  imgl2=new JLabel(img2);
	  imgl2.setBounds(350,100,300,280);
	  panel.add(imgl2);
	  
	   b2=new JButton("Bangladesh");
	  b2.setBounds(400,400,150,35);
	  b2.addActionListener(this);
	  b2.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b2);
	  
	  p2=new JButton("Price: 380 BDT");
	  p2.setBounds(400,450,150,25);
	  p2.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(p2);
	  
	  img3=new ImageIcon("images/hitler.jpg");
	  imgl3=new JLabel(img3);
	  imgl3.setBounds(700,100,350,280);
	  panel.add(imgl3);
	  
	  b3=new JButton("Hitler");
	  b3.setBounds(760,400,150,35);
	  b3.addActionListener(this);
	  b3.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b3);
	  
	   p3=new JButton("Price:290 BDT");
	  p3.setBounds(760,450,150,25);
	  p3.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(p3);
	  
	  backbtn=new JButton("Back");
	  backbtn.setBounds(900,500,150,45);
	  backbtn.addActionListener(this);
	  backbtn.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(backbtn);
	  
	  this.add(panel);
	}
	public void actionPerformed(ActionEvent ae)
	{ String command=ae.getActionCommand();
	
	if(b1.getText().equals(command))
	{ Book40 bk1=new Book40();
     bk1.setVisible(true);
	 this.setVisible(false);
	}
	else if(b2.getText().equals(command))
	{ Book41 bk2=new Book41();
     bk2.setVisible(true);
	 this.setVisible(false); 
	}
	else if(b3.getText().equals(command))
	{ Book42 bk3=new Book42();
     bk3.setVisible(true);
	 this.setVisible(false); 
	}
else if (backbtn.getText().equals(command))
	{ Publication p=new Publication();
      p.setVisible(true);
	  this.setVisible(false);
	  
	}
	}
}
	  