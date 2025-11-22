package main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class ui {
    GamePanel gp;
    JFrame frame1=new JFrame(),frame2=new JFrame();
    JButton tryAgain = new JButton();
    JButton start = new JButton();
    JButton exit = new JButton();
    JButton credits = new JButton();
    Font font=new Font("Gill Sans Ultra Bold",Font.PLAIN,30);
    JLabel image = new JLabel(),image2=new JLabel();
    int i=0;
    String message="";
    ImageIcon image1 = new ImageIcon(getClass().getResource("/enemy/enemy.png"));
    public ui(GamePanel gp) throws IOException {
        this.gp=gp;
        Main.frame.setIconImage(image1.getImage());
        frame1.setResizable(false);
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setSize(gp.getScreenWidth()/2,gp.getScreenHeight()/2);
        frame1.setTitle("SPACE FIGHT");
        frame1.setLocationRelativeTo(null);
        frame1.setLayout(null);
        frame1.setIconImage(image1.getImage().getScaledInstance(200,200,Image.SCALE_FAST));
        frame1.addKeyListener(gp.eventH);


        frame2.setResizable(false);
        frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame2.setSize(gp.getScreenWidth()/2,gp.getScreenHeight()/2);
        frame2.setLocationRelativeTo(null);
        frame2.setLayout(null);
        frame2.setIconImage(image1.getImage().getScaledInstance(200,200,Image.SCALE_FAST));
        frame2.addKeyListener(gp.eventH);
        frame2.setTitle("SPACE FIGHT");
        image.setIcon(image1);
        image.setBounds(((frame1.getWidth()-100)/2)-200,(frame1.getHeight()-100)/2,100,100);

        image2.setIcon(image1);
        image2.setBounds(((frame1.getWidth()-100)/2)+200,(frame1.getHeight()-100)/2,100,100);

        start.setFont(new Font("Gill Sans Ultra Bold",Font.PLAIN,30));
        start.setBounds((frame1.getWidth()-200)/2,(frame1.getHeight()-100)/4,200,100);
        start.setText("Start");
//        start.setFocusable(true);
        start.setBorder(null);
        start.setContentAreaFilled(false);
        start.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()==start){
                    i++;
                    if(i>=1){
                        start.setText("Continue");
                    }
                    gp.eventH.pause=!gp.eventH.pause;
                    gp.setGameState(gp.getPlaying());


                }
            }
        });


        tryAgain.setFont(new Font("Gill Sans Ultra Bold",Font.PLAIN,30));
        tryAgain.setBounds((frame2.getWidth()-200)/2,(frame2.getHeight()-100)/2,200,100);
        tryAgain.setText("Try Again");
        tryAgain.setFocusable(true);
        tryAgain.setBorder(null);
        tryAgain.setContentAreaFilled(false);
        tryAgain.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()==tryAgain){

                    gp.eventH.pause=false;
                    frame1.setVisible(false);
                    frame2.setVisible(false);
                    Main.frame.setVisible(true);
                    gp.getEnemy().clear();
                    gp.getEnemyForwave2().clear();
                    gp.getEnemyForwave1().clear();
                    gp.getBullets().clear();
                    gp.getEnemyBullets().clear();
                    gp.damage=10;
                    gp.kills=0;
                    gp.difficulty=6;
                    gp.getPlayer().health=100;
                    gp.getPlayer().motion="";
                    i=1;
                    gp.setGameState(gp.getPlaying());


                }
            }
        });


        credits.setFont(new Font("Gill Sans Ultra Bold",Font.PLAIN,30));
        credits.setBounds((frame1.getWidth()-200)/2,(frame1.getHeight()-100)/2,200,100);
        credits.setText("Credits");
//        credits.setFocusable(true);
        credits.setBorder(null);
        credits.setContentAreaFilled(false);
        credits.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()==credits){
                    try{
                        message = "This is a game made By : Alaa Jakoub ";
                        ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "echo " + message);
                        pb.inheritIO();
                        pb.start();

                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }


                }
            }
        });
        exit.setFont(new Font("Gill Sans Ultra Bold",Font.PLAIN,30));
        exit.setBounds((frame1.getWidth()-200)/2,(frame1.getHeight()+100)/2,200,100);
        exit.setText("Exit");
//        exit.setFocusable(true);
        exit.setBorder(null);
        exit.setContentAreaFilled(false);
        exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()==exit){

                    System.exit(0);

                }
            }
        });

        frame1.add(image);
        frame1.add(image2);
        frame1.add(start);
        frame1.add(exit);
        frame1.add(credits);
        frame2.add(tryAgain);

        frame2.repaint();
        frame1.repaint();

    }
    public void update(){
        if(gp.getGameState()==gp.getPlaying()){
            frame1.setVisible(false);
            Main.frame.setVisible(true);
            frame2.setVisible(false);
        }
        else if(gp.getGameState()==gp.getPaused()){
            frame1.setVisible(true);
            Main.frame.setVisible(false);
            frame2.setVisible(false);

        }





    }

    public void tryAgain(){
        frame1.setVisible(false);
        Main.frame.setVisible(false);
        frame2.setVisible(true);
    }
    public void draw(Graphics2D g2d){
        g2d.setFont(font);
        g2d.setColor(Color.WHITE);
        g2d.drawString("HP : "+gp.getPlayer().health,(int)((g2d.getFontMetrics().getStringBounds("HP : "+gp.getPlayer().health,g2d).getWidth()/2)-(gp.getTileSize()/4)),gp.getTileSize());
        g2d.drawString("KILLS : "+gp.kills,(int)((g2d.getFontMetrics().getStringBounds("KILLS : "+gp.kills,g2d).getWidth()/2)-(gp.getTileSize()/4)),gp.getTileSize()+gp.getTileSize()/2);
    }

}
