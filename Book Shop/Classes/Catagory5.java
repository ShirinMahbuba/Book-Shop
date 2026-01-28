package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Catagory5 extends JFrame  implements ActionListener
{ JPanel panel;
  JButton bk1,bk2,bk3,b1,b2,b3,backbtn;
  JLabel l1,imgl1,imgl2,imgl3;
  ImageIcon img1,img2,img3;
  Color myColor;


public Catagory5()
{
	super("Children's Book");
  this.setSize(1200,800);
  myColor=new Color(255,248,220);

  panel=new JPanel();
  panel.setLayout(null);
  panel.setBackground(myColor);
  
  bk1=new JButton("Corduroy by  Don Freeman");
  bk1.setBounds(60,400,300,35);
  bk1.addActionListener(this);
   bk1.setFont(new Font("Arial ", Font.BOLD,13));
  panel.add(bk1);
  
  b1=new JButton("Price: 650 BDT");
 b1.setBounds(60,450,200,35);
  b1.setFont(new Font("Arial ", Font.BOLD,13));
 panel.add(b1);
 
 img1=new ImageIcon("images/corduroy.jpg");
 imgl1=new JLabel(img1);
 imgl1.setBounds(0,0,400,400);
 panel.add(imgl1);

  bk2=new JButton("Anko Vaiya by Chamak Hasan");
 bk2.setBounds(400,400,250,35);
 bk2.addActionListener(this);
  bk2.setFont(new Font("Arial ", Font.BOLD,13));
 panel.add(bk2);
 
 b2=new JButton("Price:890 BDT");
 b2.setBounds(400,450,200,35);
  b2.setFont(new Font("Arial ", Font.BOLD,13));
 panel.add(b2);
 
 img2=new ImageIcon("images/anko.jpg");
 imgl2=new JLabel(img2);
 imgl2.setBounds(350,10,400,400);
 panel.add(imgl2);
 
  bk3=new JButton("Bugabuga by Muhammed Zafar Iqbal");
 bk3.setBounds(750,400,250,35);
 bk3.addActionListener(this);
 bk3.setFont(new Font("Arial ", Font.BOLD,13));
 panel.add(bk3);
 
 b3=new JButton("Price: 450 BDT");
 b3.setBounds(750,450,200,35);
  b3.setFont(new Font("Arial ", Font.BOLD,13));
 panel.add(b3);
 
 
 img3=new ImageIcon("images/bugabuga.jpg");
 imgl3=new JLabel(img3);
 imgl3.setBounds(700,10,400,400);
 panel.add(imgl3);
 
 backbtn=new JButton("Back");
 backbtn.setBounds(850,550,100,50);
 backbtn.addActionListener(this);
  backbtn.setFont(new Font("Arial ", Font.BOLD,13));
 panel.add(backbtn);

 this.add(panel);
}
public void actionPerformed(ActionEvent ae)
{ 
 
  String command=ae.getActionCommand();
  if(bk1.getText().equals(command))
  { Book13 bk1=new Book13();
    bk1.setVisible(true);
	this.setVisible(false);
  }
  else if(bk2.getText().equals(command))
  { Book14 bk2=new Book14();
    bk2.setVisible(true);
	this.setVisible(false);
  }
  else if(bk3.getText().equals(command))
  { Book15 bk3=new Book15();
    bk3.setVisible(true);
	this.setVisible(false);
  }
  
  else if(backbtn.getText().equals(command))
  { Catagory c=new Catagory();
    c.setVisible(true);
	this.setVisible(false);
  }
}
}