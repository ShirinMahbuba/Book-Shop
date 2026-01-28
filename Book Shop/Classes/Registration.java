package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Registration extends JFrame implements ActionListener
{
	JPanel panel;
	JLabel nlb1,nlb2,dlb,mlb,plb,rlb,glb,imgl,l1;
	JTextField ntf1,ntf2,dtf,mtf;
	JPasswordField ptf;
	JButton b1,b2;
	
	JComboBox cb;
	JRadioButton rb1,rb2;
	ImageIcon img;
	ButtonGroup bg;
	 
public Registration()
{
	super("Create an account");
	this.setSize(1000,600);
	
	
	panel=new JPanel();
	panel.setLayout(null);
	
	l1=new JLabel("Create your account!");
	l1.setBounds(500,200,200,35);
	l1.setFont(new Font("Segoe UI Black", Font.PLAIN, 20));
	panel.add(l1);
	
	
	
	
	
	nlb1=new JLabel("First Name");
	nlb1.setBounds(200,50,100,35);
	nlb1.setFont(new Font("Segoe UI Black", Font.PLAIN, 15));
	panel.add(nlb1);
	
	ntf1=new JTextField();
	ntf1.setBounds(300,50,150,35);
	panel.add(ntf1);
	
	nlb2=new JLabel("Last name");
	nlb2.setBounds(200,100,100,35);
	nlb2.setFont(new Font("Segoe UI Black", Font.PLAIN, 15));
	panel.add(nlb2);
	
	ntf2=new JTextField();
	ntf2.setBounds(300,100,150,35);
	panel.add(ntf2);
	
	
	
	
	mlb=new JLabel("Email");
	mlb.setBounds(200,150,100,35);
	mlb.setFont(new Font("Segoe UI Black", Font.PLAIN, 15));
	panel.add(mlb);
	
	mtf=new JTextField();
	mtf.setBounds(300,150,150,35);
	panel.add(mtf);
	
	dlb=new JLabel("Date of Birth");
	dlb.setBounds(200,200,100,35);
	panel.add(dlb);
	
	dtf=new JTextField();
	dtf.setBounds(300,200,150,35);
	panel.add(dtf);
	
	rlb=new JLabel("Religion");
	rlb.setBounds(200,250,200,35);
	rlb.setFont(new Font("Segoe UI Black", Font.PLAIN, 15));
	panel.add(rlb);
	
	String option[]={ "Choose Religion", "Islam", "Hinduism", "Christianity",  "Buddhism" };
	cb=new JComboBox(option);
	cb.setBounds(300,250,200,35);
	cb.setFont(new Font("Segoe UI Black", Font.PLAIN, 15));
	panel.add(cb);
	
	
	glb=new JLabel("Gender");
	glb.setBounds(200,300,100,35);
	glb.setFont(new Font("Segoe UI Black", Font.PLAIN, 15));
	panel.add(glb);
    
	rb1=new JRadioButton("Male");
	rb1.setBounds(300,300,100,35);
	rb1.addActionListener(this);
	panel.add(rb1);
	
	rb2=new JRadioButton("Female");
	rb2.setBounds(400,300,100,35);
	rb2.addActionListener(this);
	panel.add(rb2);
	
	bg=new ButtonGroup();
	bg.add(rb1);
	bg.add(rb2);
	
	
	
	plb=new JLabel("Password");
	plb.setBounds(200,350,100,35);
	plb.setFont(new Font("Segoe UI Black", Font.PLAIN, 15));
	panel.add(plb);
	
	ptf=new JPasswordField();
	ptf.setBounds(300,350,150,35);
	panel.add(ptf);
	
	b1=new JButton("Sign up");
	b1.setBounds(175,450,100,50);
	b1.addActionListener(this);
	panel.add(b1);
	
	b2=new JButton("Back");
	b2.setBounds(300,450,100,50);
	b2.addActionListener(this);
	panel.add(b2);
	
	
	img=new ImageIcon("images/registration.jpg");
	  imgl=new JLabel(img);
	  imgl.setBounds(0,0,1200,600);
	  panel.add(imgl);
	
	
	this.add(panel);
}
public void actionPerformed(ActionEvent ae)
{
	String command=ae.getActionCommand();
	
	String s1=ntf1.getText();
	String s2=ntf2.getText();
	String s3=mtf.getText();
	String s4=dtf.getText();
	String s5=cb.getSelectedItem().toString();
	
	String s7=ptf.getText();
	
	
	
	
	if(b1.getText().equals(command))
	{ if(s1.isEmpty()|| s2.isEmpty()||s3.isEmpty()||s4.isEmpty()||s5.isEmpty()||s7.isEmpty())
		{
			JOptionPane.showMessageDialog(null,"Fill up all,please");
		}
		else
			
			{
				Account a1=new Account(s1,s2,s3,s4,s5,s7);
				a1.addaccount();
				JOptionPane.showMessageDialog(null,"added");
				
				ntf1.setText("");
				ntf2.setText("");
				mtf.setText("");
				dtf.setText("");
				ptf.setText("");
				
				Frame1 f1=new Frame1();
	            f1.setVisible(true);
		        this.setVisible(false);
				
				
			}
	}
	else if(b2.getText().equals(command))
	{
		Frame1 f1=new Frame1();
		f1.setVisible(true);
		this.setVisible(false);
	}
}
}
	
		