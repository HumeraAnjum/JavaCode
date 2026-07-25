package org.java;

@FunctionalInterface
interface B{
    void show(int i);
}
public class LambdaExpressions {
    public static void main(String[] args){
        B obj = i -> System.out.println("inside lambda expressions : "+ i);
        obj.show(5);
    }

}
