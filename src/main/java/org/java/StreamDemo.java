package org.java;

import java.util.List;
import java.util.Arrays;
import java.util.stream.Stream;
//Limitations of for loop & enhanced for loop:
//➢ Verbose Code – Requires explicit iteration and condition checks, making the code
//longer and less readable.
//➢ Manual Filtering & Transformation – Needs extra logic for filtering and modifying
//data, while Streams handle it directly.
//➢ No Built-in Reduction – Summing or aggregating values requires manual
//accumulation.
//➢ Sequential Execution – Loops run sequentially by default, whereas Streams support
//parallel execution easily.
//➢ No Internal Optimization – Streams optimize execution with lazy evaluation, but
//loops process data immediately.

public class StreamDemo {
    public static void main(String[] args){
        List<Integer> nums = Arrays.asList(2,3,4,5,6,7,8);

        Stream<Integer> s1 = nums.stream().filter(n-> n%2 ==0);
        Stream<Integer> s2 = s1.map( n -> n*2);
        int result = s2.reduce(0, (c,e) -> c+e);
        System.out.println(result);

        int sum = nums.stream() //stream() – Converts the list into a stream for processing
                .filter(n-> n %2 == 0) //filter(n -> n % 2 == 0) – Filters out only even numbers.
                .map(n -> n * 2)//map(n -> n * 2) – Doubles each filtered number.
                .reduce(0, Integer :: sum); //reduce(0, Integer::sum) – Accumulates the transformed numbers into a sum. here identity is initial value which was defaulted to 0. So Java internally treats this as:(a, b) -> Integer.sum(a, b)
                //How reduce() uses it
        //
        //Suppose you have:
        //
        //List<Integer> numbers = List.of(2, 3, 4, 5);
        //
        //int sum = numbers.stream()
        //                 .reduce(0, Integer::sum);
        //
        //Internally, reduce() executes something like:
        //
        //result = Integer.sum(0, 2);   // 2
        //result = Integer.sum(2, 3);   // 5
        //result = Integer.sum(5, 4);   // 9
        //result = Integer.sum(9, 5);   // 14
        System.out.println(sum);
    }
}

//        int sum = 0;
//        for(int n : nums){
//            if(n%2==0){
//                n = n*2;
//            }
//            sum = sum+n;
//        }
//        System.out.println(sum);
//        nums.forEach(n -> System.out.println("The list of numbers : "+ n));
