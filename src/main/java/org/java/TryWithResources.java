package org.java;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TryWithResources {

    public static void main(String[] args) throws IOException {

        System.out.println(" please enter an input to read: ");
        //once try is over resource gets closed automatically with the help of try.
        //try with resources is a short cut to try with finally
        try(BufferedReader bf = new BufferedReader(new InputStreamReader(System.in))){
            int num = Integer.parseInt(bf.readLine());
            System.out.println(" This was teh input entered by user: "+ num);

        }
    }
}
