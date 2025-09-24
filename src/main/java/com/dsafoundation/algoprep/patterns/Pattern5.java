package com.dsafoundation.algoprep.patterns;

import java.util.Scanner;

public class Pattern5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        int nst  =(n/2)+1;
        int nsp=1;


        for(int i=1;i<=n;i++){
            //nst
            for(int j=1;j<=nst;j++){
                System.out.print("*");
            }

            //nsp
            for(int j=1;j<=nsp;j++){
                System.out.print(" ");
            }

            //nst
            for(int j=1;j<=nst;j++){
                System.out.print("*");
            }

            if(i<=n/2){
                nsp+=2;
                nst--;
            }else{
                nsp-=2;
                nst++;
            }
            System.out.println();


        }


    }

}
