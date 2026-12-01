package com.oneof.game;

import com.oneof.Tools;

import java.util.EnumMap;
import java.util.Map;

public class Human{
    String name;
    int star;
    int hp;
    int mp;
    
    EnumMap<Stats, Integer> stats = new EnumMap<>(Stats.class);
    
    Skill ks, ns, ps;
    
    public Human(
        String name,
        Map<Stats, Integer> stats,
        Skill ks, Skill ns, Skill ps
    ){
        this.name = name;
        this.star = 0;
        
        for(Stats stat : oneof.Stats.values()){
            this.stats.put(stat, stat.getBas());
        }
        
        if(stats != null) this.stats.putAll(stats);
        
        this.hp = get(Stats.maxhp);
        this.mp = get(oneof.Stats.maxmp);
        
        this.ks = ks;
        this.ns = ns;
        this.ps = ps;
    }
    
    public Human(String name){
        this(name, null, null, null, null);
    }
    
    public int get(Stats stat){
        return stats.get(stat);
    }
    
    public void set(Stats stat, int value){
        if(stat == Stats.spd && value < 1) value = 1;
        stats.put(stat, value);
    }
    
    public void nanore(){
        Tools.log(String.format(
            "俺の名前は%sだ！！ 体力は%s/%s、攻撃・防御は%s:%s！ 足の速さは%sだ！！",
            name,
            hp,
            get(Stats.maxhp),
            get(Stats.atk),
            get(Stats.def),
            get(Stats.spd)
        ));
    }
}