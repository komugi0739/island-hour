package com.oneof.game;

public class Skill{
    String name;
    Func_self func;

    public Skill(String name, Func_self func) {
        this.name = name;
        this.func = func;
    }

    public int func(Human who) {
        return func.func(who);
    }
}