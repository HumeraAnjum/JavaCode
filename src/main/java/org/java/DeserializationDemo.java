package org.java;

import java.io.*;


public class DeserializationDemo {


    public static void main(String[] args){

        try {
            FileInputStream fod = new FileInputStream("C:\\Users\\DELL\\OneDrive\\Desktop\\Humera\\Java\\Serializable.txt");
            BufferedInputStream bof = new BufferedInputStream(fod);
            ObjectInputStream inputStream = new ObjectInputStream(bof);
            Student student = (Student) inputStream.readObject();
            student.display();
            System.out.println("please check the input stream to read data from text file now");
            bof.close();
            fod.close();

        } catch (FileNotFoundException | ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}