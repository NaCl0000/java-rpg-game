package com.test.rpg.entity;

public class Player {
    public int hp = 100;
    public int maxHp;
    public int ap = 10;
    
    public void attack(Enemy enemy){
            enemy.hp -= ap;
    }

    public void heal(){
        hp += 10;

    }
}
