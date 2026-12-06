package com.oneof.gacha;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

public class Items{
    public record Item(String name, int rare){}
    
    private List<Item> items;
    
    public Items(){
        reload();
    }
    
    public List<Item> reload(){
        ObjectMapper mapper = new ObjectMapper();
        try(InputStream in = Items.class.getResourceAsStream("/jsons/items.json")){
            if(in == null) throw new RuntimeException("items.jsonが見つからないよ");
            items = mapper.readValue(in, new TypeReference<>() {
            });
            return items;
        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }
    
    public List<Item> getAll(){
        return items;
    }
    
    public Optional<Item> findByName(String name){
        return items.stream()
            .filter(a -> name.equals(a.name()))
            .findFirst();
    }
}