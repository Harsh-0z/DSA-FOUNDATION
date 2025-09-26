package com.dsafoundation.algoprep.problemsolving;

import java.util.Scanner;

public class Floor_sqrtofN {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

       int ans =0 ;
       int i=1;

       while(i*i<=n){    // no of iterations is root(N).
           ans =i;
           i++;
       }

        System.out.println(ans);

    }
}
