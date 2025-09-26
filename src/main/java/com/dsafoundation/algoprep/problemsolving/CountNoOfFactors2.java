package com.dsafoundation.algoprep.problemsolving;

import java.util.Scanner;

public class CountNoOfFactors2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

        int count_no_of_factors = 0;
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                if(i*i==n){
                    count_no_of_factors++;
                }else{
                    count_no_of_factors+=2;
                }
            }
        }

        System.out.println(count_no_of_factors);


    }
}
