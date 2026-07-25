package org.java;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

//we have filetered out even numbers from the List and then sorted them using stream.sorted().
public class SortedStreamDemo {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(67, 98, 26, 37, 50);
        Stream<Integer> stream = nums.stream()
                .filter(n -> n%2 ==0)
                //.sorted(); //natural order
                .sorted(Comparator.reverseOrder()); //reverse order
        stream.forEach(System.out::println);
    }
}
