package main;

import java.awt.*;

public class scene {
    GamePanel gp;
    public int x,y;
    int dryingStain=0;
    int counter=0,counter2=0;
    public boolean deathScene=false;
    long now,time;

    public scene(GamePanel gp){
        this.gp=gp;

    }
    public void showSceneOfDeadEnemy(int x,int y){
        deathScene=true;
        now=0;
        counter=120*4;
        counter2=120*3;
        time=System.currentTimeMillis();
        dryingStain=0;
        this.x=x;
        this.y=y;
    }
    public void draw(Graphics2D g2d){
        if(!deathScene) return;
//        now=System.currentTimeMillis();
//        if(now-time<6000){
//            if(now-time<3000){
//                if(gp.getTileSize()-dryingStain>0){
//                    g2d.setColor(Color.RED);
//                    g2d.fillRect(x+dryingStain,y+(dryingStain/2),gp.getTileSize()-dryingStain,gp.getTileSize()-dryingStain);
//                }
//
//            }
//            dryingStain+=10;
//        }else{
//            deathScene=false;
//            dryingStain=0;
//        }


        if(counter>0&&counter<=(120*4)){
            if(counter2>0&&counter2<=(120*3)){
                if(gp.getTileSize()-dryingStain>0){
                    g2d.setColor(Color.RED);
                    g2d.fillRect(x+dryingStain,y+(dryingStain/2),gp.getTileSize()-dryingStain,gp.getTileSize()-dryingStain);
                }

            }
            counter2--;
            dryingStain+=10;
        }
        counter--;
        if(counter==0){
            deathScene=false;
            dryingStain=0;
        }
    }
}
