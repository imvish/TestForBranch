package com.TestJavaPrograms;

public class Arrays {
    public static void main(String[] args) {

        // How to decleare an array in Java
        // DataType[] arrayName
//        int[] arrayNumbers = new int[10];
//        arrayNumbers[4] = 25;
//        arrayNumbers[0] = 10;
//        arrayNumbers[1] = 24;
//        for (int i = 0; i < arrayNumbers.length; i++) {
//            System.out.println(arrayNumbers[i]);
//        }

//        int array[] = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
//        System.out.println(array[5]);
//        for (int i=0; i<array.length; i++){
//            System.out.println(array[i]);
//        }
//        for (int i:array){
//            System.out.println(i);
//        }

//        // revers the Array
//        int array[] = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
//        for (int i = array.length - 1; i >= 0; i--) {
//            System.out.println(array[i]);
//        }
        // Sum of Array Elements
//        int [] array ={10,-20,30,40,50};
//        int sum=0;
//        for (int i=0;i<array.length; i++){
//            sum=sum+array[i];
//        }
//
//        System.out.println("Sum of Array is : " +sum);

        //------------------------------------------------------------------------------
        //Two Dimensional Array
//        int[][] twoDArray = new int[3][3];
        int[][] matrix = {
                {10, 11, 12},
                {55, 56, 57},
                {99, 100, 101}
        };
//        System.out.println(matrix[1][2]); // Accessing element at 2nd row and 3rd column
//        System.out.println(matrix[2][2]); // Accessing element at 3rd row and 3rd column

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                System.out.print(matrix[i][j] +" ");
            }
            System.out.println();
        }
    }

}



