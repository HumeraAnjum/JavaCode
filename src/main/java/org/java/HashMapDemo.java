package org.java;

import java.util.HashMap;
import java.util.Map;


//HashMap: Allows null keys and values, and is not synchronized (not thread-safe).
//Hashtable: Does not allow null keys or values, and is synchronized (thread-safe).
public class HashMapDemo {
    public static void main(String[] args){
        Map<String,Integer> maps = new HashMap<>();
        maps.put("Humera",100);
        maps.put("Irfan",400);
        maps.put("Azeem",700);
        maps.put("Asher",500);
        maps.replace("Asher",180);
        maps.putIfAbsent("Humera",800);
        maps.put(null,null);
        System.out.println(maps.entrySet()); //Returns a Set view of the mappings contained in this map.
                System.out.println(maps.keySet()); //Returns a Set view of the keys contained in this map.
        for(String key : maps.keySet()){
            System.out.println("marks of various students are " + key + ":" + maps.get(key));
        }
        //Handling Duplicate Keys: If you add a key that already exists in the
        //map, the new value will replace the old value.
        //To separate keys and values or iterate through the map, you can use a for-each
        //loop with methods like keySet() to get all keys
        //The keySet() method retrieves only the keys from the map, and we use
        //the get() method to get corresponding values.
    }
}
