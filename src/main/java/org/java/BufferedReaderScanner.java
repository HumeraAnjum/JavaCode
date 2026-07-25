package org.java;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class BufferedReaderScanner {
    public static void main(String[] args){
        try {
            //read an input from user and we need to mention source from where we are going to read in this case it is from console
            //InputStreamReader inputStreamReader = new InputStreamReader(System.in);
            //buffered reader will give us a string
            //BufferedReader bf = new BufferedReader(inputStreamReader);
            Scanner scanner = new Scanner(System.in);
            System.out.println(" Please enter the user input : ");
            int scannerResult = scanner.nextInt();
            System.out.println(scannerResult);
            //lets parse the value to an integer and print it.
            //int reader = Integer.parseInt(bf.readLine());
            //System.out.println(reader);
            //bf.close();
        }
        catch (Exception e) {
            System.out.println("An exception had occurred while reading input from user" + e);
        }



    }


}
