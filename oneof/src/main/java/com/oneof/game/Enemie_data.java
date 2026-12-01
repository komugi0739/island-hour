package com.oneof.game;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

public class Enemie_data{
    String name, desc, flav;
    EnumMap<com.oneof.game.Stats, Integer> stats; //statsの増減。0はわざわざ指定しない。0を指定した場合、そのステータスは0になってしまうので注意
    List<Act> acts = new ArrayList<>();
    
    public Enemie_data(String name, String desc, String flav, EnumMap<oneof.Stats, Integer> stats, List<Act> acts){
        this.name = name;
        this.desc = desc;
        if("0".equals(desc)) this.desc = "(執筆中...)";
        this.flav = flav;
        if("0".equals(flav)) this.flav = ""; //なんなら無しでいいわこんなもん
        this.stats = stats;
        this.acts = acts;
        
    }
    
    public static class Act{
        String name, desc;
        int p; //重み
        oneof.Func_self func;
        
        public Act(String name, String desc, int p, oneof.Func_self func){
            this.name = name;
            this.desc = desc;
            if("0".equals(desc)) this.desc = "(執筆中...)";
            this.p = p;
            this.func = func;
        }
    }
}