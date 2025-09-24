package com.dsafoundation.algoprep.patterns;
//print the diamond pattern
//     *       n=5
//    ***
//   *****
//    ***
//     *


import java.sql.SQLOutput;
import java.util.Scanner;

public class Pattern4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();


        int nst = 1;
        int nsp =n/2;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=nsp;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=nst;j++){
                System.out.print("*");
            }
            if(i<=n/2){
                nst+=2;
                nsp--;
            }else{
                nst-=2;
                nsp++;
            }
            System.out.println();
        }
        System.out.println(5/2);
    }
}
