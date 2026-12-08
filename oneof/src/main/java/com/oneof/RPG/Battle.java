package com.oneof.RPG;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import static com.oneof.Tools.log;

public class Battle {
    public List<Human> humans;
    public Scanner scan;
    public Battle(Engine engine){
        this.humans = engine.humans;
        this.scan = engine.scan;
    }
    
    //enum
    public enum Tri{
        PH("物理"),
        MG("魔法"),
        CN("間接");
        
        private final String jpnm;
        
        private Tri(String jpnm){
            this.jpnm = jpnm;
        }
        
        public String getJpnm(){
            return jpnm;
        }
    }

    public static void log(Object text, Object... args){
        if("MISS".equals(text)) text = "しかし 避けられてしまった！";
        System.out.printf("[Class名]" + (String.valueOf(text)) + "%n", args);
    }

    //コマンド ~コナミコマンドって使い古されててもうおもんないよな~
    public int selecter(String phase){
        
        
        log("行動を選択してください。");
        int res = scan.nextInt();
        return res;
    }
    
    //戦え！
    public static boolean attack(Human who, Human are, int voi, Tri tri, Map<String, Object> data){
        //voi: 倍率　tri: trinity()
        int atk = who.st(Stats.ATK);
        
        int def = who.st(Stats.DEF);
        
        int dmg = atk - def;
        
        if(are.damage(dmg)) return true;
        return false;
    }
    public static boolean attack(Human who, Human are, int voi, Tri tri){
        var data = new HashMap<String, Object>();
        return attack(who, are, voi, tri, data);
    }
    
    //turn
    
    
}
