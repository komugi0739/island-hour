package com.oneof.RPG;


import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static com.oneof.Tools.*;


public abstract class Human{
    String name;
    int hp;
    int mp;
    
    EnumMap<Stats, Integer> stats = new EnumMap<>(Stats.class);
    List<Buff> buffs = new ArrayList<>();
    List<Act> acts = new ArrayList<>();
    
    Human(String name){
        this.name = name;
        
        //入入
        for(Stats key : Stats.values()){
            stats.put(key, key.Bas());
        }
        
        this.hp = stats.get(Stats.MAXHP);
        this.mp = stats.get(Stats.MAXMP);
    }
    
    public void kaizidana(){ //開示だな
        log("%s[%s] HP:%s/%s 魔素タンク容量:%s/%s 物理:%s|%s 魔法:%s|%s", name, this.getClass().getSimpleName(), hp, stats.get(Stats.MAXHP), mp, stats.get(Stats.MAXMP), stats.get(Stats.ATK), stats.get(Stats.DEF), stats.get(Stats.MATK) , stats.get(Stats.MDEF));
        buffShow();
    }
    
    public int st(Stats key){
        return stats.get(key);
    }
    public int st(String key){
        if("HP".equals(key)) return this.hp;
        if("MP".equals(key)) return this.mp;
        return 0;
    }
    
    public void hendo(Stats key, int val){
        int num = stats.get(key);
        num += val;
        if(Stats.DEF != key && Stats.MDEF != key){
            if(num < 1) num = 1; //防御と魔防は0でもいいかなぁと。
        }

        stats.put(key, num);
    }
    
    public boolean damage(int dmg){
        hp -= dmg;
        
        if(0 < dmg) log("%s は %s のダメージを受けた！", name, dmg);
        else if(dmg < 0) log("%s は %s 回復した！やったね！", name, -dmg); //おそらく反転してると思うので
        else log("しかし なにもおこらなかった！");
        
        if(hp < 0) hp = 0;
        if(hp == 0) return true; // damageを起こした方に「return die(who, are)」をさせる用
        
        return false;
    }
    public boolean heal(int val){
        //ほぼdamageだお
        int dmg = -val; //基本は正の整数で与えられる故、反転
        return damage(val);
    }

    public List<String> actList(){
        return this.acts.stream()
            .map(a -> String.format("%s", a.name))
            .toList();
    }
    
    public abstract void levelUP();


    public boolean buffHas(String name){
        Buff buff = this.buffs.stream()
                .filter(a -> name.equals(a.name))
                .findFirst().orElse(null);
        if(buff == null) return false;
        else return true;
    }
    public List<Buff> buffList(){
        return this.buffs; //これしてstream()して探すとかしたいよね。したわ↑
    }
    public void buffShow(){
        var arr = this.buffs.stream()
                .map(a -> String.format("%s{%s} time:%s", a.name, a.getData().type.getName(), a.time))
                .toList();
        String zenhan = String.format("現在 %s さんの保有しているBuffはこちらです: ", this.name);
        log(zenhan + String.join(", ", arr));
    }

    public boolean turnEnd(Map<String, Object> data){
        //areは引数にしない！欲しけりゃdataに保存するように。

        //buff処理
        for(Buff buff :
            this.buffs.stream()
                .filter(a -> a.getData().type == Buff_data.Type.TURN)
                .toList()){
            buff.decline(1, data);
        }

        //〜〜〜

        return false;
    }
}
