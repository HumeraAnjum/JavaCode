package org.java;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

//If you need a collection where the elements are both unique and
//sorted, you should use the TreeSet class. The TreeSet class
//implements the NavigableSet interface, which extends the
//SortedSet interface. As a result, elements are stored in a sorted
//manner.
public class TreeSetDemo {
    public static void main(String[] args) {

        Set<Integer> treeSets = new TreeSet<>();
        treeSets.add(100);
        treeSets.add(90);
        treeSets.add(250);
        treeSets.add(100);

        System.out.println("printing the elements from treeset directly using toString() : " + treeSets);
        System.out.println("printing the elements from treeset using enhanced for loop ");
        for (Integer nums : treeSets) {
            System.out.println(nums);
        }
        //Using iterator from iterable interface
        //The Iterable interface is the top-most interface in the Collection framework,
        //which allows for iterating over a collection. It provides the ability to traverse the
        //elements using an iterator
        Iterator<Integer> iterator = treeSets.iterator();
        System.out.println("printing the elements from treeset using iterator ");
        //when we dont know how many elements we have in loop we can go with while loop
        //we need to privide number of elements for using for loop.
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        //1. hasNext(): Checks if there are more elements in the collection.
        //2. next(): Retrieves the next element in the collection.
       }
    }
    //The output is sorted in ascending order because of the TreeSet
    //implementation.
    //• Duplicate values are not added

}
