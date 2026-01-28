package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import java.awt.event.*;

public class Stationaryiteam3 extends JFrame implements ActionListener {
    
JPanel panel;
Color myColor;
	JButton si1,si2,si3,sp1,sp2,sp3,backbtn;
	JLabel imgl1,imgl2,imgl3;
	ImageIcon img1,img2,img3;
    public Stationaryiteam3() {
        super("Pen & Pencil");
        this.setSize(1200, 800);
		myColor = new Color(  240,248,250  );

        panel = new JPanel();
        panel.setLayout(null);
		panel.setBackground(myColor);
		

        si1 = new JButton("Pen");
        si1.setBounds(60,400,200,35);
        si1.addActionListener(this);
        panel.add(si1);
		
		sp1=new JButton("price 12tk");
	    sp1.setBounds(60, 450, 200, 35);
		panel.add(sp1);
		
		

        img1=new ImageIcon( "images/pen.jpg");
		imgl1=new JLabel(img1);
		imgl1.setBounds(50,80,300,300);
		panel.add(imgl1);
		
		
		
		si2= new JButton("Pencil");
        si2.setBounds(380,400,200,35);
        si2.addActionListener(this);
        panel.add(si2);
		
        sp2=new JButton("price 100tk");
	    sp2.setBounds(380, 450, 200, 35);
		panel.add(sp2);
		img2=new ImageIcon( "images/pencil (2).jpg" );
		imgl2=new JLabel(img2);
		imgl2.setBounds(380,90,200,346);
		panel.add(imgl2);
		
		
		si3= new JButton("Colour Pencil");
        si3.setBounds(700,400,250,35);
        si3.addActionListener(this);
        panel.add(si3);
		
        sp3=new JButton("price 500tk");
	    sp3.setBounds(700, 450, 200, 35);
		panel.add(sp3);
		img3=new ImageIcon("images/colorpencil.jpg" );
		imgl3=new JLabel(img3);
		imgl3.setBounds(700,90,300,300);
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
            Iteam5 e5= new Iteam5();
            e5.setVisible(true);
            this.setVisible(false);

        } 
		
		else if (si2.getText().equals(command)) {
            Iteam6 e6 = new Iteam6();
            e6.setVisible(true);
            this.setVisible(false);
		
			}
			
			else if (si3.getText().equals(command)) {
            Iteam7 e7 = new Iteam7();
            e7.setVisible(true);
            this.setVisible(false);
		
			}
			
			
			
			
			
		
		else if (backbtn.getText().equals(command)) {
            Stationaryiteam q= new Stationaryiteam();
            q.setVisible(true);
            this.setVisible(false);

        }
    }
	}


