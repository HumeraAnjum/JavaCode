package org.java;

import java.util.List;
import java.util.Arrays;
import java.util.function.Consumer;

public class ForEachDemo {
    public static void main(String[] args){
        List<Integer> nums = Arrays.asList(67,98,26,37,50);

//        Consumer<Integer> con = new Consumer<Integer>() {
//            @Override
//            public void accept(Integer integer) {
//                System.out.println(integer);
//            }
//        };
        //using lambda expression
        //Consumer<Integer> con = (Integer integer) -> System.out.println(integer);
        //we dont need to have a bracket for one variable
        Consumer<Integer> con =  integer -> System.out.println(integer);

        nums.forEach(con);
    }
}
