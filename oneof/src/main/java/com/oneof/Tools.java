package com.oneof;

import java.util.*;

public class Tools{
    public Tools(){
        log("これが実行されることはないよぉ～～～～");
    }
    
    public static void log(Object text, Object... args) {
        // System.out.println(text.formatted(args));
        System.out.printf((String.valueOf(text)) + "%n", args);
    }
    public static Object copy(Object moto){
        if(moto instanceof List<?>){
            List<Object> arr = new ArrayList<>();
            for(Object item : (List<?>)moto){
                arr.add(copy(item));
            }
            return arr;
        }else if(moto instanceof Map<?, ?>){
            Map<Object, Object> obj = new HashMap<>();
            for(Map.Entry<?, ?> entry : ((Map<?, ?>)moto).entrySet()){
                obj.put(entry.getKey(), copy(entry.getValue()));
            }
            return obj;
        }else{
            return moto;
        }
    }
    
    public static void delay(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    //数Aエリア
    public static long kaijou(int n){
        if(n == 0) return 1L;
        if(n == 1) return 1L;
        return n * kaijou(n-1);
    }
    public static long fibo(int n){
        if(n <= 0) return 0;
        if(n == 1) return 0;
        if(n == 2) return 1;
        
        long now;
        long a = 0, b = 1;
        for(int i=3; i<=n; i++) {
            now = a + b;
            a = b;
            b = now;
        }
        
        return b;
    }
    
    //乱数エリア
    public static int random(int min, int max){
        if(max < min){
            int kari = min;
            min = max;
            max = kari;
        }
        
        int ran = (int)(Math.random()*(max-min+1) +min);
        return ran;
    }
    public static boolean hit(int p){
        // 30を渡したら、30%の確率でtrueが帰るやつ
        if(p <= 0) return false;
        if(100 <= p) return true; //ヨーダ式大好きさ
        double hen = p/100.0;
        return Math.random() < hen;
    }
    public static int roll(int num, int max){
        //1d100 == roll(1, 100)のイメージ
        int[] arr = new int[num];
        for(int i=0; i<num; i++){
            arr[i] = random(1, max);
        }
        int sum = Arrays.stream(arr).reduce(0, Integer::sum);
        return sum;
    }
    
    public static int[] antirgb(String moto) {
        if(moto.startsWith("#")) moto = moto.substring(1);
    
        int r = Integer.parseInt(moto.substring(0, 2), 16);
        int g = Integer.parseInt(moto.substring(2, 4), 16);
        int b = Integer.parseInt(moto.substring(4, 6), 16);

        return new int[]{r, g, b};
    }
    public static String logCol(String mode, int r, int g, int b) {
        if(mode.equals("rgb")){
            String res = String.format("\u001b[38;2;%d;%d;%dm", r, g, b);
            return res;
        }
        return "";
    }
    public static String logCol(String mode, String code) {
        if(mode.equals("code")){
            int[] rgb = antirgb(code);
            String res = logCol("rgb", rgb[0], rgb[1], rgb[2]);
            return res; //ふぅぅ冗長大好きさ
        }
        return "";
    }
    public static String logCol(String mode) {
        if(mode.equals("reset")) log("\u001b[0m" + "(色をリセット\n" +
            "    public static <T> T arraySelect(List<T> array) {\n" +
            "        if (array == null || array.isEmpty()) return null;\n" +
            "        int index = (int)(Math.random()*array.size());\n" +
            "        return array.get(index);\n" +
            "    }しました)");
        return "";
    }
    
    //に似ているArrayエリア
    public static <T> T arraySelect(List<T> array){
        if(array == null || array.isEmpty()) return null;
        return array.get((int) Math.floor(Math.random() * array.size()));
    }
    public static <T> List<T> arrayShuffle(List<T> array) {
        if(array == null || array.isEmpty()) return new ArrayList<>();

        List<T> ato = new ArrayList<>(array);
        
        for(int i = ato.size() - 1; i > 0; i--){
            int i2 = (int)(Math.random() * (i+1));
            Collections.swap(ato, i, i2);
        }
        return ato;
    }
}