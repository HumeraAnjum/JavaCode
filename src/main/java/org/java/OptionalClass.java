package org.java;

import java.util.List;
import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Stream;

public class OptionalClass {
    public static void main(String[] args){
        List<String> nums = Arrays.asList("Laxmi","Neha","Vijaya","Parvathy","Nithya");
        String mystream = nums.stream()
                .filter( x-> x.contains("z"))
                .findFirst()
                .orElse("not found");
        //printing the found element
        //Suppose no name in the list contains the letter “x”, then stream returns an empty
        //Optional, and calling .get() on an empty Optional causes NoSuchElementException.
        //System.out.println(mystream.get());
        //System.out.println(mystream.orElse("Not found in string"));
        System.out.println(mystream);
    }
}
