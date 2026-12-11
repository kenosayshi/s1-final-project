// NOTE:  you are not expected to understand the contents of this class
//   you will be expected, inside your own class, to make and instance of
//   this class and to call 2 methods on it.



////////////////////////////////////////////


import java.io.File;
import java.io.FilenameFilter;
import java.math.BigInteger;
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
    //private JTextPane ta;
    private String base;
    private int loopslot = 0;
    private String[] files;
    private Image[] allPics;
    private ArrayList<Image> pics;
    //private Timer timer;



    BigInteger cloneclickcount = BigInteger.valueOf(100);
    BigInteger clones = new BigInteger("10000000000");
    public BigInteger cps = BigInteger.ZERO;

    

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

    public    Buildings parent = new Buildings("Parent", 10, BigInteger.ONE);
    public    Buildings sheep = new Buildings("Sheep", 100, BigInteger.valueOf(12));
    public    Buildings scientist = new Buildings("Scientist", 1000, BigInteger.valueOf(100));
    public    Buildings hhs = new Buildings("Health and Human Services", 10000, BigInteger.valueOf(500));
    public    Buildings shadowgov = new Buildings("Shadow Government", 100000, BigInteger.valueOf(20000));
    UpgradesManager upgm = new UpgradesManager();
    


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
        System.out.println("here1");
       
        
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
        System.out.println("here2");

        //c.fill = BorderLayout.NORTH;

        JButton cookie = new JButton();
        try {
            Image img = ImageIO.read(getClass().getResource("images/cc.jpeg"));
            cookie.setIcon(new ImageIcon(img));
        } catch (Exception ex) {
            System.out.println(ex);
        }
        cookie.addActionListener(e -> {
            System.out.println(cloneclickcount.toString());
            System.out.println(clones.toString());
            clones = clones.add(cloneclickcount);
            System.out.println("cookieclicked");
            System.out.println(clones.toString());
        });
        System.out.println("here3");
                

        JPanel[][] panelHolder = new JPanel[c.getRows()][c.getColumns()];    
        contentPane.setLayout(c);
        for(int m = 0; m < c.getRows(); m++) {
            for(int n = 0; n < c.getColumns(); n++) {
                panelHolder[m][n] = new JPanel();
                add(panelHolder[m][n]);
            }
        }
        System.out.println("here4");

        textArea = new JTextPane();
        System.out.println("here4.3");
        //JTextPane ta = new JTextPane();
        textArea.setEditable(false);
        System.out.println("here4.5");
        textArea.setText("Clones: " + normalizenum(clones));
        System.out.println("here4.6");
        //ta.setEditable(false);
        //ta.setText("Clones per Second: " + normalizenum(cps));
        //textArea.setPreferredSize(getMinimumSize());
        panelHolder[0][0].add(textArea);
        //panelHolder[0][0].add(ta);
        //panelHolder.add(cookie);
        JButton upgrades = new JButton();
        JButton b1 = new JButton();
        JButton b2 = new JButton();
        JButton b3 = new JButton();
        JButton b4 = new JButton();
        JButton b5 = new JButton();

        System.out.println("here5");
        panelHolder[1][0].add(cookie);
        panelHolder[0][1].add(upgrades);
        upgrades.setText(upgm.cheapest().getName() + ": " + upgm.cheapest().getCost());
        panelHolder[0][2].add(b1);
        b1.setText("Parents" +
        " Cost: " + normalizeint(parent.getCost()));
        panelHolder[0][3].add(b2);
        b2.setText("Sheep" +
        " Cost: " + normalizeint(sheep.getCost()));
        panelHolder[1][1].add(b3);
        b3.setText("Scientists" +  
        " Cost: " + normalizeint(scientist.getCost()));
        panelHolder[1][2].add(b4);
        b4.setText("Health and Human Servicies" +
        " Cost: " + normalizeint(hhs.getCost()));
        panelHolder[1][3].add(b5);
        b5.setText("Shadow Government" + 
        " Cost: " + normalizeint(shadowgov.getCost()));

        System.out.println("here6");



        upgrades.addActionListener(e -> {
            System.out.println("hi");
            if (clones.compareTo(upgm.cheapest().getCost())>=0){

                clones = clones.subtract(upgm.cheapest().getCost());
                if (upgm.cheapest().build){
                    upgm.cheapest().purchase();
                }
                else {
                    cloneclickcount = cloneclickcount.add(BigInteger.valueOf(upgm.cheapest().purchase()));
                }
                upgrades.setText(upgm.cheapest().getName() + ": " + normalizenum(upgm.cheapest().getCost()));
            }
        });

        System.out.println("here7");
        b1.addActionListener(e -> {
            System.out.println("hi2");
            if(clones.compareTo(BigInteger.valueOf(parent.buildcost))>=0){
                System.out.println("hi3");
                clones = clones.subtract(BigInteger.valueOf(parent.buildcost));
                parent.purchase();
                b1.setText("Parent(s): " + normalizeint(parent.getNumber()) + 
                " Cost: " + normalizeint(parent.getCost()));
            }
        });
        b2.addActionListener(e -> {
            if(clones.compareTo(BigInteger.valueOf(sheep.buildcost))>=0){
                clones = clones.subtract(BigInteger.valueOf(sheep.buildcost));
                sheep.purchase();
                b2.setText("Sheep: " + normalizeint(sheep.getNumber()) +
                " Cost: " + normalizeint(sheep.getCost()));
            }
        });
        b3.addActionListener(e -> {
            if(clones.compareTo(BigInteger.valueOf(scientist.buildcost))>=0){
                clones = clones.subtract(BigInteger.valueOf(scientist.buildcost));
                scientist.purchase();
                b3.setText("Scientist(s): " + normalizeint(scientist.getNumber()) + 
                " Cost: " + normalizeint(scientist.getCost()));
            }
        });
        b4.addActionListener(e -> {
            if(clones.compareTo(BigInteger.valueOf(hhs.buildcost))>=0){
                clones = clones.subtract(BigInteger.valueOf(hhs.buildcost));
                hhs.purchase();
                b4.setText("Health and Human Services: " + normalizeint(hhs.getNumber()) + 
                " Cost: " + normalizeint(hhs.getCost()));
            }
        });
        b5.addActionListener(e -> {
            if(clones.compareTo(BigInteger.valueOf(shadowgov.buildcost))>=0){
                clones = clones.subtract(BigInteger.valueOf(shadowgov.buildcost));
                shadowgov.purchase();
                b5.setText("Shadow Government(s): " + normalizeint(shadowgov.getNumber()) + 
                " Cost: " + normalizeint(shadowgov.getCost()));
            }
        });
        System.out.println("here8");
        


        //setLocationRelativeTo(null);
        setVisible(true);
        //toFront();
        setAlwaysOnTop(true);
        setAlwaysOnTop(false);
    }
    
    private String normalizenum(BigInteger i){
        String s = i.toString();
        if(i.compareTo(BigInteger.valueOf(1000))<0){
            return s;
        }
        if(i.compareTo(BigInteger.valueOf(1000000))<0){
            if(i.toString().substring(s.length() - 3).substring(0,1).equals("0"))
                return i.toString().substring(0,i.toString().length()-3)+"K";
            return i.toString().substring(0,i.toString().length()-3)+"."+
            i.toString().substring(i.toString().length()-3).substring(0,1)+"K";
        }
        if(i.compareTo(BigInteger.valueOf(1000000000))<0){
            if(i.toString().substring(s.length() - 6).substring(0,1).equals("0"))
                return i.toString().substring(0,i.toString().length()-6)+"M";
            return i.toString().substring(0,i.toString().length()-6)+"."+
            i.toString().substring(i.toString().length()-6).substring(0,1)+"M";
        }
        if(i.compareTo(new BigInteger("1000000000000"))<0){
            if(i.toString().substring(s.length() - 9).substring(0,1).equals("0"))
                return i.toString().substring(0,i.toString().length()-9)+"B";
            return i.toString().substring(0,i.toString().length()-9)+"."+
            i.toString().substring(i.toString().length()-9).substring(0,1)+"B";
        }
        if(i.compareTo(new BigInteger("1000000000000000"))<0){
            if(i.toString().substring(s.length() - 12).substring(0,1).equals("0"))
                return i.toString().substring(0,i.toString().length()-12)+"T";
            return i.toString().substring(0,i.toString().length()-12)+"."+
            i.toString().substring(i.toString().length()-12).substring(0,1)+"T";
        }
        if(i.compareTo(new BigInteger("1000000000000000000"))<0){
            if(i.toString().substring(s.length() - 15).substring(0,1).equals("0"))
                return i.toString().substring(0,i.toString().length()-15)+"Q";
            return i.toString().substring(0,i.toString().length()-15)+"."+
            i.toString().substring(i.toString().length()-15).substring(0,1)+"Q";
        }
        if(i.compareTo(new BigInteger("1000000000000000000000"))<0){
            if(i.toString().substring(s.length() - 18).substring(0,1).equals("0"))
                return i.toString().substring(0,i.toString().length()-18)+"Qi";
            return i.toString().substring(0,i.toString().length()-18)+"."+
            i.toString().substring(i.toString().length()-18).substring(0,1)+"Qi";
        }
        if(i.compareTo(new BigInteger("1000000000000000000000000"))<0){
            if(i.toString().substring(s.length() - 21).substring(0,1).equals("0"))
                return i.toString().substring(0,i.toString().length()-21)+"Sx";
            return i.toString().substring(0,i.toString().length()-21)+"."+
            i.toString().substring(i.toString().length()-21).substring(0,1)+"Sx";
        }
        if(i.compareTo(new BigInteger("1000000000000000000000000000"))<0){
            if(i.toString().substring(s.length() - 24).substring(0,1).equals("0"))
                return i.toString().substring(0,i.toString().length()-24)+"Sp";
            return i.toString().substring(0,i.toString().length()-24)+"."+
            i.toString().substring(i.toString().length()-24).substring(0,1)+"Sp";
        }
        if(i.compareTo(new BigInteger("1000000000000000000000000000000"))<0){
            if(i.toString().substring(s.length() - 27).substring(0,1).equals("0"))
                return i.toString().substring(0,i.toString().length()-27)+"Oc";
            return i.toString().substring(0,i.toString().length()-27)+"."+
            i.toString().substring(i.toString().length()-27).substring(0,1)+"Oc";
        }
        if(i.compareTo(new BigInteger("1000000000000000000000000000000000"))<0){
            if(i.toString().substring(s.length() - 30).substring(0,1).equals("0"))
                return i.toString().substring(0,i.toString().length()-30)+"N";
            return i.toString().substring(0,i.toString().length()-30)+"."+
            i.toString().substring(i.toString().length()-30).substring(0,1)+"N";
        }
        if(i.compareTo(new BigInteger("1000000000000000000000000000000000000"))<0){
            if(i.toString().substring(s.length() - 33).substring(0,1).equals("0"))
                return i.toString().substring(0,i.toString().length()-33)+"D";
            return i.toString().substring(0,i.toString().length()-33)+"."+
            i.toString().substring(i.toString().length()-33).substring(0,1)+"D";
        }

        System.out.println("ERR: Int too big to normalize");
        return "integer out of bounds";
    }

    private String normalizeint(int i){
        if(i<1000){
            return Integer.toString(i);
        }
        if(i<1000000){
            if(Integer.toString(i/100).substring(Integer.toString(i/100).length()-1).equals("0"))
                return Integer.toString(i/1000)+"K";
            return Integer.toString(i/100).substring(0,Integer.toString(i/100).length()-1)+"."+Integer.toString(i/100).substring(Integer.toString(i/100).length()-1) +"K";
        }
        if(i<1000000000){
            if(Integer.toString(i/100000000).substring(Integer.toString(i/100000000).length()-1).equals("0"))
                return Integer.toString(i/1000000000)+"M";
            return Integer.toString(i/100000000).substring(0,Integer.toString(i/100000000).length()-1)+"."+Integer.toString(i/100000000).substring(Integer.toString(i/100000000).length()-1) +"M";
        }
        System.out.println("ERR: Int too big to normalize");
        return "integer out of bounds";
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
            textArea.setText("Cookie Clicker Clones: " + normalizenum(clones));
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
            //clones += (parent.getGen() * parent.getNumber());
            //clones += (sheep.getGen()*sheep.getNumber());
            //clones += (scientist.getGen()*scientist.getNumber());
            //clones += (hhs.getGen()*hhs.getNumber());
            //clones += (shadowgov.getGen()*shadowgov.getNumber());
            cps = ((parent.getGen().multiply(BigInteger.valueOf(parent.getNumber())) ).add(
                    (sheep.getGen().multiply(BigInteger.valueOf(sheep.getNumber())) ).add(
                        (scientist.getGen().multiply(BigInteger.valueOf(scientist.getNumber())) ).add(
                            (hhs.getGen().multiply(BigInteger.valueOf(hhs.getNumber())) ).add(
                                (shadowgov.getGen().multiply(BigInteger.valueOf(shadowgov.getNumber()))))))));
            clones = clones.add(cps);
            textArea.setText("Clones: "+normalizenum(clones) + "\nClones per Second: " + normalizenum(cps));
            //ta.setText("Clones per Second: " + normalizenum(cps));
            //cps = 0; 
        } 
    }; 

    private class BtnModelListener implements ChangeListener {
        private boolean pressed = false;  // holds the last pressed state of the button

        @Override
        public void stateChanged(ChangeEvent e) {
            ButtonModel model = (ButtonModel) e.getSource();

            // if the current state differs from the previous state
            if (model.isPressed() != pressed) {
                clones = clones.add(cloneclickcount);
            }
        }
    }


    public class UpgradesManager {
        Upgrades u0 = new Upgrades(1, BigInteger.valueOf(5), "Clone Clone", false);
        Upgrades u1 = new Upgrades(parent, 2, BigInteger.valueOf(30), "Optimized Offspring", false);
        Upgrades u2 = new Upgrades(sheep,2,BigInteger.valueOf(300),"Mary had 2 little lambs", false);
        Upgrades u3 = new Upgrades(scientist, 2,BigInteger.valueOf(5000),"Doctor Science", false);
        Upgrades u4 = new Upgrades(hhs, 2,BigInteger.valueOf(30000), "another worm in that brain", false);
        Upgrades u5 = new Upgrades(shadowgov, 2, BigInteger.valueOf(300000), "drain the swamp", false);

        public UpgradesManager(){
        
        }


        public Upgrades cheapest(){
            if(!u0.isbought){
                System.out.println("u0 cheapest");
                return u0;
            }
            if(!u1.isbought){
                System.out.println("u1 cheapest");
                return u1;
            }
            if(!u2.isbought){
                System.out.println("u2 cheapest");
                return u2;
            }
            if(!u3.isbought){
                System.out.println("u3 cheapest");
                return u3;
            }
            if(!u4.isbought){
                System.out.println("u4 cheapest");
                return u4;
            }
            System.out.println("u5 cheapest");
            return u5;

        }
        













}


}