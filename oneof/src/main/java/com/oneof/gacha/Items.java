package com.oneof.gacha;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class Items{
    public record Item(String name, int rare){}
	public record ItemCatalog<Item>(){}
 
	public Items(){
        reload();
    }
    
    public List<Item> reload(){
        ObjectMapper mapper = new ObjectMapper();
        try(InputStream in = List.class.getResourceAsStream("/jsons/items.json")){
            ItemCatalog catalog = mapper.readValue(in, ItemCatalog.class);
            return catalog.items();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

//以下AIによるもののコピペ。以下をいただく感じ。そしたら消す
//import com.fasterxml.jackson.databind.ObjectMapper;
//import java.io.InputStream;
//import java.util.List;
//
//public class ItemLoader {
//  public record Item(String id, String name, int atk, boolean stackable, List<String> tags) {}
//  public record ItemCatalog(int version, List<Item> items) {}
//
//  public static void main(String[] args) throws Exception {
//    ObjectMapper mapper = new ObjectMapper();
//    try (InputStream in = ItemLoader.class.getResourceAsStream("/jsons/items.json")) {
//      ItemCatalog catalog = mapper.readValue(in, ItemCatalog.class);
//      System.out.println(catalog.items().get(0).name());
//    }
//  }
//}