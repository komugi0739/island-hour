package com.oneof.game;

public enum Stats{
    Maxhp("", 100, 7, 13),
    Atk("", 20, 3, 6),
    Def("", 5, 3, 6),
    Maxmp("", 0, 7, 13),
    Matk("", 10, 3, 6),
    Mdef("", 0, 3, 6),
    Crla("", 3, 1, 2),
    Crdm("", 150, 10, 40),
    Crrs("", 0, 1, 3),
    Aim("", 100, 3, 6),
    Dod("", 0, 3, 6),
    Spd("", 50, 2, 4);
    
    private final String jpnm;
    private final int bas;
    private final int gMin;
    private final int gMax;
    
    //https://share.gemini.google/lGqI19f5bRvc
    //https://chatgpt.com/share/6b081f3e-b698-83ec-a86e-6342c8b6cf6e
    Stats(String jpnm, int bas, int gMin, int gMax){
        this.jpnm = jpnm;
        this.bas = bas;
        this.gMin = gMin;
        this.gMax = gMax;
    }
    
    public int getBas(){
        return bas;
    }
    
    public int getgMin(){
        return gMin;
    }
    
    public int getgMax(){
        return gMax;
    }
    
    public String getJpnm(){
        return jpnm;
    }
    
    public static int[] copyBas(){
        int[] result = new int[values().length];
        
        for(Stats stat : values()){
            result[stat.ordinal()] = stat.bas;
        }
        
        return result;
    }
}