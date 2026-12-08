package com.oneof.RPG;

public enum Happen{
    FANFARE("この状態が付与された際に発動する効果"),
    LASTWORD("この状態が解消された時に発動する効果。まれに発動しないが、それはバグだ"),
    ATTACK_PRE("攻撃準備段階で発動する効果。"),
    ATTACK_ING("攻撃直前で発動する効果。何があったっけ"),
    ATTACK_ED("攻撃後に発動する効果。"),
    TURN_START("自身のターン開始時に発動する効果。"),
    TURN_END("自身のターン終了時に発動する効果。");

    private final String desc;

    Happen(String desc){
        this.desc = desc;
    }

    public String setumayDuty(){ //説明責任
        return this.desc;
    }
}