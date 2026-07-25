package org.java;

@FunctionalInterface
interface A
{
    void show();
}

public class FunctionalInterfaceDemo {
    public static void main(String[] args){
        A obj = new A()
        {//inner class
            public void show(){
                System.out.println("inside show menthod");
            }
        };
        obj.show();

    }
}
