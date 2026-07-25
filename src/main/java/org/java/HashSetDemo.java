package org.java;

import java.util.HashSet;
import java.util.Set;

// create an hashset to show how hashset works
//The add() method is used to insert elements into the set. If an element already
//exists in the set, it will not be added again (no duplicates are allowed
public class HashSetDemo {

    public static void main(String[] args){

        Set<Integer> sets = new HashSet<>();
        sets.add(100);
        sets.add(90);
        sets.add(250);
        sets.add(100);

        System.out.println("printing the elements from hashset directly using toString() : " + sets);
        System.out.println("printing the elements from hashset using enhanced for loop ");
        for( Integer nums : sets){
            System.out.println(nums);
        }
        //The output may not appear in the order in which the elements were
        //added. This is because HashSet does not maintain insertion order.
        //Duplicate values (82) are removed automatically as Set Supports only
        //Unique values
    }

}
