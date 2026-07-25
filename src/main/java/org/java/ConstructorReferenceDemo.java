package org.java;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class StudentsOfIndia {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public StudentsOfIndia(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public StudentsOfIndia(){

    }

    @Override
    public String toString() {
        return "StudentsOfIndia{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
public class ConstructorReferenceDemo {
    public static void main(String[] args){
        List<String> names = Arrays.asList("Humera","Anjum","Kala","Kavita");
        List<StudentsOfIndia> students = new ArrayList<>();
//        for(String name: names){
//           students.add(new StudentsOfIndia(name));
//        }
        //Lets use stream to create student objects and pass it to list
        students = names.stream()
                        .map(StudentsOfIndia::new)// map(name -> new Student(name))//this is contructor reference which is liek method reference.
                        .toList();
        System.out.println(students);
    }
}
