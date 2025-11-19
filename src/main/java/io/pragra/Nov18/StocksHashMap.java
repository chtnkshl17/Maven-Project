package io.pragra.Nov18;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class StocksHashMap {
    public static void main(String[] args) {

        HashMap<String, Integer> stocks = new HashMap<>();

        stocks.put("Tesla", 450);
        stocks.put("Google", 499);
        stocks.put("Facebook", 460);
        stocks.put("Amazon", 398);
        stocks.put("Apple", 589);

        int highestStock = 0;

        Set<Map.Entry<String, Integer>> entries = stocks.entrySet();

        for(Map.Entry<String, Integer> entry : entries){

            if(entry.getValue() > highestStock){

                highestStock = entry.getValue();
            }
        }

        System.out.println("Highest stock price: " + highestStock);

    }
}
