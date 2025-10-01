package com.dsafoundation.algoprep.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ReversePartOfArray {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int [] arr={10,20,30,40,50};
        int sp =2;
        int ep = 4;

        int [] ans = reverseArray(arr,sp,ep);
        System.out.println(Arrays.toString(ans));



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
