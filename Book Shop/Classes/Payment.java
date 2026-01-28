package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Payment extends JFrame implements ActionListener
{    JPanel panel;
     JButton b1,b2;
     JLabel l1,l2,l3,l4;
     JTextField t1,t2,t3,t4;

public Payment()
{   super("Payment");
    this.setSize(800,600);
  
     panel=new JPanel();
     panel.setLayout(null);

     b1=new JButton("Pay");
	 b1.setBounds(250,300,100,35);
	 b1.addActionListener(this);
	 panel.add(b1);

     
     l1=new JLabel("Card number");
	 l1.setBounds(150,100,150,35);
	 panel.add(l1);
	 
	 t1=new JTextField();
	 t1.setBounds(250,100,150,25);
	 panel.add(t1);
	 
	 l2=new JLabel("Name on card");
	 l2.setBounds(150,150,100,35);
	 panel.add(l2);
	 
	 t2=new JTextField();
	 t2.setBounds(250,150,150,25);
	 panel.add(t2);
	 
	 l3=new JLabel("Address");
	 l3.setBounds(150,200,100,35);
	 panel.add(l3);
	 
	 t3=new JTextField();
	 t3.setBounds(250,200,150,25);
	 panel.add(t3);
	 
	
	 b2=new JButton("Exit");
	 b2.setBounds(450,300,100,35);
	 b2.addActionListener(this);
	 panel.add(b2);
	 
	 
	 this.add(panel);
}
    public void actionPerformed(ActionEvent ae)
	{   String command=ae.getActionCommand();  
	
	
	
	if(b1.getText().equals(command))
	{   if(t1.getText().equals("") ||t2.getText().equals("")||t3.getText().equals(""))
		{ 
             JOptionPane.showMessageDialog(null," You need to give all information");   
		}
	
       else 
	   { 
            JOptionPane.showMessageDialog(null,"Payment Complete, Thank You");       
			
	   }
	   
	}
	   else if(b2.getText().equals(command))
	   { System.exit(0);
	   }
	   
	}
}