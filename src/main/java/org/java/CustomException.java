package org.java;

class HumeraException extends  Exception{
    public HumeraException(String exceptionMessage){
    super(exceptionMessage); // pass message to the exception class
    }
}
public class CustomException {

    public static void main(String[] args){
        int i = 20;
        int k = 0;


        try{
            k = 18/i;
            if(k==0){
                throw new HumeraException("I have encountered an exception");
            }
        }
        catch (HumeraException e){
            k = i/1;
            System.out.println("thats the default output: " + e);
        }
        catch (Exception e){
            System.out.println("something went wrong" + e);
        }

    }
}
