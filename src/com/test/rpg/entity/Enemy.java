package com.test.rpg.entity;

public class Enemy {
    public int hp = 30;
    public int maxHp;
    public int ap = 3;

    public void attack(Player player){
        player.hp -= ap;
    }
}
