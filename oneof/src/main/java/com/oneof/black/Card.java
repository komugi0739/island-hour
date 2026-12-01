package com.oneof.black;

public class Card {
    public static enum Suit{
        SPADE("♤", "black"),
        HEART("♡", "red"),
        CLOVER("♧", "black"),
        DIAMOND("♢", "red"),
        JOKER_BLACK("☆", "black"),
        JOKER_RED("☆", "red");
        
        private final String mark;
        private final String color;
        
        Suit(String mark, String color){
            this.mark = mark;
            this.color = color;
        }
        
        public String getMark(){
            return mark;
        }
        public String getColor(){
            return color;
        }
    }
    
    int num;
    Suit suit;
    
    public Card(int num, Suit suit){
        this.num = num;
        this.suit = suit;
    }
    
    public String textCa(){
        String mozi = String.format("%s %s", suit.getMark(), num);
        return mozi;
    }
}
