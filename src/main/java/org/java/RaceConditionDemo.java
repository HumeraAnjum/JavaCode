package org.java;

class Counter {
    int count;
    public synchronized void  increment(){
        count++;
    }
}

public class RaceConditionDemo {

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Runnable a1 = () ->
        {
            for (int i = 0; i < 10; i++) {
                counter.increment();
            }
        };
        Runnable a2 = () ->
        {
            for (int i = 0; i < 10; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(a1);
        Thread t2 = new Thread(a2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println(counter.count);

    }
}
