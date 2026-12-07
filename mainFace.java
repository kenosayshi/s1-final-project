// NOTE:  you are not expected to understand the contents of this class
//   you will be expected, inside your own class, to make and instance of
//   this class and to call 2 methods on it.



////////////////////////////////////////////


import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.TimerTask;
import java.awt.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import java.awt.event.*;
import java.time.*;
import java.util.Timer;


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



    int cloneclickcount = 1;
    int clones = 0;

    

    private static final String imageBase = "images/";
    
    public static void main(String[] args) {
		mainFace mf = new mainFace();
		mf.setImage("cc.jpeg");
    }

    private int xClick = -9999;
	private int yClick = -9999;
    public void mouseClicked (MouseEvent event) {
		this.xClick = event.getX();
		this.yClick = event.getY();
        
		repaint();
	}
	public void mouseReleased (MouseEvent event) {}
	public void mousePressed (MouseEvent event) {}
	public void mouseEntered (MouseEvent event) {}
	public void mouseExited (MouseEvent event) {}

    public    Buildings parent = new Buildings("Parent", 10, 1);
    public    Buildings sheep = new Buildings("Sheep", 100, 12);
    public    Buildings scientist = new Buildings("Scientist", 1000, 100);
    public    Buildings hhs = new Buildings("Health and Human Services", 10000, 500);
    public    Buildings shadowgov = new Buildings("Shadow Government", 100000, 8000);
    


//------------------Main Face---------------------------------------------------------------------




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

        Timer timer = new Timer(); 
        timer.scheduleAtFixedRate(timerTask, 0, 1000);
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




    //#############################GRAPHICS STUFF###################################
    
    public void createGUI() {
        addMouseListener (this);
        setMaximumSize(new Dimension(WIDTH, HEIGHT));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(WIDTH, HEIGHT));
        Container contentPane = this.getContentPane();
        contentPane.setLayout(new BorderLayout());
        contentPane.setBackground(Color.white);
       
        
        imagePanel = new ImagePanel();
        int width = 200;
        int height = 200;
        imagePanel.setPreferredSize(new Dimension(width, height));
        imagePanel.setMinimumSize(new Dimension(width, height));
       ///imagePan1l.setBorder(BorderFactory.createLineBorder(Color.black, 2));
        GridLayout c = new GridLayout(2, 4, 2, 2);
        //scroll.setSize(new Dimension(width, height/2));
        //textArea2setPreferredSize(new Dimension(width, height/2));
        //textArea.setSize(new Dimension(width, height/2));
        //Font f = new Font(Font.SANS_SERIF,Font.BOLD, 16);
        //textArea.setFont(f);

        //c.fill = BorderLayout.NORTH;

        JButton cookie = new JButton();
        try {
            Image img = ImageIO.read(getClass().getResource("images/cc.jpeg"));
            cookie.setIcon(new ImageIcon(img));
        } catch (Exception ex) {
            System.out.println(ex);
        }
        cookie.addActionListener(e -> {
            this.clones+=this.cloneclickcount;
            System.out.println("cookieclicked");
            System.out.println(clones);
        });
                

        JPanel[][] panelHolder = new JPanel[c.getRows()][c.getColumns()];    
        contentPane.setLayout(c);
        for(int m = 0; m < c.getRows(); m++) {
            for(int n = 0; n < c.getColumns(); n++) {
                panelHolder[m][n] = new JPanel();
                add(panelHolder[m][n]);
            }
        }

        textArea = new JTextPane();
        textArea.setEditable(false);
        textArea.setText("Clones: "+Integer.toString(clones));
        //textArea.setPreferredSize(getMinimumSize());
        panelHolder[0][0].add(textArea);
        //panelHolder.add(cookie);
        JButton b1 = new JButton();
        JButton b2 = new JButton();
        JButton b3 = new JButton();
        JButton b4 = new JButton();
        JButton b5 = new JButton();
        panelHolder[1][0].add(cookie);
        panelHolder[0][2].add(b1);
        b1.setText("Parents" +
        " Cost: " + Integer.toString(parent.getCost()));
        panelHolder[1][1].add(b2);
        b2.setText("Sheep" +
        " Cost: " + Integer.toString(sheep.getCost()));
        panelHolder[0][3].add(b3);
        b3.setText("Scientists" +  
        " Cost: " + Integer.toString(scientist.getCost()));
        panelHolder[1][2].add(b4);
        b4.setText("Health and Human Servicies" +
        " Cost: " + Integer.toString(hhs.getCost()));
        panelHolder[1][3].add(b5);
        b5.setText("Shadow Government" + 
        " Cost: " + Integer.toString(shadowgov.getCost()));




        b1.addActionListener(e -> {
            if(clones>=parent.buildcost){
                clones-=parent.buildcost;
                parent.purchase();
                b1.setText("Parent(s): " + Integer.toString(parent.getNumber()) + 
                " Cost: " + Integer.toString(parent.getCost()));
            }
        });
        b2.addActionListener(e -> {
            if(clones>=sheep.buildcost){
                clones-=sheep.buildcost;
                sheep.purchase();
                b2.setText("Sheep: " + Integer.toString(sheep.getNumber()) +
                " Cost: " + Integer.toString(sheep.getCost()));
            }
        });
        b3.addActionListener(e -> {
            if(clones>=scientist.buildcost){
                clones-=scientist.buildcost;
                scientist.purchase();
                b3.setText("Scientist(s): " + Integer.toString(scientist.getNumber()) + 
                " Cost: " + Integer.toString(scientist.getCost()));
            }
        });
        b4.addActionListener(e -> {
            if(clones>=hhs.buildcost){
                clones-=hhs.buildcost;
                hhs.purchase();
                b4.setText("Health and Human Services: " + Integer.toString(hhs.getNumber()) + 
                " Cost: " + Integer.toString(hhs.getCost()));
            }
        });
        b5.addActionListener(e -> {
            if(clones>=shadowgov.buildcost){
                clones-=shadowgov.buildcost;
                shadowgov.purchase();
                b5.setText("Shadow Government(s): " + Integer.toString(shadowgov.getNumber()) + 
                " Cost: " + Integer.toString(shadowgov.getCost()));
            }
        });
        


        //setLocationRelativeTo(null);
        setVisible(true);
        //toFront();
        setAlwaysOnTop(true);
        setAlwaysOnTop(false);
    }

    /*public void createGUI2() {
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
        imagePanel.setBorder(BorderFactory.createLineBorder(Color.black, 2));
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 1;
        c.gridy = 0;
        contentPane.add(imagePanel,c);
        
        textArea = new JTextPane();
        textArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setPreferredSize(new Dimension(width, height/2));
        scroll.setSize(new Dimension(width, height/2));
        textArea.setPreferredSize(new Dimension(width, height/2));
        textArea.setSize(new Dimension(width, height/2));
        Font f = new Font(Font.SANS_SERIF,Font.BOLD, 16);
        textArea.setFont(f); 
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridwidth = 2;
        c.gridx = 1;
        c.gridy = 0;
        c.ipady = 20;
        //contentPane.add(scroll, c);
    
        //setLocationRelativeTo(null);
        setVisible(true);
        //toFront();
        setAlwaysOnTop(true);
        setAlwaysOnTop(false);
    }*/
    
    private String normalizenum(int i){
        if(i<1000)
            return Integer.toString(i)
        if(i<1000000)
            return Integer.toString(i/1000)+"K";
        if(i<1000000000)
            return Integer.toString(i/1000000)+"M";
    }
   

    private void setBackground() {
        Image backImage = createImage(base, "");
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
            g.drawImage(pics.get(loopslot), 0, 0, this.getWidth(), this.getHeight(),null);
            textArea.setText("Cookie Clicker Clones: " + Integer.toString(clones));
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
    }


    TimerTask timerTask = new TimerTask() 
    { 
        public void run()  { 
            clones += (parent.getGen() * parent.getNumber());
            clones += (sheep.getGen()*sheep.getNumber());
            clones += (scientist.getGen()*scientist.getNumber());
            clones += (hhs.getGen()*hhs.getNumber());
            clones += (shadowgov.getGen()*shadowgov.getNumber());
            textArea.setText("Clones: "+Integer.toString(clones));
        } 
    }; 

    private class BtnModelListener implements ChangeListener {
        private boolean pressed = false;  // holds the last pressed state of the button

        @Override
        public void stateChanged(ChangeEvent e) {
            ButtonModel model = (ButtonModel) e.getSource();

            // if the current state differs from the previous state
            if (model.isPressed() != pressed) {
                clones++;
            }
        }
    }

}