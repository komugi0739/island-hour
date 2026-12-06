package com.oneof.RPG;

import static com.oneof.Tools.*;

public enum Stats{
    MAXHP("最大体力", 100, 10, 7, 13),
    ATK("攻撃力", 20, 5, 2, 7),
    DEF("防御力", 0, 5, 2, 7),
    MAXMP("最大魔素タンク容量", 0, 10, 7, 13),
    MATK("魔・攻撃力", 10, 5, 2, 7),
    MDEF("魔・防御力", 0, 5, 2, 7),
    LUCK("気運", 3, 1, 1, 3);
    
    private final String jpnm;
    private final int bas;
    private final int grow;
    private final int pGdow;
    private final int pGupp;
    
    Stats(String jpnm, int bas, int grow, int pGdow, int pGupp){
        this.jpnm = jpnm;
        this.bas = bas;
        this.grow = grow;
        this.pGdow = pGdow;
        this.pGupp = pGupp;
    }
		
    public String getJpnm(){
        return jpnm;
    }
    public int Bas(){
        return bas;
    }
		
    public String getRange(){
        return String.format("%s 〜 %s", pGdow, pGupp);
    }
		
    public int letEGrow(){
        //log("[Stats](Enemie) %s の上昇量は %s です。（淡白）", jpnm, grow)
        return grow;
    }
    public int letPGrow(){
        int val = random(pGdow, pGupp); //うちの子は下限上限も含むので
        log("[Stats](Player) %s の上昇量を定めるよ！ [%s] -> %s", jpnm, this.getRange(), val);
        return val; //冗長大好き！
    }
}

