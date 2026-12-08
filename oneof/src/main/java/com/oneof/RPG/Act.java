package com.oneof.RPG;

import java.util.Map;
import java.util.function.Predicate;

public class Act{
    public interface FuncOne{
        public abstract boolean execute(Human who);
    }
    
    String name;
    int mp;
//    Engine.Tri tri;
    Map<String, String> cond; //条件。この中に1つでも適合しないものがあれば（!some）使用不可になる
    String desc;
    Predicate<Human> func;
    
    public Act(String name, int mp, Map<String, String> cond, String desc, Predicate<Human> func){
        this.name = name;
        this.mp = mp;
        this.cond = cond;
        this.desc = desc;
        this.func = func;
    }
    
    public boolean execute(Human who){
        return func.test(who);
    }
}
