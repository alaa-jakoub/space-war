package main;

import entity.enemy;
import entity.enemyForwave1;
import entity.enemyForwave2;

import java.awt.*;

public class spawner {
    GamePanel gp;
    int time=0,counter=0;
    public spawner(GamePanel gp){
        this.gp=gp;
        time=120*4;
        counter=time;
    }

    public void update(){
        if(counter==0||(gp.getEnemy().isEmpty()&&gp.getEnemyForwave1().isEmpty()&&gp.getEnemyForwave2().isEmpty())){
            if(gp.kills>=0&&gp.kills<=5) {
                gp.damage=1;
                gp.getEnemyForwave2().add(new enemyForwave2(gp, gp.random.nextInt(gp.getTileSize(), gp.getScreenWidth() - gp.getTileSize()), gp.random.nextInt(gp.getTileSize(), (gp.getScreenHeight() / 2) - gp.getTileSize())));
            }
            else if(gp.kills>=5&&gp.kills<=20){
                gp.damage=2;
                gp.getEnemyForwave1().add(new enemyForwave1(gp,gp.random.nextInt(gp.getTileSize(),gp.getScreenWidth()-gp.getTileSize()),gp.random.nextInt(gp.getTileSize(),(gp.getScreenHeight()/2)-gp.getTileSize())));
                gp.getEnemyForwave2().add(new enemyForwave2(gp,gp.random.nextInt(gp.getTileSize(),gp.getScreenWidth()-gp.getTileSize()),gp.random.nextInt(gp.getTileSize(),(gp.getScreenHeight()/2)-gp.getTileSize())));

            }
            else if(gp.kills>=20&&gp.kills<=40){
                gp.damage=10;
                gp.getEnemyForwave1().add(new enemyForwave1(gp,gp.random.nextInt(gp.getTileSize(),gp.getScreenWidth()-gp.getTileSize()),gp.random.nextInt(gp.getTileSize(),(gp.getScreenHeight()/2)-gp.getTileSize())));
                gp.getEnemyForwave2().add(new enemyForwave2(gp,gp.random.nextInt(gp.getTileSize(),gp.getScreenWidth()-gp.getTileSize()),gp.random.nextInt(gp.getTileSize(),(gp.getScreenHeight()/2)-gp.getTileSize())));
                gp.getEnemy().add(new enemy(gp,gp.random.nextInt(gp.getTileSize(),gp.getScreenWidth()-gp.getTileSize()),gp.random.nextInt(gp.getTileSize(),(gp.getScreenHeight()/2)-gp.getTileSize())));

            }if(gp.kills>=40){//Khalid difficulty
                gp.difficulty=2;
                gp.damage=25;
                gp.getEnemyForwave1().add(new enemyForwave1(gp,gp.random.nextInt(gp.getTileSize(),gp.getScreenWidth()-gp.getTileSize()),gp.random.nextInt(gp.getTileSize(),(gp.getScreenHeight()/2)-gp.getTileSize())));
                gp.getEnemyForwave2().add(new enemyForwave2(gp,gp.random.nextInt(gp.getTileSize(),gp.getScreenWidth()-gp.getTileSize()),gp.random.nextInt(gp.getTileSize(),(gp.getScreenHeight()/2)-gp.getTileSize())));
                gp.getEnemy().add(new enemy(gp,gp.random.nextInt(gp.getTileSize(),gp.getScreenWidth()-gp.getTileSize()),gp.random.nextInt(gp.getTileSize(),(gp.getScreenHeight()/2)-gp.getTileSize())));
                gp.getEnemyForwave1().add(new enemyForwave1(gp,gp.random.nextInt(gp.getTileSize(),gp.getScreenWidth()-gp.getTileSize()),gp.random.nextInt(gp.getTileSize(),(gp.getScreenHeight()/2)-gp.getTileSize())));
                gp.getEnemyForwave2().add(new enemyForwave2(gp,gp.random.nextInt(gp.getTileSize(),gp.getScreenWidth()-gp.getTileSize()),gp.random.nextInt(gp.getTileSize(),(gp.getScreenHeight()/2)-gp.getTileSize())));
                gp.getEnemy().add(new enemy(gp,gp.random.nextInt(gp.getTileSize(),gp.getScreenWidth()-gp.getTileSize()),gp.random.nextInt(gp.getTileSize(),(gp.getScreenHeight()/2)-gp.getTileSize())));
            }
            counter=time;
        }else{
            counter--;
        }
    }
    public void draw(Graphics2D g2d){

    }
}
