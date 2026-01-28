package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Frame1 extends JFrame implements MouseListener,ActionListener

{  JLabel mlabel,plabel,imglabel;
   JTextField mtextfield;
   JPasswordField passf;
   JButton b1,b2;
   Color myColor;
	JPanel panel;
	ImageIcon img;
	
	
	
	
	public Frame1()
	{ super ("online book store");
	  this.setSize(1200,600);
	 
	 
	  panel=new JPanel();
	  panel.setLayout(null);
	  
	

      mlabel=new JLabel("E-mail: ");
	  mlabel.setBounds(300,200,100,50);
	  mlabel.setFont(new Font("Elephent", Font.PLAIN, 25));
	  panel.add(mlabel);

      mtextfield= new JTextField();
	  mtextfield.setBounds(450,200,150,50);
	  
	  panel.add(mtextfield);
	  
	  plabel=new JLabel("Password: ");
	  plabel.setBounds(300,300,200,50);
	  plabel.setFont(new Font("Elephent", Font.PLAIN, 25));
	  panel.add(plabel);
	  
	  
	  passf=new JPasswordField();
	  passf.setBounds( 450,300,150,50);
	  passf.setEchoChar('*');
	  panel.add(passf);
	  
	  
	  
	  b1=new JButton("Sign in");
	  b1.setBounds(500,400,80,30);
	  b1.addMouseListener(this);
	  b1.addActionListener(this);
	  b1.setFont(new Font("Bahnschrit SemiBold", Font.PLAIN, 15));
	  panel.add(b1);
      
      b2=new JButton("Sign up");
      b2.setBounds(600,400,100,30);
	  b2.setBackground(Color.WHITE);
	  b2.setForeground(Color.BLACK);
	  b2.addMouseListener(this);
	  b2.addActionListener(this);
	  b2.setFont(new Font("Bahnschrit SemiBold", Font.PLAIN, 15));
      panel.add(b2);	  
	
	  img=new ImageIcon("images/background.jpg");
	  imglabel=new JLabel(img);
	  imglabel.setBounds(0,0,1200,600);
	  panel.add(imglabel);
	
	  
	  
	  this.add(panel);
	  
	}
	
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me){
		
		if(me.getSource()==b1)
		{
			b1.setBackground(Color.WHITE);
		}
		else if(me.getSource()==b2)
		{ b2.setBackground(Color.WHITE);
		}
		else
		{
			
		}
		
		
		
	}
	
	
		
	
	public void mouseExited(MouseEvent me){
		
		if(me.getSource()==b1)
		{
			b1.setBackground(Color.BLUE);
		}
		else if(me.getSource()==b2)
		{ b2.setBackground(Color.BLUE);
		
		}
		else
		{
		}
			
		
		
	}
   

    public void actionPerformed(ActionEvent ae) {  
	
	String command=ae.getActionCommand();
	String s1="",s2="",s4="",s5="";
	String s3=mtextfield.getText();
	String s6=passf.getText();
	
	Account a1=new Account(s1,s2,s3,s4,s5,s6);
	
	if(b1.getText().equals(command))
	{
		if (s3.isEmpty() || s6.isEmpty())
		{
			JOptionPane.showMessageDialog(null,"fill up the information");
		}
		else if(a1.getAccount(s3,s6)==true)
		{ 
	
			Home h1=new Home();
			h1.setVisible(true);
			this.setVisible(false);
		}
		else
		{
			JOptionPane.showMessageDialog(null,"Incorrect");
		}
	}
	
	else if(b2.getText().equals(command))
	{ Registration r=new Registration();
      r.setVisible(true);
	  this.setVisible(false);
	}
	}
	
	
	
}