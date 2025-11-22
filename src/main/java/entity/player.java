package entity;

import main.GamePanel;
import main.orginaizingTool;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

public class player extends entity{
    int counter=0;


    public player(GamePanel gp) {
        super(gp);
        initPlayer();
    }


    public void initPlayer(){
        entityX=gp.getScreenWidth()/2;
        entityY=gp.getScreenHeight()-100;
        touchingPlace=new Rectangle(entityX+gp.getTileSize()/4,entityY,gp.getTileSize()-46,gp.getTileSize()-10);

        solidAreaDefaultX=touchingPlace.x+100;
        solidAreaDefaultY= touchingPlace.y;
        try {
            entityImage=ImageIO.read(getClass().getResourceAsStream("/player/player.png"));
            entityImage = new orginaizingTool().scaleImage(entityImage,gp.getTileSize(),gp.getTileSize());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void draw(Graphics2D g2d){
        g2d.drawImage(entityImage,entityX,entityY,null);
    }

    @Override
    public void update(){
        if(gp.getEventH().upPressed||gp.getEventH().downPressed||gp.getEventH().leftPressed||gp.getEventH().rightPressed) {
//            System.out.println("U:" + gp.getEventH().upPressed + "\n" + "D:" + gp.getEventH().downPressed + "\n" + "L:" + gp.getEventH().leftPressed + "\n" + "R:" + gp.getEventH().rightPressed);
            if (gp.getEventH().upPressed) {
                motion = "up";
            }
            if (gp.getEventH().leftPressed) {
                motion = "left";
            }
            if (gp.getEventH().rightPressed) {
                motion = "right";
            }
            if (gp.getEventH().downPressed) {
                motion = "down";
            }
            isTouched=false;
            gp.collision.touchedEdges(this);
            if(!isTouched) {
                switch (motion) {
                    case "up" -> {
                        entityY -= speed;
                        touchingPlace.y=entityY;
                    }
                    case "left" -> {
                        entityX -= speed;
                        touchingPlace.x=entityX+gp.getTileSize()/4;
                    }
                    case "right" -> {
                        entityX += speed;
                        touchingPlace.x=entityX+gp.getTileSize()/4;
                    }
                    case "down" -> {
                        entityY += speed;
                        touchingPlace.y=entityY;
                    }
                }


            }
        }
    }

}
