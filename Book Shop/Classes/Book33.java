package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Book33 extends JFrame implements ActionListener
{ JPanel panel;
  JButton b1,nextbtn,backbtn; 
  JLabel l1,l2,imgl,imgl2;
  JComboBox cb;
  ImageIcon img,img2;
  Color myColor;


 public Book33()
 { super("Trishna");
   this.setSize(800,600);
   myColor=new Color(255,248,220);
   
   panel=new JPanel();
   panel.setLayout(null);
   panel.setBackground(myColor);
	
   l2=new JLabel("Trishna by Zahir Raihan");
   l2.setBounds(10,10,450,50);
   l2.setFont(new Font("Arial", Font.PLAIN, 20));
   panel.add(l2);
   
    img=new ImageIcon("images/trishna.jpg");
   imgl=new JLabel(img);
   imgl.setBounds(150,0,400,300);
   panel.add(imgl);
   
   
   
   b1=new JButton("Add to cart");
   b1.setBounds(250,340,200,35);
   b1.addActionListener(this);
   b1.setFont(new Font("Arial", Font.PLAIN, 20));
   panel.add(b1);
   
   l1=new JLabel("Quantity");
   l1.setBounds(500,340,100,50);
   l1.setFont(new Font("Arial", Font.PLAIN, 20));
   panel.add(l1);
   
   String quantity[]={"1","2","3","4","5","6","7","8","9","10"};
   cb=new JComboBox(quantity);
   cb.setBounds(580,340,100,50);
   panel.add(cb);
	  
   nextbtn=new JButton("Next");
   nextbtn.setBounds(250,420,100,35);
   nextbtn.addActionListener(this);
   nextbtn.setFont(new Font("Arial", Font.PLAIN, 20));
   panel.add(nextbtn);
   
      backbtn=new JButton("Back");
   backbtn.setBounds(250,480,100,35);
   backbtn.addActionListener(this);
   backbtn.setFont(new Font("Arial", Font.PLAIN, 20));
   panel.add(backbtn);
	  
	  
	 img2=new ImageIcon("images/trishna2.jpg");
   imgl2=new JLabel(img2);
   imgl2.setBounds(680,0,700,700);
   panel.add(imgl2);  
	  
	  
	  
	  
	  
	 this.add(panel);
 }
  public void actionPerformed(ActionEvent ae)
	{
		String command=ae.getActionCommand();
	 
	  if(b1.getText().equals(command))
	  
      { JOptionPane.showMessageDialog(this,"Book Added to Cart");
		  }
		  else if(nextbtn.getText().equals(command)) 
  
	          { Payment p=new Payment();
                 p.setVisible(true);
		         this.setVisible(false);
	           }
	  
	   else if (backbtn.getText().equals(command))
		{ Writer5 w5=new Writer5();
	      w5.setVisible(true);
		  this.setVisible(false);
		}
   }
}