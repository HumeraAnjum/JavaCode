package org.java;

class N extends Thread{
    public void run(){
        for(int i=0;i<100;i++){
            System.out.println("inside thread A");
            try{
                Thread.sleep(8);
            }
            catch (InterruptedException ex){
                System.out.println("An exception was thrown : "+ ex);
            }
        }
    }
}
class V extends Thread{
    public void run(){
        for(int i=0;i<100;i++){
            System.out.println("inside thread B");
            try{
                Thread.sleep(8);
            }
            catch (InterruptedException ex){
                System.out.println("An exception was thrown : "+ ex);
            }
        }
    }
}
public class ThreadsDemo {
        public static void main(String[] args){
            N obj1 = new N();
            V obj2 = new V();

            //obj1.setPriority(10);
            //obj2.setPriority(5);
            obj1.run();
            obj2.run();
        }
    }

