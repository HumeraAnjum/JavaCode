package org.java;

import java.util.*;
public class ComparatorDemo {
    public static void main(String[] args){

    Comparator<Integer> comparator = new Comparator<Integer>() {
        public int compare(Integer o1, Integer o2) {
            if( o1%10 > o2%10) {// comparing the last number and ordering based on the smallest last number
                return 1;
            }
            else{
                return 0;
            }
        }
    };
    List<Integer> nums = new ArrayList<>();
    nums.add(10);
    nums.add(12);
    nums.add(13);
    nums.add(56);
    nums.add(29);
    Collections.sort(nums,comparator); //sorts elements according to natual ordering i.e ascending order
        System.out.println(nums);
    }
    //we got an outptu of [10, 12, 13, 56, 29] so the elements were sorted based on the ascending order of last number.
}
