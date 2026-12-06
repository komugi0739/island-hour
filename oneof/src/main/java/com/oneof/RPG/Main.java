package com.oneof.RPG;

import static com.oneof.Tools.log;

public class Main {
    void main(String[] args){
        log("起動！");
        
        Engine upperEngine = new Engine();
        upperEngine.start();
    }
}
