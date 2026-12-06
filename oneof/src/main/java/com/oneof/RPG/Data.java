package com.oneof.RPG;

import java.util.List;
import java.util.Map;

public class Data{
    public List<Human> humans;
    public Data(Engine engine){
        humans = engine.humans;
    }
    
    public final List<Act> ACTS = List.of(
        new Act("斬り付ける", 0, Map.of("所持武器種","剣"),
            who -> {
                Human are = humans.stream()
                    .filter(a -> "Enemie".equals(a.getClass().getSimpleName()))
                    .findFirst().orElse(null);
                if(are == null) return true; //おそらく全滅
                if(Battle.attack(who, are, 80, Battle.Tri.PH)) return true;
                return false;
            }
        )
    );
}
