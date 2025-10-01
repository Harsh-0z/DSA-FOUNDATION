package com.dsafoundation.algoprep.arrays;

import java.util.Scanner;

public class SwapIndexes {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = scn.nextInt();
        }
        int idx1 = scn.nextInt();// taking the first index
        int idx2 = scn.nextInt();//taking the second index

        //swap the two index and print it
        int temp = arr[idx1];
        arr[idx1] = arr[idx2];
        arr[idx2] = temp;

        //print the swapped array
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
