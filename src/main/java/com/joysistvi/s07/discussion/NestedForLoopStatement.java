package com.joysistvi.s07.discussion;

public class NestedForLoopStatement {

    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++){
            System.out.println(i);
            for (int j = 1; j <= 5; j++) {
                System.out.println("\t" + j);
            }
        }

        for (int row = 1; row <= 10; row++){
            for (int col = 1; col <= row; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
