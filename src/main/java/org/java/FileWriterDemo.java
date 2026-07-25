package org.java;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo {
    public static void main(String[] args) throws IOException {
        String filePath = "C:\\Users\\DELL\\OneDrive\\Desktop\\Humera\\Java\\Test.txt";
        java.io.FileWriter writer = null;
        File file1 = new File(filePath);
        try{
            writer = new FileWriter(file1);
            if(!file1.exists()){
                boolean status= file1.createNewFile();
                System.out.println("New file created: "+ status);
            }
            writer.write("Java");
            writer.write("\n");
            writer.write(89);
            writer.write("\n");
            writer.write(67);
            writer.write("\n");
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
        finally{
            if(writer!=null)
                writer.close();
        }

    }
}
