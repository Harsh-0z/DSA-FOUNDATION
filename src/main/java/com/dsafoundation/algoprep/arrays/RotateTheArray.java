package com.dsafoundation.algoprep.arrays;
//Given N elements ,Rotate array from last to first by k times
//    {3,-2,1,4,6,9,8}     ,    k=3 rotate the array 3 times
//    {8,3,-2,1,4,6,9}   k=1
//    {9,8,3,-2,1,4,6}   k=2
//    {6,9,8,3,-2,1,4}   k=3

import java.util.Arrays;
import java.util.Scanner;

public class RotateTheArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int k = sc.nextInt();
        int [] arr = {10,20,30,40,50,60,70};
        int n = arr.length;
        k=k%n;
        reverseArray(arr,0,n-1);  // reverse the full array once 70,60,50,40,30,20,10
        reverseArray(arr,0,k-1);  // k-1 means 50,60,70,40,30,20,10
        reverseArray(arr,k,n-1);      // k to n-1  50,60,70,10,20,30,40

        System.out.println(Arrays.toString(arr));



    }

    public static int[] reverseArray(int[] arr,int sp,int ep){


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
