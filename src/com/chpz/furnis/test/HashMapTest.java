package com.chpz.furnis.test;

import java.util.HashMap;

public class HashMapTest {

    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        map.put("k1", "v1");
        System.out.println(map);
        map.clear();
        System.out.println(map);
        System.out.println(map == null);
        System.out.println(map.size());
        System.out.println(map.isEmpty());
    }
}
