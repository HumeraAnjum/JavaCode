package org.java;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriterDemo {
    public static void main(String[] args) throws IOException {
        FileWriter writer = null;
        BufferedWriter bfwriter = null;
        try{
            File filePath = new File("C:\\Users\\DELL\\OneDrive\\Desktop\\Humera\\Java\\New.txt");
            writer = new FileWriter(filePath);
            bfwriter = new BufferedWriter(writer);
            writer.write("Java");
            char characters[] = {'a','d','m','k'};
            writer.write(characters);
            System.out.println("check the file path :" + filePath + " to know what data got stored");

        }
        catch(Exception e){
        System.out.println(e.getMessage());
        }
        finally {
            bfwriter.close();

        }
    }
}
