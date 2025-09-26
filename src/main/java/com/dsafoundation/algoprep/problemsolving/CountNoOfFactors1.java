package com.dsafoundation.algoprep.problemsolving;

import java.util.Scanner;

//Count no of factors of given no n
public class CountNoOfFactors1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

        int no_of_factors = 0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                no_of_factors++;
            }
        }

        System.out.println(no_of_factors);

    }
}
