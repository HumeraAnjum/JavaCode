package org.java;

@FunctionalInterface
interface C {
    int add(int i, int j);
}
public class LambdaWithReturn {
    public static void main(String[] args){
        C obj = (i, j) -> i+j;

        int result = obj.add(45,67);
        System.out.println(result);
    }
}
