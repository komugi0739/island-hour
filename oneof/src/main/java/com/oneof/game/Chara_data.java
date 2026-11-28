package com.oneof.game;

import java.util.EnumMap;
import java.util.Map;

public class Chara_data {
    String name, jpnm, desc;
    EnumMap<Stats, Integer> stats = new EnumMap<>(Stats.class);
    
    Skill ks, ns, ps;
    
    public Chara_data(
        String name, String jpnm, String desc,
        Map<Stats, Integer> stats,
        Skill ks, Skill ns, Skill ps
    ){
        this.name = name;
        this.jpnm = jpnm;
         if("0".equals(jpnm)) this.jpnm = "(未定)";
        this.desc = desc;
         if("0".equals(desc)) this.desc = "(執筆中...)";
        
        // 全ステータスを基礎値で初期化 らしい
        for(Stats stat : Stats.values()){
            this.stats.put(stat, stat.getBas());
        }
        
        // 指定されたステータスだけ上書き
        if(stats != null) this.stats.putAll(stats);
        
        this.ks = ks;
        this.ns = ns;
        this.ps = ps;
    }
    
    public Human create(){
        return new Human(name, stats, ks, ns, ps);
    }
}