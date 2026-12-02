import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Main extends JPanel implements MouseListener {
    private int xClick = -9999;
	private int yClick = -9999;

    public Main () {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (1080, 720);
        myFrame.add (this);
        myFrame.setVisible (true);
	
        addMouseListener (this);
    }

	public void paintComponent(Graphics g){
	
	}

    public void mouseClicked (MouseEvent event) {
		this.xClick = event.getX();
		this.yClick = event.getY();
		System.out.println(xClick + " " + yClick);
		if (xClick < 200 && xClick > 0 && yClick < 200 && yClick > 0){
			System.out.println("you clicked");
		}
		repaint();
	}
	
	public void mouseReleased (MouseEvent event) {
	}
	
	public void mousePressed (MouseEvent event) {
	}
	
	public void mouseEntered (MouseEvent event) {
	}
	
	public void mouseExited (MouseEvent event) {
	}

    public static void main(String[] args) {
		mainFace mf = new mainFace();
		mf.setImage("cc.jpeg");
    }
}