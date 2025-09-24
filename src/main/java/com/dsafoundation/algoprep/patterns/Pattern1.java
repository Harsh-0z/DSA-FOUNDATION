package com.dsafoundation.algoprep.patterns;

// print N "*" in a single row.

//n=4   ****


import java.util.Scanner;

public class Pattern1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){
            System.out.print("*");
        }
    }

}
