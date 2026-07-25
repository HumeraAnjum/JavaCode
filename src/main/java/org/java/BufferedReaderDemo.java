package org.java;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReaderDemo {
    public static void main(String[] args) throws IOException {
        File file2 = new File("C:\\Users\\DELL\\OneDrive\\Desktop\\Humera\\Java\\Test.txt");
        FileReader fileReader = null;
        BufferedReader bfReader = null;
        try{
            fileReader = new FileReader(file2);
            bfReader = new BufferedReader(fileReader);
            String readLine = bfReader.readLine();
            while(readLine!=null){
                System.out.println(readLine);
                readLine = bfReader.readLine();
            }

        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
        finally {
            bfReader.close();
        }
    }
}
