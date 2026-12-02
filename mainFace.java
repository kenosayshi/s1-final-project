// NOTE:  you are not expected to understand the contents of this class
//   you will be expected, inside your own class, to make and instance of
//   this class and to call 2 methods on it.



////////////////////////////////////////////


import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

import java.awt.event.*;


public class mainFace extends JFrame implements ActionListener, MouseListener{

    private final int WIDTH = 1080;
    private final int HEIGHT = 720;
    private ImagePanel imagePanel;
    private JTextPane textArea;
    private String base;
    private int loopslot = 0;
    private String[] files;
    private Image[] allPics;
    private ArrayList<Image> pics;
    //private Timer timer;
    

    private static final String imageBase = "images/";
    
    public static void main(String args[]) {
        Main newPet = new Main();   
    }

    private int xClick = -9999;
	private int yClick = -9999;
    public void mouseClicked (MouseEvent event) {
		this.xClick = event.getX();
		this.yClick = event.getY();
		System.out.println(xClick + " " + yClick);
		if (xClick < 200 && xClick > 0 && yClick < 200 && yClick > 0){
			System.out.println("you clicked");
		}
		repaint();
	}
	public void mouseReleased (MouseEvent event) {}
	public void mousePressed (MouseEvent event) {}
	public void mouseEntered (MouseEvent event) {}
	public void mouseExited (MouseEvent event) {}
    
    public mainFace() {
        try {
            javax.swing.SwingUtilities.invokeAndWait(new Runnable() {
                public void run() {
                    createGUI();
                }
            });
        } catch (Exception e) {
            System.err.println("createGUI didn't successfully complete");
        }
        
        init();
    }
    
    public void init() {
        String curDir = System.getProperty("user.dir");
        
        base = curDir + "/" + imageBase;
pics = new ArrayList<Image>();
        //timer = new Timer(400, this);
        //timer.setInitialDelay(1000);

        getAllImages();
        
        setBackground();
        //setImage("angel");      
        //setMessage("Hello, and Welcome!");
    }
    
    public void createGUI() {
        setMaximumSize(new Dimension(WIDTH, HEIGHT));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(WIDTH, HEIGHT));
        Container contentPane = this.getContentPane();
        contentPane.setLayout(new GridBagLayout());
        contentPane.setBackground(Color.white);
       
        
        imagePanel = new ImagePanel();
        int width = 200;
        int height = 200;
        imagePanel.setPreferredSize(new Dimension(width, height));
      imagePanel.setMinimumSize(new Dimension(width, height));
       ///imagePan1l.setBorder(BorderFactory.createLineBorder(Color.black, 2));
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 2;
        c.gridy = 0;
        contentPane.add(imagePanel,c);
        
     
       //textArea.setEditable(false);
        //JScrollPane scroll = new JScrollPane(textArea);
        //scroll.setPreferredSize(new Dimension(width, height/2));
        //scroll.setSize(new Dimension(width, height/2));
        //textArea2setPreferredSize(new Dimension(width, height/2));
        //textArea.setSize(new Dimension(width, height/2));
        //Font f = new Font(Font.SANS_SERIF,Font.BOLD, 16);
        //textArea.setFont(f);

        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridwidth = 2;
        c.gridx = 0;
        c.gridy = 2;
        c.ipady = 20;
        //contentPane.add(scroll, c);
    
        //setLocationRelativeTo(null);
        setVisible(true);
        //toFront();
        setAlwaysOnTop(true);
        setAlwaysOnTop(false);
        
    }

    public void createGUI2() {
        setMaximumSize(new Dimension(WIDTH, HEIGHT));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(WIDTH, HEIGHT));
        Container contentPane = this.getContentPane();
        contentPane.setLayout(new GridBagLayout());
        contentPane.setBackground(Color.white);
       
        
        imagePanel = new ImagePanel();
        int width = 1000;
        int height = 1000;
        imagePanel.setPreferredSize(new Dimension(width, height));
        imagePanel.setMinimumSize(new Dimension(width, height));
        imagePanel.setBorder(BorderFactory.createLineBorder(Color.black, 2));
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 1;
        c.gridy = 1;
        contentPane.add(imagePanel,c);
        
        /*textArea = new JTextPane();
        textArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setPreferredSize(new Dimension(width, height/2));
        scroll.setSize(new Dimension(width, height/2));
        textArea.setPreferredSize(new Dimension(width, height/2));
        textArea.setSize(new Dimension(width, height/2));
        Font f = new Font(Font.SANS_SERIF,Font.BOLD, 16);
        textArea.setFont(f); */

        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridwidth = 2;
        c.gridx = 0;
        c.gridy = 2;
        c.ipady = 20;
        //contentPane.add(scroll, c);
    
        //setLocationRelativeTo(null);
        setVisible(true);
        //toFront();
        setAlwaysOnTop(true);
        setAlwaysOnTop(false);
    }
    
    private void setBackground() {
        Image backImage = createImage(base+"background.png", "");
        Border bkgrnd = new CentredBackgroundBorder(backImage);
        ((JComponent) getContentPane()).setBorder(bkgrnd);
    }
    
    protected Image createImage(String path, String description) {
           return new ImageIcon(path, description).getImage();
    }

    public void setImage(String name) {
        //timer.stop();
        pics.clear();
        getImages(name);
        //timer.start(); 
    }

     public void actionPerformed(ActionEvent e) {
            loopslot++;

            if (loopslot >= pics.size()) {
                loopslot = 0;
            }

            imagePanel.repaint();

            if (loopslot == pics.size()) {
                //timer.restart();
            }
        }

    public void getAllImages() {
        File dir = new File(base);   
        files  = dir.list();
        allPics = new Image[files.length];
        for (int i = 0; i < files.length; i++) {
            //System.err.println(files[i]);
            allPics[i]=createImage(base + files[i],"");
            
        }
        //System.err.println(pics.size());
    }       
        
        
    public void getImages(final String name) {
    
        for (int i = 0; i < files.length; i++) {
            if (files[i].startsWith(name)) {
                pics.add(allPics[i]);
            }
        }
        //System.err.println(pics.size());
    }

    /*
    public int showChoiceDialog(String question, String firstOption, String secondOption) {
    Object[] options = {firstOption, secondOption};
    return JOptionPane.showOptionDialog(
            this,
            question,
            "Virtual Pet",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]);
    }
    */
        public class ImagePanel extends JPanel {
        public ImagePanel( ) {
            super();
        }

        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (pics.size() > 0) {
                g.drawImage(pics.get(loopslot), -10, -10, this.getWidth(), this.getHeight(),null);
            }
        }

    }


    public class CentredBackgroundBorder implements Border {
        private final Image image;
     
        public CentredBackgroundBorder(Image image) {
            this.image = image;
        }
     
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g. drawImage(image, 0, 0, mainFace.this.getWidth(), mainFace.this.getHeight(),null);
        }
     
        public Insets getBorderInsets(Component c) {
            return new Insets(0,0,0,0);
        }
     
        public boolean isBorderOpaque() {
            return true;
        }

        }    }



           
        


