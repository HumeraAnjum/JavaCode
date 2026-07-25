package org.java;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Arrays {
    public static void main(String[] args) {

        //jagged array
        int num[][] = new int[3][];

        num[0] = new int[4];
        num[1] = new int[9];
        num[2] = new int[6];


        for (int i = 0; i < num.length; i++){
            for (int j = 0; j< num[i].length; j++){
                num[i][j] = (int)(Math.random() * 10);
                System.out.println(num[i][j] + " ");
            }
        }
        //enhanced for loop. we dont need to maintain the size anywhere
        for( int[] n : num)
        {
            for(int m : n){
                System.out.print(m + " ");
            }
            System.out.println();
        }


    }
}