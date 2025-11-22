package main;

import entity.*;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class GamePanel extends JPanel implements Runnable{


    //frame variables
    private final int originalTileSize = 32;
    private final int Scale = 3 ;
    private  final int TileSize = originalTileSize  * Scale ;
    private final int maxScreenCol = 16 ;
    private final int maxScreenRow = 10;
    private final int ScreenWidth = TileSize * maxScreenCol;
    private final int ScreenHeight = TileSize * maxScreenRow;
    //loop variables
    private long currentTime;
    private int FPS=120;
    private double drawInterval =Math.pow(10, 9)/FPS,nextDrawTime,remainingTime,delta;
    private long lastTime,timer ;
    private int drawCount;
    private int gameState;
    public int fpsCount;

    //game status variables
    private final int paused=1;
    private final int playing=2;
    private final int lose=2;

    //thread
    Thread gameThread ;

    //player instance
    player player=new player(this);
    //enemy
    List<enemy> enemy=new LinkedList<>();
    List<enemyForwave1> enemyForwave1=new LinkedList<>();
    List<enemyForwave2> enemyForwave2=new LinkedList<>();
    enemy e;
    enemyForwave1 e1;

    //keyListener
    events eventH=new events(this);

    //Border
    public Rectangle north=new Rectangle(0,-100,ScreenWidth,100),
            south=new Rectangle(0,ScreenHeight,ScreenWidth,100),
            east=new Rectangle(ScreenWidth,0,1,ScreenHeight),
            west=new Rectangle(0,0,1,ScreenHeight),
            mid=new Rectangle(0,ScreenHeight/2,ScreenWidth,1);

    //collision
    public Collision collision=new Collision(this);


    //Random
    Random random =new Random();


    //
    public int index=0,index1=0,index2=0;


    //bullets
    List<bullet> bullets=new LinkedList<>();
    List <enemyBullets> enemyBullets=new LinkedList<>();


    //scene for blood
    scene scene=new scene(this);


    //
    ui ui=new ui(this);
    //inGame variables
    public double damage=10;
    public int kills=0;
    public int difficulty=6;


    //spawner
    spawner spawner=new spawner(this);


    public GamePanel() throws IOException {
        super.setPreferredSize(new Dimension(ScreenWidth,ScreenHeight));
        super.setBackground(Color.BLUE);
        super.setFocusable(true);
        super.setLayout(null);
        super.setDoubleBuffered(true);
        super.addKeyListener(eventH);
        gameState=paused;
    }
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d=(Graphics2D) g;
        if(player!=null)
            player.draw(g2d);
        for(int i=0;i<enemyForwave1.size();i++){
            enemyForwave1.get(i).draw(g2d);

        }
        for(int i=0;i<enemyForwave2.size();i++){
            enemyForwave2.get(i).draw(g2d);

        }
        for(int i=0;i<enemy.size();i++){

            enemy.get(i).draw(g2d);
        }

        if(!bullets.isEmpty()) {
            for (int i = 0; i < bullets.size(); i++) {
                if (bullets.get(i) != null) {
                    bullets.get(i).draw(g2d);
                }
            }
        }
        if(!enemyBullets.isEmpty()){
            for (int i = 0; i < enemyBullets.size(); i++) {
               if (enemyBullets.get(i) != null) {
                    enemyBullets.get(i).draw(g2d);
               }
            }
        }

        scene.draw(g2d);
        ui.draw(g2d);
    }

    public void update(){
        if(player.health>0){
            ui.update();
            if (gameState == playing) {

                if (player != null)
                    player.update();

                spawner.update();
                for (index1 = 0; index1 < enemyForwave1.size(); index1++) {

                    enemyForwave1.get(index1).update();

                }
                for (index2 = 0; index2 < enemyForwave2.size(); index2++) {

                    enemyForwave2.get(index2).update();

                }

                for (index = 0; index < enemy.size(); index++) {


                    enemy.get(index).update();
                }

                if (!bullets.isEmpty()) {
                    for (int i = 0; i < bullets.size(); i++) {
                        if (bullets.get(i) != null) {
                            bullets.get(i).update();
                        }
                    }
                }
                if (!enemyBullets.isEmpty()) {
                    for (int i = 0; i < enemyBullets.size(); i++) {
                        if (enemyBullets.get(i) != null) {
                            enemyBullets.get(i).update();
                        }
                    }
                }
            } else if (gameState == paused) {

            }
        }else if(player.health<=0){
            ui.tryAgain();
        }
    }
    public void startGameThread(){
        gameThread=new Thread(this);
        gameThread.start();

    }
    @Override
    public void run() {
        drawInterval =Math.pow(10, 9)/FPS;
        delta=0;
        lastTime=System.nanoTime();
        timer=0;
        drawCount=0;

        while(gameThread !=null) {
            currentTime = System.nanoTime();
            delta+=(currentTime - lastTime)/drawInterval;
            timer+=(currentTime  - lastTime);
            lastTime =currentTime;

            if(delta>=1) {
                update();
                repaint();
                delta--;
                drawCount++;
            }
            if(timer>=1000000000) {
                fpsCount=drawCount;
                drawCount=0;
                timer=0;
            }

        }
    }

    public int getOriginalTileSize() {
        return originalTileSize;
    }

    public int getScale() {
        return Scale;
    }

    public int getTileSize() {
        return TileSize;
    }

    public int getMaxScreenCol() {
        return maxScreenCol;
    }

    public int getMaxScreenRow() {
        return maxScreenRow;
    }

    public int getScreenWidth() {
        return ScreenWidth;
    }

    public int getScreenHeight() {
        return ScreenHeight;
    }

    public long getCurrentTime() {
        return currentTime;
    }

    public double getDrawInterval() {
        return drawInterval;
    }

    public double getNextDrawTime() {
        return nextDrawTime;
    }

    public int getGameState() {
        return gameState;
    }

    public int getDrawCount() {
        return drawCount;
    }

    public long getTimer() {
        return timer;
    }

    public double getRemainingTime() {
        return remainingTime;
    }

    public double getDelta() {
        return delta;
    }

    public long getLastTime() {
        return lastTime;
    }

    public int getPlaying() {
        return playing;
    }

    public int getPaused() {
        return paused;
    }

    public player getPlayer() {
        return player;
    }

    public Thread getGameThread() {
        return gameThread;
    }

    public events getEventH() {
        return eventH;
    }

    public List<enemy> getEnemy() {
        return enemy;
    }

    public List<enemyForwave1> getEnemyForwave1() {
        return enemyForwave1;
    }

    public List<bullet> getBullets() {
        return bullets;
    }

    public List<enemyBullets> getEnemyBullets() {
        return enemyBullets;
    }

    public List<enemyForwave2> getEnemyForwave2() {
        return enemyForwave2;
    }

    public void setPlayer(player player) {
        this.player = player;
    }

    public scene getScene() {
        return scene;
    }

    public void setGameState(int gameState) {
        this.gameState = gameState;
    }


    public int getLose() {
        return lose;
    }
}
