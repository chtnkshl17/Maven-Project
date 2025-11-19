package io.pragra.Nov15.Map;

import java.util.*;

public class DemoMap {

    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();
        map.put("Toronto", 5);
        map.put("Brampton", 6);
        map.put("Cambridge", 8);
        map.put("Niagra", 0);
        map.put("Mississauga", 4);

        System.out.println(map);
        map.put("Brampton", 3);
        System.out.println(map);
        map.replace("Toronto", 4);
        System.out.println(map);
        System.out.println(map.get("Cambridge"));
        map.putIfAbsent("Kitchener", 9);
        System.out.println(map);
        Set<String> cities = map.keySet();
        System.out.println(cities);
        Collection<Integer> temp = map.values();
        System.out.println(temp);

        Set<Map.Entry<String, Integer>> entries = map.entrySet();

        for (Map.Entry<String, Integer> entry : entries){
            System.out.println(entry.getKey());
        }


    }
}
