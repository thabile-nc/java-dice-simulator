package comp200;
import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
import java.util.*;
public class DrawingDice extends JPanel {
	
    private int num;   //to store the value of the dice
    
    JFrame frame=new JFrame();
    JButton button =new JButton("Roll");
    JPanel panel1=new JPanel();
    
    
    
    		
    public DrawingDice() {
    	Random rand=new Random();
    	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	frame.setSize(400,300);
    	frame.setLayout(new FlowLayout());
    	ActionListener action=new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				num=rand.nextInt(1,7);
			    repaint();
				
			}
    		
    	};
    
    	
    	button.addActionListener(action);
    
    	panel1.add(button);
    	frame.add(panel1);
    	frame.setLayout(new BorderLayout());
    	frame.add(button,BorderLayout.SOUTH);
    	frame.add(this,BorderLayout.CENTER);
    	
    	frame.setVisible(true);
    }
    
    public void draw(Graphics g,int x,int y) {
		g.setColor(Color.BLACK);
		g.drawRect(x,y,150,150);
		
		int size = 20;

	    // Dice 1
	    if (num == 1) {
	        g.fillOval(x + 65, y + 65, size, size);
	    }

	    // Dice 2
	    if (num == 2) {
	        g.fillOval(x + 20, y + 20, size, size);
	        g.fillOval(x + 110, y + 110, size, size);
	    }

	    // Dice 3
	    if (num == 3) {
	        g.fillOval(x + 20, y + 20, size, size);
	        g.fillOval(x + 65, y + 65, size, size);
	        g.fillOval(x + 110, y + 110, size, size);
	    }

	    // Dice 4
	    if (num == 4) {
	        g.fillOval(x + 20, y + 20, size, size);
	        g.fillOval(x + 110, y + 20, size, size);
	        g.fillOval(x + 20, y + 110, size, size);
	        g.fillOval(x + 110, y + 110, size, size);
	    }

	    // Dice 5
	    if (num == 5) {
	        g.fillOval(x + 20, y + 20, size, size);
	        g.fillOval(x + 110, y + 20, size, size);
	        g.fillOval(x + 65, y + 65, size, size);
	        g.fillOval(x + 20, y + 110, size, size);
	        g.fillOval(x + 110, y + 110, size, size);
	    }

	    // Dice 6
	    if (num == 6) {
	        g.fillOval(x + 20, y + 20, size, size);
	        g.fillOval(x + 20, y + 65, size, size);
	        g.fillOval(x + 20, y + 110, size, size);

	        g.fillOval(x + 110, y + 20, size, size);
	        g.fillOval(x + 110, y + 65, size, size);
	        g.fillOval(x + 110, y + 110, size, size);
	    }
	}
    public void paintComponent(Graphics g) {
    	super.paintComponent(g);
    	draw(g,50,50);
    	
    	
    }
    
    public static void main(String[]args) {
        new DrawingDice();
        
  }
}	
