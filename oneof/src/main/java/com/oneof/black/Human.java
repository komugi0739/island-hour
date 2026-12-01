package com.oneof.black;

import java.util.ArrayList;
import java.util.List;

public abstract class Human {
    private final List<Card> hand = new ArrayList<>();
    private int sum = 0;
    
    //String cam; //playerかdealer
    String name; //基本なし。要望あらばプレイヤーは可
    public Human(String name){
        this.name = name;
    }
    
    public void draw(){
        Card card = Main.deck.draw();
        hand.add(card);
    }
    
    public void tekiou(){
        //合算
        sum = 0;
        for(Card card : hand){
            int num = card.num;
            sum += num;
        }
        System.out.printf("現在の値[%s]: %s \n", this.name, sum);
    }
    
    public int getSum(){
        tekiou();
        return sum;
    }
}
