package com.oneof.RPG;

import java.util.Map;

import static com.oneof.Tools.*;

public class Buff_data{
    public interface Func{
        abstract boolean execute(Buff buff, Human who, Human are, Map<String, Object> data);
    }
    public enum Type{
        STACK("stack", "減少理由は「モノニヨル」。"),
        TURN("turn", "一律でターン終了時に1減少する。本質的にはstackと同じ。");
        
        private final String id;
        private final String because;
        
        Type(String id, String because){
            this.id = id;
            this.because = because;
        }
        
        public String getName(){
            return this.id;
        }
        public String getBecause(){
            return this.because;
        }
    }
    
    String name;
    Type type;
    String desc;
    Map<Happen, Func> funcs;
    public Buff_data(String name, Type type, String desc,  Map<Happen, Func> funcs){
        this.name = name;
        this.type = type;
        this.desc = desc;
        this.funcs = funcs;
    }
    
    public Func wuzzat(Happen key){
        return funcs.get(key);
    }
}