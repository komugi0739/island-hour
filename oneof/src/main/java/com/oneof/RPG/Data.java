package com.oneof.RPG;

import static com.oneof.Tools.*;
import java.util.List;
import java.util.Map;

public class Data{
    public Engine engine;
    public List<Human> humans;
    public Battle battle;

    public final List<Act> ACTS;
    public final List<Buff_data> BUFFS;
    public Data(Engine engine){
        this.engine = engine;
        this.humans = engine.humans;
        this.battle = engine.battle;

        ACTS = List.of(
            new Act("斬り付ける", 0, Map.of("所持武器種","剣"),
                "対象に自身の攻撃力の80%分のダメージを与える。",
                who -> {
                    Human are = targetEnemie();
                    if(are == null) return true; //おそらく全滅
                    if(battle.attack(who, are, 80, Battle.Tri.PH, Map.of())) return true;
                    return false;
                }
            ),
            new Act("つばめ斬り", 0, Map.of("所持武器種","剣"),
                "対象に自身の攻撃力の75%分のダメージを2度与える。しかし、攻撃ごとの命中率は80%", //←わかりにくい
                who -> {
                    for(int i=0; i<2; i++){
                        if(!hit(80)){
                            log("MISS");
                            continue;
                        }
                        Human are = targetEnemie();
                        if(are == null) return true;
                        if(battle.attack(who, are, 75, Battle.Tri.PH, Map.of())) return true;
                    }
                    return false;
                }
            ),
            new Act("踏み込み斬り", 0, Map.of("所持武器種","剣"),
                "対象に自身の攻撃力300%のダメージを与える。しかし、けっこうな確率で避けられる。",
                who -> {
                    if(!hit(30)){ //命中率30%
                        log("MISS");
                        return false;
                    }
                    Human are = targetEnemie();
                    if(are == null) return true;
                    if(battle.attack(who, are, 300, Battle.Tri.PH, Map.of())) return true;
                    return false;
                }
            )
        );
        BUFFS = List.of(
            new Buff_data("毒", Buff_data.Type.TURN,
                "ターン終了時に、自身の最大HPの3%分のダメージを受ける。",
                Map.of(
                    Happen.TURN_END,
                    (buff, who, are, data) -> {
                        int dmg = (int) Math.floor(who.st(Stats.MAXHP)*0.80);
                        data.put("攻撃者", "病原体");
                        if(who.damage(dmg)) return true;
                        return false;
                    }
                )
            )
        );
    }

    private Human targetEnemie(){
        //この簡易型は今だけ。いつかは複数になるので自由選択式への移行を推奨
        return humans.stream()
            //.filter(a -> "Enemie".equals(a.getClass().getSimpleName()))
            .filter(a -> a instanceof Enemie)
            .findFirst().orElse(null);
    }
    public Act findActs(String name){
        return ACTS.stream()
            .filter(a -> name.equals(a.name))
            .findFirst().orElse(null);
    }
    public Buff_data findBuffs(String name){
        return BUFFS.stream()
            .filter(a -> name.equals(a.name))
            .findFirst().orElse(null);
    }
}
