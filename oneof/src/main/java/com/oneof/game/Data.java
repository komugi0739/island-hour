package com.oneof.game;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

import static oneof.Tools.log;

public class Data{
    public static Map<String, oneof.Chara_data> Charas = new HashMap<>();
    public static Map<String, oneof.Chara_data> Enemies = new HashMap<>();
    public static Map<String, Buff_data> Buffs = new HashMap<>();
//    public static Map<String, Equip_data> Equips = new HashMap<>();
    
    
    static BuffBuilder buff(String name, String desc, Buff_data.Type type, Buff_data.GB gb) {
        EnumMap<Buff_data.Conds, Buff_data.Efunk> efs = new EnumMap<>(Buff_data.Conds.class);
        return new BuffBuilder(new oneof.Buff_data(name, desc, type, gb, efs), efs);
    }
    
    record BuffBuilder(oneof.Buff_data buff, EnumMap<oneof.Buff_data.Conds, oneof.Buff_data.Efunk> efs) {
        public BuffBuilder on(oneof.Buff_data.Conds cond, oneof.Buff_data.Efunk ef) {
            efs.put(cond, ef);
            return this;
        }
        public void regist() {
            Buffs.put(buff.name, buff);
        }
    }
    
    static {
        Chara_data chara;
        chara = new oneof.Chara_data(
            "power",
            "パワーマン",
            "全員を殴り殺すのだ",

            Map.of(),

            // ks
            new oneof.Skill(
                "暗黒強打",
                who -> {
//                    log("%sあんこくきょうだ をつかった！");
                    System.out.println("%sあんこくきょうだ をつかった！", who.name);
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
        Enemie_data enemie;
        enemie = new Enemie_data(
            "00001",
            "基本ちゃん",
            "全てが模範的。主にテスト用",
            
            Map.of(),
            
            null,
            
            null,
            
            null
        );
        Enemies.put("基本ちゃん", enemie);
    
    
    
    
    
        Buff_data data_buff;
        EnumMap<Buff_data.Conds, Buff_data.Efunk> efs = new EnumMap<>(Buff_data.Conds.class);
        
        
        efs.put(Buff_data.Conds.TURN_END, (who, are, data, buff) -> {
            data.put("固定", true);
            if(damage(who, who, 1, data)) return true;
            return false;
        });
        buff = new Buff_data(
            "致命ウイルス",
            "ターン終了時、1の固定ダメージを受ける。",
            Type.TURN,
            GB.BAD,
            efs
        );
        regist();
        
        efs.put(Buff_data.Conds.FANFARE, (who, are, data, buff) -> {
            //areはこれを付与した人。加害者
            who.stats.atk -= 5;
        });
        efs.put(Buff_data.Conds.TURN_END, (who, are, data, buff) -> {
            //areは...who。同一人物
            data.put("ダメージ", "燃焼");
            if(damage(who, who, 5, data)) return true;
            return false;
        });
        efs.put(Buff_data.Conds.LASTWORD, (who, are, data, buff) -> {
            //areはwho
            who.stats.atk += 5;
        });
        buff = new Buff_data(
            "やけど",
            "ターン終了時5ダメージ。あと攻撃力が5下がる",
            Type.TURN,
            GB.BAD,
            efs
        );
        regist();
    }
    
    private static void regist() {
    }
}