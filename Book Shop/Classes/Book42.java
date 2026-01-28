package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Book42 extends JFrame implements ActionListener
{ JPanel panel;
  JButton b1,nextbtn,backbtn; 
  JLabel l,l1,imgl;
  JComboBox cb;
  ImageIcon img;


 public Book42()
 { super("Hitler");
   this.setSize(800,600);
   
   panel=new JPanel();
   panel.setLayout(null);
   
   l=new JLabel("Hitler by Syed Mujaba Ali");
   l.setBounds(10,10,450,50);
   l.setFont(new Font("Arial", Font.PLAIN, 20));
   panel.add(l);
   
   
   img=new ImageIcon("images/hitler.jpg");
   imgl=new JLabel(img);
   imgl.setBounds(150,0,400,300);
   panel.add(imgl);
   
   
   
   b1=new JButton("Buy Now");
   b1.setBounds(200,340,100,35);
   b1.addActionListener(this);
   panel.add(b1);
   
   l1=new JLabel("Quantity");
   l1.setBounds(400,340,100,50);
   panel.add(l1);
   
   String quantity[]={"1","2","3","4","5","6","7","8","9","10"};
   cb=new JComboBox(quantity);
   cb.setBounds(450,340,100,50);
   panel.add(cb);
   
   nextbtn=new JButton("Next");
   nextbtn.setBounds(200,420,100,35);
   nextbtn.addActionListener(this);
   panel.add(nextbtn);
   backbtn=new JButton("Back");
   backbtn.setBounds(400,420,100,35);
   backbtn.addActionListener(this);
   panel.add(backbtn);
   
   this.add(panel);
 }   
 public void actionPerformed(ActionEvent ae)
	{
		String command=ae.getActionCommand();
	 
	  if(b1.getText().equals(command))
	  
	          { Payment p=new Payment();
                 p.setVisible(true);
		         this.setVisible(false);
	           }
	  
	   else if (backbtn.getText().equals(command))
		{ Publication2 p2=new Publication2();
	      p2.setVisible(true);
		  this.setVisible(false);
		}
   }
} 