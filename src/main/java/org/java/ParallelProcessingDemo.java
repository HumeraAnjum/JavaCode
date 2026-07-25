package org.java;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
A Parallel Stream in Java is a type of stream that processes elements
concurrently using multiple threads, leveraging multi-core processors to
improve performance. It is part of the Java Stream API and is built on the
Fork/Join framework.
➢ Divides the stream into multiple parts and processes them simultaneously.
➢ Uses multiple threads to execute operations in parallel.
➢ Can be created using:
1. collection.parallelStream() – Creates a parallel stream from a collection.
2. stream.parallel() – Converts a sequential stream into a parallel stream.
➢ Order of execution is not guaranteed due to concurrent processing.
➢ May improve performance for large datasets but may have overhead for small
collections.
➢ Not thread-safe for shared mutable state, requiring synchronization in such cases.
 */
public class ParallelProcessingDemo {

    public static void main(String[] args){
        List<Integer> nums = new ArrayList<>();
        int counts = 1000;
        Random ran = new Random();
        for(int i = 0; i <= counts; i++){
            nums.add(ran.nextInt(100));
        }
        long seqStartTime = System.currentTimeMillis();
        int sumSeq = nums.stream()
                .map( i -> {
                    try {
                        Thread.sleep(1);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return i*2;
                } )
                .mapToInt(i -> i)//similar to reduce which transforms the values  i.e. reduce(0, (c,e) -> c+e). i->i will take an integer value can convert it to stream
                .sum();//maptostream has this method called sum which will add up all the values in stream.
        long seqEndTime = System.currentTimeMillis();

        long paraStartTime = System.currentTimeMillis();
        int sumPara = nums.parallelStream()
                .map( i -> {
                    try {
                        Thread.sleep(1);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return i*2;
                } )
                .mapToInt(i -> i)
                .sum();
        long paraEndTime = System.currentTimeMillis();

        System.out.println("sumSeq : "+ sumSeq + "\n" +  "sumPara : " +sumPara);
        System.out.println("Total time taken for sequential execution: " +  (seqEndTime - seqStartTime) + " ms");
        System.out.println("Total time taken for parallel executionL " + (paraEndTime - paraStartTime) + " ms");


    }

}
