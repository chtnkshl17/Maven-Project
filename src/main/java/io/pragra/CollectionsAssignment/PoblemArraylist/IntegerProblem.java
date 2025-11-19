package io.pragra.CollectionsAssignment.PoblemArraylist;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Iterator;

public class IntegerProblem {
    public static void main(String[] args) {
        ArrayList<Integer> ls = new ArrayList<>();

        ls.add(10);
        ls.add(20);
        ls.add(300);
        ls.add(40);
        ls.add(50);
        ls.add(10);
        ls.add(20);
        ls.add(10);
        ls.add(20);
        ls.add(10);
        ls.add(60);


        int maxValue = 0;

        for (int i = 0; i < ls.size(); i++) {
            if (ls.get(i) > maxValue) {
                maxValue = ls.get(i);
            }
        }
        System.out.println("Maximum value in Arraylist :" + maxValue);
        System.out.println("Initial Arraylist :" + ls);

        ArrayList<Integer> ls1 = new ArrayList<>();

        for (int i = 0; i < ls.size(); i++) {
            if (!ls1.contains(ls.get(i))) {
                ls1.add(ls.get(i));
            }
        }

        System.out.println("Arraylist without duplicate values :" + ls1);


        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Apricot");
        fruits.add("Grapes");
        fruits.add("Avocado");

        int countOfStringWithA = 0;

        Iterator<String> itr = fruits.iterator();
        while (itr.hasNext()){
            String fruit = itr.next();
            if(fruit.startsWith("A")){
                countOfStringWithA =countOfStringWithA+1;
            }
        }

        System.out.println("Count of Strings starting with A :" + countOfStringWithA);







    }
}