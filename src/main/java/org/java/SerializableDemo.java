package org.java;

import java.io.*;

class Student implements Serializable{
    
    int IDNumber;
    String name;
    String address;

    public Student(int IDNumber, String name, String address) {
        this.address = address;
        this.name = name;
        this.IDNumber = IDNumber;
    }

    @Override
    public String toString() {
        return "Student{" +
                "IDNumber=" + IDNumber +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
    public void display(){
        System.out.println("id:" + IDNumber);
        System.out.println("name:" + name);
        System.out.println("address:" + address);
    }
}


public class SerializableDemo {


    public static void main(String[] args){
        Student student = new Student(1, "Humera","padmanababha nagar colony");
        student.display();

        try {
            FileOutputStream fod = new FileOutputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\Humera\\Java\\Serializable.txt");
            BufferedOutputStream bof = new BufferedOutputStream(fod);
            ObjectOutputStream outputStream = new ObjectOutputStream(bof);
            outputStream.writeObject(student);
            System.out.println("please check the output stream saved in the text file now");
            bof.close();
            fod.close();
            
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
