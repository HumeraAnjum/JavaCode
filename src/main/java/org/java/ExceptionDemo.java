package org.java;

public class ExceptionDemo {
    public static void main(String[] args){
        int i = 20;
        int k = 0;


        try{
            k = 18/i;
            if(k==0){
                throw new ArithmeticException("I have encountered an exception");
            }
        }
        catch (ArithmeticException e){
            k = i/1;
            System.out.println("thats the default output: " + e);
        }
        catch (Exception e){
            System.out.println("something went wrong" + e);
        }

    }
}
