package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Publication1 extends JFrame implements ActionListener
{
	JPanel panel;
	JLabel l1,imgl1,l2,imgl2,l3,imgl3;
	ImageIcon img1,img2,img3;
	JButton nextbtn,backbtn,b1,p1,b2,p2,b3,p3;
	 Color myColor;
	
	public Publication1()
	{ super("Batighar");
	  this.setSize(1100,600);
	  myColor=new Color(255,248,220);
	  
	  panel=new JPanel();
	  panel.setLayout(null);
	  panel.setBackground(myColor);
	  
	  l1=new JLabel("Batighar Prokashin's Book List:");
	  l1.setBounds(10,10,450,50);
	  l1.setFont(new Font("Arial", Font.PLAIN, 30)); 
	  panel.add(l1);
	  
	  img1=new ImageIcon("images/balaka.jpg");
	  imgl1=new JLabel(img1);
	  imgl1.setBounds(5,100,300,250);
	  panel.add(imgl1);
	  
	  b1=new JButton("Balaka ");
	  b1.setBounds(50,400,150,35);
	  b1.addActionListener(this);
	  b1.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b1);
	  
	  p1=new JButton("Price: 520 BDT");
	  p1.setBounds(50,450,150,25);
	  p1.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(p1);
	  
	  img2=new ImageIcon("images/sanchayita.jpg");
	  imgl2=new JLabel(img2);
	  imgl2.setBounds(350,100,300,280);
	  panel.add(imgl2);
	  
	  b2=new JButton("Sanchayita");
	  b2.setBounds(400,400,150,35);
	  b2.addActionListener(this);
	  b2.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b2);
	  
	  p2=new JButton("Price: 580 BDT");
	  p2.setBounds(400,450,150,25);
	  p2.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(p2);
	  
	  img3=new ImageIcon("images/310am.jpg");
	  imgl3=new JLabel(img3);
	  imgl3.setBounds(700,100,350,280);
	  panel.add(imgl3);
	  
	  b3=new JButton("3:10 AM");
	  b3.setBounds(760,400,150,35);
	  b3.addActionListener(this);
	  b3.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b3);
	  
	   p3=new JButton("Price:450 BDT");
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
	{ Book37 bk1=new Book37();
     bk1.setVisible(true);
	 this.setVisible(false);
	}
	else if(b2.getText().equals(command))
	{ Book38 bk2=new Book38();
     bk2.setVisible(true);
	 this.setVisible(false); 
	}
	else if(b3.getText().equals(command))
	{ Book39 bk3=new Book39();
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