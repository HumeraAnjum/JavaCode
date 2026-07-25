package org.java;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//The Comparable interface is a part of java.lang package and it provides a way to
//define the natural ordering of objects. It is a functional interface with a
//compareTo() method that must be implemented by any class whose objects are
//intended to be sorted.
class Students implements Comparable<Students>{
    Integer age;
    String name;
    Integer marks;

    @Override
    public int compareTo(Students students) {
        if( this.age > students.age) { //we are trying to compare the age of the student in the current class with the student object.
            return 1;
        }
        else{
            return -1;
        }
    }
    public Students(Integer age, String name, Integer marks){
        this.age = age;
        this.marks = marks;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Students{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getMarks() {
        return marks;
    }

    public void setMarks(Integer marks) {
        this.marks = marks;
    }
}
public class ComparableDemo {

    public static void main(String[] args){
        //if we want to specify on which logic we want to sort we can use comparator
        //if we want our class to sort it by itself then we implement comparaable and override the compareTo method and perform the sorting based on custom logic
        //The Comparator interface is used to define a custom sorting order. It is a
        //functional interface, meaning it has a single abstract method compare(), which
        //is implemented to provide sorting logic.
        //Since Comparator is a functional interface, we can use a lambda expression to
        //simplify the code
        Comparator<Students> comparator = (i,j) -> i.age > j.age ? 1 : -1; //we to give -1 if it's false so that it sorts

        List<Students> nums = new ArrayList<>();
        nums.add(new Students(20,"Humera",100));

        nums.add(new Students(16,"Irfan",100));
        nums.add(new Students(19,"Rahul",90));
        nums.add(new Students(18,"Yamen",50));
        nums.add(new Students(21,"Nail Cutter",40));

        nums.sort(comparator); //using comparator
       // Collections.sort(nums); //using comparable interface which is implemented by the Student class
        for(Students studs: nums) {
            System.out.println(studs);
        }
    }
}
