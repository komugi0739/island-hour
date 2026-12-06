package com.oneof.RPG;

import java.util.HashMap;
import java.util.Map;

public interface Buff_func{
    abstract Buff.Result execute(Buff buff, Human who, Human are, Map<String, Object> data);
    default Buff.Result execute(Buff buff, Human who, Human are){
        Map<String, Object> map = new HashMap<>();
        return execute(buff, who, are, map);
    }
}

// https://chatgpt.com/share/6b157d76-40f8-83ee-a5cc-fcc861341413