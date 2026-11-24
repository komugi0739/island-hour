package oneof;
import static oneof.Tools.*;

import java.util.HashMap;
import java.util.Map;

public class Data{
    public static Map<String, Chara_data> Charas = new HashMap<>();
    public static Map<String, Chara_data> Enemies = new HashMap<>();
//    public static Map<String, Buff_data> Buffs = new HashMap<>();
//    public static Map<String, Equip_data> Equips = new HashMap<>();
    
    static {
        Chara_data chara;
        chara = new Chara_data(
            "power",
            "パワーマン",
            "全員を殴り殺すのだ",

            Map.of(),

            // ks
            new Skill(
                "",
                who -> {
                    log("asdasd");
                    return 0;
                }
            ),

            //ns
            new Skill(
                "こんにちは〜",
                who -> {
                    log("殺害");
                    return 0;
                }
            ),
            
            //ps
            new Skill(
                "none",
                who -> {
                    log("未定");
                    return 0;
                }
            )
        );
        Charas.put("power", chara);
        
        //Enemies
        Chara_data enemie;
        enemie = new Chara_data(
            "00001",
            "基本ちゃん",
            "全てが模範的。主にテスト用",
            
            Map.of(),
            
            null,
            
            null,
            
            null
        );
        Enemies.put("基本ちゃん", enemie);
    }
}