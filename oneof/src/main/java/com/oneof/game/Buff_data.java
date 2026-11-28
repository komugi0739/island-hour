package com.oneof.game;

import oneof.Human;

import java.util.*;

public class Buff_data{
    enum Type { TURN, STACK }
    enum GB { GOOD, BAD, SOSO } //←革命
    enum Conds {
        FANFARE("付与された最初に発動"),
        LASTWORD("消滅したときに発動"),
        ATTACK_PRE("攻撃開始前に発動"),
        ATTACK_ING("攻撃でダメージを与える直前に発動"),
        ATTACK_ED("攻撃終了後に発動"),
        TURN_START("ターン開始時に発動"),
        TURN_END("ターン終了時に発動");
        
        private final String desc;
        
        Conds(String desc){
            this.desc = desc;
        }
        
        public String getDesc(){
            return desc;
        }
    }
    
    String name, desc;
    Type type;
    GB gb;
    EnumMap<Conds, Efunk> efs = new EnumMap<>(Conds.class);
    
    Buff_data(String name, String desc, Type type, GB gb, EnumMap<Conds, Efunk> efs){
        this.name = name;
        this.desc = desc;
        if("0".equals(desc)) this.desc = "(執筆中...)";
        this.type = type;
        this.gb = gb;
        this.efs = efs;
    }
    
    public interface Efunk{
        Boolean func(Human who, Human are, Map<String, Object> data, Buff buff); //抽象メソッド、ですわね
    }
}