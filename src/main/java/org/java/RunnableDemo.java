package org.java;

class A1 implements Runnable{
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println("inside thread A1");
            try{
                Thread.sleep(8);
            }
            catch (InterruptedException ex){
                System.out.println("An exception was thrown : "+ ex);
            }
        }

    }
}

class A2 implements Runnable{
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println("inside thread A2");
            try{
                Thread.sleep(8);
            }
            catch (InterruptedException ex){
                System.out.println("An exception was thrown : "+ ex);
            }
        }

    }
}
public class RunnableDemo {

    public static void main(String[] args) {
        Runnable a1 = () ->
        {
            for (int i = 0; i < 10; i++) {
                System.out.println("inside thread a1");
                try {
                    Thread.sleep(8);
                } catch (InterruptedException ex) {
                    System.out.println("An exception was thrown : " + ex);
                }
            }
        };
        Runnable a2 = () ->
        {
            for (int i = 0; i < 10; i++) {
                System.out.println("inside thread a2");
                try {
                    Thread.sleep(8);
                } catch (InterruptedException ex) {
                    System.out.println("An exception was thrown : " + ex);
                }
            }
        };



        Thread t1 = new Thread(a1);
        Thread t2 = new Thread(a2);

        t1.start();
        t2.start();
    }

}
