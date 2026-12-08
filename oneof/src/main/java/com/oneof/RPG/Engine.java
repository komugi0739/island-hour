package com.oneof.RPG;

import java.util.*;

import static com.oneof.Tools.log;

public class Engine {
    public Data data;
    public Battle battle;
    public Buff buff;
    
    
    //変数エリア
    public List<Human> humans = new ArrayList<>();
    public Scanner scan = new Scanner(System.in); //これ合法かわかんないけど好き。public化
    
    public void start(){
        log("こちらEngine、任務の概要を確認。これより作戦を実行する");

        data = new Data(this);
        battle = new Battle(this);
        buff = new Buff(this);


        
        log("〈名前を入力してください〉");
        String name = scan.nextLine();
         scan.close();
        if("".equals(name)) name = "コロスゾ星人"; //どんな名前やねん
        
        Human p = new Player(name);
         p.kaizidana();
        
        encount();
    }
    
    
    //publicいらん疑惑、あります
    public void encount(int num){
        RanNames ranName = new RanNames();
        ranName.reload();
        
        log("敵さんを召喚するね");
        for(int i=0; i<num; i++){
            String name = ranName.pickup();
            Human e = new Enemie(name);
            e.kaizidana();
            humans.add(e);
        }
    }
    public void encount(){
        encount(1);
    }
}
