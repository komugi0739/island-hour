
package com.oneof.RPG;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import static com.oneof.Tools.*;

public class Battle {
    private final List<Human> humans;
    private final Data DATA;
    private final Scanner scan;
    public Battle(Engine engine){
        this.humans = engine.humans;
        this.scan = engine.scan;
        this.DATA = engine.data;
    }


    //enum
    public enum Tri{
        PH("物理"),
        MG("魔法"),
        CN("間接");
        
        private final String jpnm;
        
        private Tri(String jpnm){
            this.jpnm = jpnm;
        }
        
        public String getJpnm(){
            return jpnm;
        }
    }
    public enum Phase{
        ZERO,
        ACTS,
        MAGS,
        TOOL
    }
    
    //コマンド ~コナミコマンドって使い古されててもうおもんないよな~
    public int selecter(Human who, Phase phase, List<String> list){
        jump:{
            if(!list.isEmpty()) break jump; //皆こう思うだろう。「それifでよくね？」...それな。
            switch(phase){
                case Phase.ZERO:{
                    list = List.of("acts", "magics", "tools", "run");
                    break;
                }
                case Phase.ACTS:{
                    list = who.actList();
                    break;
                }
                case Phase.MAGS:{
                    //list = who.magicList();
                    list = List.of("0", "0", "0");
                    break;
                }
                case Phase.TOOL:{
                    //list = who.toolList();
                    list = List.of("0", "0", "0");
                    break;
                }
                
                default: {
                    log("えぇ？listも渡されてないのにPhaseもnullなの？！");
                    log("最悪親でウケる");
                    log("とりまこれあげる。メインのやつ。");
                    return selecter(who, Phase.ZERO);
                }
            }
        }

        log("行動を選択してください。");
        log("[0]%s [1]%s [2]%s [3]%s");
        int res;
        while(true){
            res = scan.nextInt(); //0 1 2 3

            if(0 <= res && res <= 3) break;
            String text = "不正";
             if(hit(10)) text = "歪";
            log(logCol(String.format("入力された値が%sです", text)));
        }
        return res;
    }
    public int selecter(Human who, Phase phase){
        return selecter(who, phase, List.of());
    }
    
    //戦え！
    public static boolean attack(Human who, Human are, int voi, Tri tri, Map<String, Object> data){
        //voi: 倍率　tri: trinity()
        int atk = who.st(Stats.ATK);
        
        int def = who.st(Stats.DEF);
        
        int dmg = atk - def;
        
        if(are.damage(dmg)) return true;
        return false;
    }
    public static boolean attack(Human who, Human are, int voi, Tri tri){
        var data = new HashMap<String, Object>();
        return attack(who, are, voi, tri, data);
    }
    
    //turn
    public boolean turnEnd(Human who, Map<String, Object> data){
        //ここでのareは引数にしない！欲しけりゃdataに保存するように。
        
        //buff処理
        for(Buff buff : who.buffList()){
            Buff_data buffData = DATA.findBuffs(buff.name);
            Buff_data.Func func = buffData.wuzzat(Happen.TURN_END);
            if(func != null) func.execute(buff, who, null, data);
            
            if(buff.getData().type == Buff_data.Type.TURN) buff.decline(1, data);
            //↑buffListはList<Buff>を渡すやつ。ちゃんとHumansの方に反映される...??
        }
        
        //〜〜〜
        
        return false;
    }
    
}
