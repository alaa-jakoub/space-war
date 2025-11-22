package entity;

import main.GamePanel;
import main.orginaizingTool;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.Random;

public class enemyForwave1 extends entity{
    private Random random=new Random();
    public int dx=8,dy=9,cooldown=0,shootCoolDown=0;
    public int shootingDelay=0;

    public enemyForwave1(GamePanel gp, int x, int y) {
        super(gp);
        enemyInit(x,y);
    }
    public void enemyInit(int startingPosX,int startingPosY){
        entityX=startingPosX;
        entityY=startingPosY;
        shootingDelay=120;
        touchingPlace=new Rectangle(entityX+10,entityY,gp.getTileSize()-26,gp.getTileSize()-26);
        try{
            entityImage= ImageIO.read(getClass().getResourceAsStream("/enemy/enemy.png"));
            entityImage=new orginaizingTool().scaleImage(entityImage,gp.getTileSize(),gp.getTileSize());
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    @Override
    public void draw(Graphics2D g2d){
        g2d.drawImage(entityImage,entityX,entityY,null);
    }

    @Override
    public void update() {
        if(shootCoolDown==0){
            shoot();
            if(gp.kills>=15)
                shootingDelay=random.nextInt(60,120);
            shootCoolDown=shootingDelay;
        }else{
            shootCoolDown--;
        }
        if (cooldown == gp.difficulty){
            gp.collision.enemyWave1TouchedEdges(this);
            entityX += dx;

            cooldown = 0;
        }else{
            cooldown++;

        }


    }

    public void shoot(){
        gp.getEnemyBullets().add(new enemyBullets(gp,gp.getEnemyForwave1().get(gp.index1).entityX+48,gp.getEnemyForwave1().get(gp.index1).entityY+96));
    }

    public Random getRandom() {
        return random;
    }
}
