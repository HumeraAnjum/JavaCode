package org.java;

class Employees<T>{
    T obj; //reference obj for class like Integer, String, Float etc..
    public Employees(T obj){
    this.obj = obj;
    }
    public void display(Object obj){
        System.out.println( "The obj of data used here : " + obj.getClass().getName());
    }
    public T getObj(){
        return obj; // return the value of the obj object
    }
}
public class GenericsDemo {
        public static void main(String[] args){
            //using generics to create an object of employee of type Integer
         Employees<Integer> employees1 = new Employees<>(100);
         employees1.display(100);
         Integer empNumber = employees1.getObj();
         System.out.println(empNumber);
            //using generics to create an object of employee of type String
         Employees<String> employees2 = new Employees<>("Humera");
         employees2.display("Humera");
         String employeeName = employees2.getObj();
         System.out.println(employeeName);
        }
}
