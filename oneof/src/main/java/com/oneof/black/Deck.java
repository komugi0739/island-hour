package com.oneof.black;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.oneof.Tools.log;


public class Deck{
    private final List<Card> deck = new ArrayList<>();
    
    public Deck(){
        reload();
    }
    
    public void reload(){
        deck.clear(); //deck.length = 0 と同義
        int max = 13;
        for(Card.Suit suit : Card.Suit.values()){
            if(suit == Card.Suit.JOKER_BLACK || suit == Card.Suit.JOKER_RED) continue;
            
            for(int i=1; i<=max; i++){
                deck.add(new Card(i, suit));
            }
        }
        deck.add(new Card(0, Card.Suit.JOKER_BLACK));
        deck.add(new Card(0, Card.Suit.JOKER_RED));
        
        //かんせい！
        System.out.println(deck.stream().map(a -> a.textCa()).toList());
    }
    
    public int maisue(){
        return deck.size();
    }
    public List<Card> zenbu(){
        return deck;
    }
    public void shuffle(){
        Collections.shuffle(deck); //←破壊的らしい
    }
    
    public Card draw(){
        if(deck.isEmpty()){
            log("ごめんもう山札ないっす");
            return null;
        }
        
        Card card = deck.removeLast();
        return card;
    }
    public Card draw(Map<String, Object> snipe){
        log("狙う時");
        return null;
    }
}
