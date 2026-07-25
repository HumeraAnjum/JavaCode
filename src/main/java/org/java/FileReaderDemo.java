package org.java;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReaderDemo {

    public static void main(String[] args) throws IOException {
        String filePath = "C:\\Users\\DELL\\OneDrive\\Desktop\\Humera\\Java\\Test.txt";
        FileWriter writer = null;
        File file1 = new File(filePath);
        FileReader reader = null;
        try{

            reader = new FileReader(file1);
            char ch[] = new char[(int)file1.length()];//size of array is based on the no of characters in array
            reader.read(ch);//all data in the file reader gets stored in the array
            for(char characters: ch){
                System.out.println(characters);
            }

        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
        finally{
            if(writer!=null)
                writer.close();
            if(reader!=null)
                reader.close();;
        }

    }
}
