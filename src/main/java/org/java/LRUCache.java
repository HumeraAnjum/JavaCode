package org.java;

import java.util.*;

public class LRUCache {
    public static String LRUCache(String[] strArr) {

        List<String> varFiltersCg = new ArrayList<>();

        for (String ch : strArr) {
            if (varFiltersCg.contains(ch)) {
                varFiltersCg.remove(ch);
            } else if (varFiltersCg.size() == 5) {
                varFiltersCg.remove(0);
            }

            varFiltersCg.add(ch);
        }

        return String.join("-", varFiltersCg);
    }

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        String input = s.nextLine();
        String[] strArr = input.split(",");

        System.out.println(LRUCache(strArr));
    }
}
