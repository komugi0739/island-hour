package com.oneof.RPG;

import java.util.Map;

public class Buff{
    Data data;
    public Buff(Engine engine){
        data = engine.data;
    }

    //こっちは実装用クラス
    String name;
    int time;

    public Buff_data getData(){
        return data.BUFFS.stream()
            .filter(a -> this.name.equals(a.name))
            .findFirst().orElse(null);
    }

    public void timeAdd(int num, Map<String, Object> data){
        this.time += num;
    }
    public void decline(int num, Map<String, Object> data){
        timeAdd(-num, data);
    }
}