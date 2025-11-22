package main;

import entity.*;

public class Collision {
    GamePanel gp;
    public boolean leftTouched=false,rightTouched=false,upTouched=false,downTouched=false;
    int x,y;
    public Collision(GamePanel gp){
        this.gp=gp;
    }
    public void touchedEdges(entity entity){
        entity.getTouchingPlace().x=entity.getEntityX()+20;
        entity.getTouchingPlace().y=entity.getEntityY()+10;

        switch(entity.motion) {
            case ("up"): {
                entity.getTouchingPlace().y-=entity.getSpeed();
                if(entity.getTouchingPlace().intersects(gp.north)){

                    entity.setTouched(true);

                }else if(entity.getTouchingPlace().intersects(gp.mid)){
                    entity.setTouched(true);
                }
                break;
            }
            case ("down"): {
                entity.getTouchingPlace().y+=entity.getSpeed();
                if(entity.getTouchingPlace().intersects(gp.south)){
                    entity.setTouched(true);
                }
                else if(entity.getTouchingPlace().intersects(gp.mid)){
                    entity.setTouched(true);
                }
                break;
            }
            case ("left"): {
                entity.getTouchingPlace().x-=entity.getSpeed();
                if(entity.getTouchingPlace().intersects(gp.west)){
                    entity.setTouched(true);
                }
                break;
            }
            case ("right"): {
                entity.getTouchingPlace().x+=entity.getSpeed();
                if(entity.getTouchingPlace().intersects(gp.east)){
                    entity.setTouched(true);
                }
                break;
            }


        }
//        entity.getTouchingPlace().x=entity.solidAreaDefaultX;
//        entity.getTouchingPlace().y=entity.solidAreaDefaultY;
    }

    public void enemyTouchedEdges(entity entity) {


        if(entity.getTouchingPlace().intersects(gp.north)){
            gp.getEnemy().get(gp.index).dy=gp.getEnemy().get(gp.index).getRandom().nextInt(8,12);

        }
        if(entity.getTouchingPlace().intersects(gp.mid)){
            gp.getEnemy().get(gp.index).dy=gp.getEnemy().get(gp.index).getRandom().nextInt(8,12);
            gp.getEnemy().get(gp.index).dy=-1*gp.getEnemy().get(gp.index).dy;

        }
        if(entity.getTouchingPlace().intersects(gp.west)){
            gp.getEnemy().get(gp.index).dx=gp.getEnemy().get(gp.index).getRandom().nextInt(8,12);

        }
        if(entity.getTouchingPlace().intersects(gp.east)){
            gp.getEnemy().get(gp.index).dx=gp.getEnemy().get(gp.index).getRandom().nextInt(8,12);
            gp.getEnemy().get(gp.index).dx=-1*gp.getEnemy().get(gp.index).dx;

        }

        entity.getTouchingPlace().x+=gp.getEnemy().get(gp.index).dx;
        entity.getTouchingPlace().y+=gp.getEnemy().get(gp.index).dy;


    }

    public void enemyWave1TouchedEdges(entity entity) {


        if(entity.getTouchingPlace().intersects(gp.north)){
            gp.getEnemyForwave1().get(gp.index1).dy= gp.getEnemyForwave1().get(gp.index1).getRandom().nextInt(8,12);


        }
        if(entity.getTouchingPlace().intersects(gp.mid)){
            gp.getEnemyForwave1().get(gp.index1).dy= gp.getEnemyForwave1().get(gp.index1).getRandom().nextInt(8,12);
            gp.getEnemyForwave1().get(gp.index1).dy=-1* gp.getEnemyForwave1().get(gp.index1).dy;

        }
        if(entity.getTouchingPlace().intersects(gp.west)){
            gp.getEnemyForwave1().get(gp.index1).dx= gp.getEnemyForwave1().get(gp.index1).getRandom().nextInt(8,12);


        }
        if(entity.getTouchingPlace().intersects(gp.east)){
            gp.getEnemyForwave1().get(gp.index1).dx= gp.getEnemyForwave1().get(gp.index1).getRandom().nextInt(8,12);
            gp.getEnemyForwave1().get(gp.index1).dx=-1* gp.getEnemyForwave1().get(gp.index1).dx;

        }

        entity.getTouchingPlace().x+= gp.getEnemyForwave1().get(gp.index1).dx;
//        entity.getTouchingPlace().y+= gp.getEnemyForwave1().get(gp.index1).dy;


    }

    public void enemyWave2TouchedEdges(entity entity) {


        if(entity.getTouchingPlace().intersects(gp.north)){
            gp.getEnemyForwave2().get(gp.index2).dy= gp.getEnemyForwave2().get(gp.index2).getRandom().nextInt(8,12);


        }
        if(entity.getTouchingPlace().intersects(gp.mid)){
            gp.getEnemyForwave2().get(gp.index2).dy= gp.getEnemyForwave2().get(gp.index2).getRandom().nextInt(8,12);
            gp.getEnemyForwave2().get(gp.index2).dy=-1* gp.getEnemyForwave2().get(gp.index2).dy;

        }
        if(entity.getTouchingPlace().intersects(gp.west)){
            gp.getEnemyForwave2().get(gp.index2).dx= gp.getEnemyForwave2().get(gp.index2).getRandom().nextInt(8,12);


        }
        if(entity.getTouchingPlace().intersects(gp.east)){
            gp.getEnemyForwave2().get(gp.index2).dx= gp.getEnemyForwave2().get(gp.index2).getRandom().nextInt(8,12);
            gp.getEnemyForwave2().get(gp.index2).dx=-1* gp.getEnemyForwave2().get(gp.index2).dx;

        }


        entity.getTouchingPlace().y+= gp.getEnemyForwave2().get(gp.index2).dy;


    }

    public void bulletCollision(bullet bullet){
       if(bullet!=null){
           if(bullet.getTouchingPlace().intersects(gp.north)){
               gp.getBullets().remove(bullet);
           }
       }
    }

    public void enemyDontMiss(bullet bullet){
        for (int i = 0; i < gp.getEnemy().size(); i++) {
            if (bullet.getTouchingPlace().intersects(gp.getEnemy().get(i).getTouchingPlace())) {
                x=gp.getEnemy().get(i).getEntityX();
                y=gp.getEnemy().get(i).getEntityY();
                gp.getEnemy().remove(i);
                gp.getBullets().remove(bullet);
                gp.getScene().showSceneOfDeadEnemy(x,y);
                gp.kills++;
                return;
            }
        }
    }

    public void enemy1DontMiss(bullet bullet){
        for (int i = 0; i < gp.getEnemyForwave1().size(); i++) {
            if (bullet.getTouchingPlace().intersects(gp.getEnemyForwave1().get(i).getTouchingPlace())) {
                x=gp.getEnemyForwave1().get(i).getEntityX();
                y=gp.getEnemyForwave1().get(i).getEntityY();
                gp.getEnemyForwave1().remove(i);
                gp.getBullets().remove(bullet);
                gp.getScene().showSceneOfDeadEnemy(x,y);
                gp.kills++;
                return;
            }
        }
    }

    public void enemy2DontMiss(bullet bullet){
        for (int i = 0; i < gp.getEnemyForwave2().size(); i++) {
            if (bullet.getTouchingPlace().intersects(gp.getEnemyForwave2().get(i).getTouchingPlace())) {
                x=gp.getEnemyForwave2().get(i).getEntityX();
                y=gp.getEnemyForwave2().get(i).getEntityY();
                gp.getEnemyForwave2().remove(i);
                gp.getBullets().remove(bullet);
                gp.getScene().showSceneOfDeadEnemy(x,y);
                gp.kills++;
                return;
            }
        }
    }


    public void enemyBulletCollision(enemyBullets bullet){
        if(bullet!=null){
            if(bullet.getTouchingPlace().intersects(gp.south)){
                gp.getEnemyBullets().remove(bullet);
            }
            if(bullet.getTouchingPlace().intersects(gp.getPlayer().getTouchingPlace())){
                gp.getPlayer().health-=gp.damage;
                gp.getEnemyBullets().remove(bullet);
            }
        }
    }

}
