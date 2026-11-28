package com.oneof.game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import static oneof.Tools.*;


public class Main{
//    public static Object[] hs = new Object[0]; //要素数が0、を意味するらしい　//←これ、要素数最初の個数から変えれないらしい
    ArrayList<oneof.Human> hs = new ArrayList<>();

    void main(String[] args){
        if(0 < args.length) System.out.println(Arrays.toString(args));
        int x = random(1, 6);
        int y = 1;
        int dmg = x+y;

        log(x);
        delay(900);
        log(dmg);

        //human
        log("〈名前を入力してください〉");
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
         scan.close();
        oneof.Human hero = new oneof.Human(name);
         hero.nanore();

        log(logCol("code", "#ffff80") + "黄色");
        log(logCol("code", "#f0f8ff") + "AliceBlue");
        log(logCol("reset"));
        
        encount(3);
        System.out.println(hs);
    }

    //RPGシステム、行きます
    public void encount(){encount(1);}
    public void encount(int num){
        log(String.format("敵を%s人呼びますね。", num));

        for(int i=0; i<num; i++){
            oneof.Human enemy = oneof.Data.Enemies.get("基本ちゃん").create();
            hs.add(enemy);
        }
    }
}