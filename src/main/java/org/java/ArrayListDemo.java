package org.java;

import java.util.ArrayList;
import java.util.List;

// create an arraylist to store integers and also include duplicates.
//check if the order of insertion is maintained while retrieving the list using an enhanced for loop
//List is the interface from which we can create a class arraylist which has many methods which supports operations
//like adding, sorting, and inserting and fetching elements based on index
public class ArrayListDemo {
    public static void main(String[] args){

        List<Integer> num = new ArrayList<Integer>();
        num.add(100);
        num.add(90);
        num.add(250);
        num.add(100);

        System.out.println("printing the elements from arraylist directly using toString()" + num);
        for( Integer nums : num){
            System.out.println("printing the elements from arraylist using enhanced for loop " +nums);
        }

//In the above example, duplicate elements (100) are allowed. However, if you
//need to store unique values where duplicates are not permitted, the Set interface
//is the appropriate choice

    }

}
