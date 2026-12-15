package com.oneof.RPG;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.oneof.Tools.*;

public class RanNames{
    List<Object> list = new ArrayList<>();
    public RanNames() {
        list = reload();
        System.out.println(list);
    }
    public List<Object> reload(){
        try(InputStreamReader reader = new InputStreamReader(
            Objects.requireNonNull(RanNames.class.getResourceAsStream("/jsons/ranNames.json")),
            StandardCharsets.UTF_8)){
            
            Type listType = new TypeToken<List<Object>>() {}.getType();
            return new Gson().fromJson(reader, listType);
        }
        catch(Exception e){
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    public String pickup(){
        return (String) arraySelect(list);
    }
}