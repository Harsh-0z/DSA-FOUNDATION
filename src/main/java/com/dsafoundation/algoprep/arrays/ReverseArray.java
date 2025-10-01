package com.dsafoundation.algoprep.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = s.nextInt();
        }

        int[] ans = reverseArray(arr);

        System.out.println(Arrays.toString(ans));



    }
    //reverse array function
    public static int[] reverseArray(int[] arr){
        int sp=0;
        int ep=arr.length-1;

        while(sp<ep){
            int temp = arr[sp];
            arr[sp] = arr[ep];
            arr[ep] = temp;
            sp++;
            ep--;
        }
        return arr;
    }
}
