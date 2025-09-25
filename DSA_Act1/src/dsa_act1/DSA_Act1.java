/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dsa_act1;

import java.util.Scanner;

/**
 *
 * davexd
 */
public class DSA_Act1 {

     public static int[] insertAtPosition(int[] array, int position, int value) {
        if (position < 0 || position > array.length) {
            System.out.println("⚠ Invalid position!");
            return array;
        }

        int[] newArray = new int[array.length + 1];

      
        for (int i = array.length - 1; i >= position; i--) {
            newArray[i + 1] = array[i];
        }

       
        for (int i = 0; i < position; i++) {
            newArray[i] = array[i];
        }

       
        newArray[position] = value;

        return newArray;
    }

    
    public static int[] deleteAtPosition(int[] array, int position) {
        if (position < 0 || position >= array.length) {
            System.out.println("⚠ Invalid position!");
            return array;
        }

        int[] newArray = new int[array.length - 1];

      
        for (int i = position; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }

     
        for (int i = 0; i < newArray.length; i++) {
            newArray[i] = array[i];
        }

        return newArray;
    }

   
    public static void findMaxMin(int[] array) {
        int max = array[0];
        int min = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
            if (array[i] < min) {
                min = array[i];
            }
        }

        System.out.println(" Maximum = " + max);
        System.out.println(" Minimum = " + min);
    }

    
    public static void printArray(int[] array) {
        if (array.length == 0) {
            System.out.println("⚠ Array is empty!");
            return;
        }
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {10, 20, 30, 40, 50};

        System.out.println("Original Array:");
        printArray(arr);

      
        System.out.print("\nEnter position to insert: ");
        int posInsert = sc.nextInt();
        System.out.print("Enter value to insert: ");
        int valInsert = sc.nextInt();
        arr = insertAtPosition(arr, posInsert, valInsert);
        System.out.println("Array after insertion:");
        printArray(arr);

      
        System.out.print("\nEnter position to delete: ");
        int posDelete = sc.nextInt();
        arr = deleteAtPosition(arr, posDelete);
        System.out.println("Array after deletion:");
        printArray(arr);

        
        System.out.println("\nFinding Max and Min:");
        findMaxMin(arr);

        sc.close();
    }

}
