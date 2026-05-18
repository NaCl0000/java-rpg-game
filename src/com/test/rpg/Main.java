package com.test.rpg;

import com.test.rpg.entity.Enemy;
import com.test.rpg.entity.Player;

public class Main {

    public static void main(String[] args){
        Player player = new Player();
        Enemy enemy = new Enemy();

        while(true){
        System.out.println("PLAYER HP：" + player.hp);
        System.out.println("ENEMY HP：" + enemy.hp);
        
        System.out.println("コマンドを入力してください");
        int command = new java.util.Scanner(System.in).nextInt();

        switch (command) {
            case 1:
                player.attack(enemy);
                break;
            case 2:
                player.heal();
                break;
        }

        if (enemy.hp <= 0){
            break;
        }else{
            enemy.attack(player);
        }

        }
    }

    
}
