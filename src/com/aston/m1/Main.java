package com.aston.m1;

public class Main {
    public static void main(String[] args) {

        CustomHashMap<String, String> m = new CustomHashMap<>();

        System.out.println("Putting values:");
        m.put("Test1", "blabla");
        m.put("Test2", "fdfgffd");
        m.put("Test3", "fdhdfha");
        m.put("fbsfd", "oitryk");
        m.put("krsok", "rikrtik");
        System.out.println(m);

        System.out.println("Getting value of Test2: "+m.get("Test2"));

        m.remove("Test3");
        System.out.println("Removed Test3, getting: "+m.get("Test3"));
        System.out.println(m);
    }
}