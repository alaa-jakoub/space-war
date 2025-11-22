package entity;

import main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class entity {
    final int speed =10;
    GamePanel gp;
    int entityX=0,entityY=0;
    BufferedImage entityImage=null;
    boolean isTouched=false;
    public int solidAreaDefaultX,solidAreaDefaultY;
    Rectangle touchingPlace=new Rectangle(0,0,96,96);
    public String motion="";
    public double health=100;


    public entity(GamePanel gp){
        this.gp=gp;
    }
    public void update(){}
    public void draw(Graphics2D g2d){}

    public boolean isTouched() {
        return isTouched;
    }

    public Rectangle getTouchingPlace() {
        return touchingPlace;
    }

    public void setGp(GamePanel gp) {
        this.gp = gp;
    }

    public void setTouchingPlace(Rectangle touchingPlace) {
        this.touchingPlace = touchingPlace;
    }

    public void setTouched(boolean touched) {
        isTouched = touched;
    }

    public int getEntityX() {
        return entityX;
    }

    public int getEntityY() {
        return entityY;
    }

    public int getSpeed() {
        return speed;
    }
}
