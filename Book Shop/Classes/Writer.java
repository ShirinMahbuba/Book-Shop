package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Writer extends JFrame implements ActionListener
{
	JPanel panel;
	JButton b1,b2,b3,b4,b5,b6,backbtn;
	JLabel imgl1,imgl2,imgl3,imgl4,imgl5,imgl6;
	ImageIcon img1,img2,img3,img4,img5,img6;
	Color myColor;
	
	
	
	public Writer()
	{ super("Writer");
	  this.setSize(1200,1000);
	  myColor=new Color(255,248,220);
	  
	  panel=new JPanel();
	  panel.setLayout(null);
	  panel.setBackground(myColor);
	  
	 img1=new ImageIcon("images/humayun.jpg");
     imgl1=new JLabel(img1);
     imgl1.setBounds(0,20,350,200);
     panel.add(imgl1);	 
	  
	  
      b1=new JButton("Humayun Ahmed");
	  b1.setBounds(350,100,150,50);
	  b1.addActionListener(this);
	  b1.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b1);
	  
	  img2=new ImageIcon("images/satyajit.jpg");
	  imgl2=new JLabel(img2);
	  imgl2.setBounds(0,220,350,200);
	  panel.add(imgl2);
	  
	  b2=new JButton("Satyajit Roy");
	  b2.setBounds(350,300,150,50);
	  b2.addActionListener(this);
	  b2.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b2);
	  
	  img3=new ImageIcon("images/zafar.jpg");
	  imgl3=new JLabel(img3);
	  imgl3.setBounds(0,430,350,200);
	  panel.add(imgl3);
	  
	  b3=new JButton("Muhammed Zafar Iqbal");
	  b3.setBounds(350,500,180,50);
	  b3.addActionListener(this);
	  b3.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b3);
	  
	  img4=new ImageIcon("images/rabindranath.jpg");
	  imgl4=new JLabel(img4);
	  imgl4.setBounds(550,10,350,200);
	  panel.add(imgl4);
	  
	  
	  b4=new JButton("Rabindranath Tagore");
	  b4.setBounds(900,100,180,50);
	  b4.addActionListener(this);
	  b4.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b4);
	  
	  img5=new ImageIcon("images/zahir.jpg");
	  imgl5=new JLabel(img5);
	  imgl5.setBounds(590,220,280,200);
	  panel.add(imgl5);
	  
	  b5=new JButton("Zahir Raihan");
	  b5.setBounds(900,300,150,50);
	  b5.addActionListener(this);
	  b5.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b5);
	  
	  img6=new ImageIcon("images/jibanananda.jpg");
	  imgl6=new JLabel(img6);
	  imgl6.setBounds(590,450,200,150);
	  panel.add(imgl6);
	  
	  b6=new JButton("Jibanananda Das");
	  b6.setBounds(900,500,150,50);
	  b6.addActionListener(this);
	  b6.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(b6);
	  
	  backbtn=new JButton("Back");
	  backbtn.setBounds(1000,600,100,40);
	  backbtn.addActionListener(this);
	  backbtn.setFont(new Font("Arial ", Font.BOLD,13));
	  panel.add(backbtn);
	  
	  
	  
	  this.add(panel);
	}
	
	public void actionPerformed(ActionEvent ae){
		
		String command=ae.getActionCommand();
		
		if(b1.getText().equals(command))
		{ Writer1 w1=new Writer1();
	      w1.setVisible(true);
		  this.setVisible(false);
		}
		else if(b2.getText().equals(command))
		{
		  Writer2 w2=new Writer2();
	      w2.setVisible(true);
		  this.setVisible(false);
		}
		else if(b3.getText().equals(command))
		{
			Writer3 w3=new Writer3();
	      w3.setVisible(true);
		  this.setVisible(false);
		}
		else if(b4.getText().equals(command))
		{ Writer4 w4=new Writer4();
	      w4.setVisible(true);
		  this.setVisible(false);
		}
		else if(b5.getText().equals(command))
		{ Writer5 w5=new Writer5();
	      w5.setVisible(true);
		  this.setVisible(false);
		}
		else if(b6.getText().equals(command))
		{ Writer6 w6=new Writer6();
	      w6.setVisible(true);
		  this.setVisible(false);
		}
	
	else if(backbtn.getText().equals(command))
	{ Home h1=new Home();
	  h1.setVisible(true);
	  this.setVisible(false);
	}
	}
}
 
 
	