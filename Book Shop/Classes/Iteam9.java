package Classes;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import java.awt.event.*;

public class Iteam9 extends JFrame implements ActionListener {
    JPanel panel;
	Color myColor;
    JButton i1, nextbtn, backbtn;
    JLabel l1, imgl,imgl1  ;
    JComboBox cb;
	ImageIcon img,img1;

    public Iteam9() {
        super(" Desk Pencil Pen Holder");
        this.setSize(900, 600);
		myColor = new Color( 240,255,255  );

        panel = new JPanel();
        panel.setLayout(null);
		panel.setBackground(myColor);
		
		 img1=new ImageIcon( "images/penpencilholderbackground.jpg");
	imgl1=new JLabel(img1);
	 imgl1.setBounds(650,0,1038,900);
		panel.add(imgl1);




        i1 = new JButton("Buy Now");
        i1.setBounds(200, 340, 100, 35);
        i1.addActionListener(this);
        panel.add(i1);

        l1 = new JLabel("Quantity");
        l1.setBounds( 500, 300, 50, 50 );
        panel.add(l1);

        String quantity[] = { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10" };
        cb = new JComboBox(quantity);
        cb.setBounds(500, 340, 150, 60 );
        panel.add(cb);

        nextbtn = new JButton("Next");
        nextbtn.setBounds(200, 420, 100, 35);
        nextbtn.addActionListener(this);
        panel.add(nextbtn);

        backbtn = new JButton("Back");
        backbtn.setBounds(200, 500, 100, 30);
        backbtn.addActionListener(this);
        panel.add(backbtn);
		
		
		
		img=new ImageIcon(  "images/penpencilholder.jpg" );
		imgl=new JLabel(img);
		imgl.setBounds(150,0,208,302);
		panel.add(imgl);
		
		
		
		
		
		

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();

        if (i1.getText().equals(command)) {
			
			JOptionPane.showMessageDialog(this,"Book Added to Cart");
		  }
		  else if(nextbtn.getText().equals(command))
		  {
			  
            Payment p = new Payment();
            p.setVisible(true);
            this.setVisible(false);
		  }

        else if (backbtn.getText().equals(command)) {
            Stationaryiteam1 q1 = new Stationaryiteam1();
            q1.setVisible(true);
            this.setVisible(false);

        }
    }

}