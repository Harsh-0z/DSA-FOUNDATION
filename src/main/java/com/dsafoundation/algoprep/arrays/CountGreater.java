package com.dsafoundation.algoprep.arrays;
//Given N array elements , count total no of elements having at least 1 element greater than itself.


import java.util.Scanner;
//solution --> if we want to count the no of elements that have at least 1 greater element than
//we have to count the no of max element and remove it from the length of the array .

public class CountGreater {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt();
        }

        int count = countgreater(arr);

        System.out.println("no of element that have one greater element is :"+count );





    }
    public static int countgreater(int[] arr) {
        int max = arr[0];
        for(int i:arr){
            if(i>max){
                max=i;
            }
        }

        int max_count =0;
        for(int i:arr){
            if(i==max){
                max_count++;
            }
        }

        return arr.length-max_count;

    }
}
