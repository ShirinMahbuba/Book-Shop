package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.Color;

import java.awt.event.*;

public class Stationaryiteam2 extends JFrame implements ActionListener
 {
    
JPanel panel;
	JButton si1,si2,si3,sp1,sp2,sp3,backbtn;
	Color myColor;
	JLabel imgl1,imgl2,imgl3;
	ImageIcon img1,img2,img3;
    public Stationaryiteam2()
	{
        super("Eraser,Sharpener & Diary");
        this.setSize(1200, 800);
		myColor = new Color(  240,248,250  );

        panel = new JPanel();
        panel.setLayout(null);
		 panel.setBackground(myColor);

        si1 = new JButton("Eraser");
        si1.setBounds(60,400,250,35);
        si1.addActionListener(this);
        panel.add(si1);
		
		sp1=new JButton("price 10tk");
	    sp1.setBounds(60, 450, 250, 35);
		panel.add(sp1);
		
		

        img1=new ImageIcon("images/Eraser (2).jpg" );
		imgl1=new JLabel(img1);
		imgl1.setBounds(50,80,265,302);
		panel.add(imgl1);
		
		
		
		si2= new JButton("Sharpener");
        si2.setBounds(380,400,300,35);
        si2.addActionListener(this);
        panel.add(si2);
		
        sp2=new JButton("price 100tk");
	    sp2.setBounds(380, 450, 300, 35);
		panel.add(sp2);
		img2=new ImageIcon("images/Sharpner.jpg");
		imgl2=new JLabel(img2);
		imgl2.setBounds(380,90,290,300);
		panel.add(imgl2);
		
		
		
		si3= new JButton("Diary");
        si3.setBounds(700,400,275,35);
        si3.addActionListener(this);
        panel.add(si3);
		
		
		
		 sp3=new JButton("price 370tk");
	    sp3.setBounds(700, 450, 275, 35);
		panel.add(sp3);
		img3=new ImageIcon("images/diary1.jpg"  );
		imgl3=new JLabel(img3);
		imgl3.setBounds(700,90,275,303);
		panel.add(imgl3);
		
		
		
		
		
		
		
		
		
		backbtn = new JButton("Back");
        backbtn.setBounds(200, 500, 100, 30);
        backbtn.addActionListener(this);
        panel.add(backbtn);
		
		

        this.add(panel);
    }
	public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();

        if (si1.getText().equals(command)) {
            Iteam3 e3 = new Iteam3();
            e3.setVisible(true);
            this.setVisible(false);

        } 
		if (si2.getText().equals(command)) {
            Iteam4 e4 = new Iteam4();
            e4.setVisible(true);
            this.setVisible(false);

        } 
			else if (si3.getText().equals(command)) {
            Iteam8 e8 = new Iteam8();
            e8.setVisible(true);
            this.setVisible(false);
		
			}
		
		
		
		else if (backbtn.getText().equals(command)) {
            Stationaryiteam q= new Stationaryiteam();
            q.setVisible(true);
            this.setVisible(false);

        }
    }

}