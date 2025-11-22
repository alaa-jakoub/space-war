package entity;

import main.GamePanel;

import java.awt.*;

public class bullet extends entity{
    Rectangle bullets;
    public int bulletSpeed=15;

    public bullet(GamePanel gp,int x,int y) {
        super(gp);
        bullets=new Rectangle(x,y,10,10);
        touchingPlace=new Rectangle(x,y,10,10);
    }

    @Override
    public void draw(Graphics2D g2d){
        g2d.setPaint(new GradientPaint(0.1f,0.2f,Color.black,5,6,Color.WHITE));
        g2d.fill(bullets);
    }

    @Override
    public void update(){
        bullets.y-=bulletSpeed;
        touchingPlace.y=bullets.y;
        gp.collision.enemyDontMiss(this);
        gp.collision.enemy1DontMiss(this);
        gp.collision.enemy2DontMiss(this);
        gp.collision.bulletCollision(this);

    }
}
