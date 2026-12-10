package com.oneof.RPG;

import java.util.ArrayDeque;
import java.util.Queue;

import static com.oneof.Tools.log;

//以下AI産。しかしながらにしてコメントアウトは全部俺です。勉強熱心じゃろ？
class Log{
    private static final Queue<String> queue = new ArrayDeque<>(); //Stack(積み重ねList)もこの右辺で◯。offer・pollかpush・popかは型(左辺)で定まる
    
    public static void input(String text){
        synchronized(queue){ //←これはDeque等のデフォルトメソッド。Queueはスレッド間で共有しがちだから、勝手に変更されないように〜だとか。へぇ〜万年1人な俺にとってはいらないね！まあ俺が社会出た時用に癖付けはしときますけど...
            queue.add(text);
        }
    }
    
    public static void flush(long ms){
        while(true){ //←jsでは許されない芸当をそつなくこなすJava先輩！そこに痺(死亡)(心臓麻痺)
            String next;
            
            synchronized(queue){
                next = queue.poll(); //Queue専用。サイショノを消して取得
            }
            if(next == null) break;
            
            log(next);
            
            try{
                Thread.sleep(ms);
            }catch(InterruptedException e){
                //sleepとかBlockingQueueとかは「スレッドの割り込み」で簡単に死ぬので、基本try-catch必須だって。きしょいね。
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}