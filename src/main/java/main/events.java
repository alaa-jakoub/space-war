package main;

import entity.bullet;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class events implements KeyListener {
    public boolean upPressed=false,downPressed=false,rightPressed=false,leftPressed=false;
    GamePanel gp;
    boolean onCoolDown=false;
    int CooldDownCounter=0;
    boolean pause=true;
    public events(GamePanel gp) {
        this.gp=gp;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()){
            case(KeyEvent.VK_DOWN) : {
                downPressed=true;
                break;
            }

            case(KeyEvent.VK_UP) : {
                upPressed=true;
                break;
            }

            case(KeyEvent.VK_RIGHT) : {
                rightPressed=true;
                break;
            }

            case(KeyEvent.VK_LEFT) : {
                leftPressed =true;
                break;
            }

        }

        if(e.getKeyCode()==KeyEvent.VK_SPACE){
            if(gp.getBullets().size()==0) {
//                if (CooldDownCounter == 10 && !onCoolDown) {
                    gp.getBullets().add(new bullet(gp, gp.getPlayer().getEntityX() + 48, gp.getPlayer().getEntityY()));
//                    CooldDownCounter = 0;
//                } else {
//                    onCoolDown = true;
//                    CooldDownCounter += 10;
//                    if (CooldDownCounter == 10) {
//                        onCoolDown = false;
//                    }
//                }
            }
        }

        if(e.getKeyCode()==KeyEvent.VK_ESCAPE){
            pause=!pause;
            if(pause)
                gp.setGameState(gp.getPaused());
            else
                gp.setGameState(gp.getPlaying());
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()){
            case(KeyEvent.VK_DOWN) : {
                downPressed=false;
                break;
            }
            case(KeyEvent.VK_UP) : {
                upPressed=false;
                break;
            }
            case(KeyEvent.VK_RIGHT) : {
                rightPressed=false;
                break;
            }
            case(KeyEvent.VK_LEFT) : {
                leftPressed =false;
                break;
            }
        }
    }
}
