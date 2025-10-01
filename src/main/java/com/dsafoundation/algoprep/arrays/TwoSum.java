package com.dsafoundation.algoprep.arrays;

import java.util.Scanner;
// Q  --> given n length array "arr" and an integer k ,Check if there exists a pair(i,j) such that
//arr[i]+arr[j] = k and i!=j
public class TwoSum{
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        int k = s.nextInt();
        boolean ans = twosum(arr,k);
        System.out.println(ans);
    }

    public static boolean twosum(int[]arr,int k ){
        int n = arr.length;
        // as i!=j in that case we have to start j always after the i+1
        for(int i=0;i<=n-2;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==k){
                    return true;
                }
            }
        }
        return false;

    }
}