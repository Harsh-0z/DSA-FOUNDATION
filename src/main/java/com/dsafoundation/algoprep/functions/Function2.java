package com.dsafoundation.algoprep.functions;

import java.util.Scanner;

 class Function2 {
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int r = s.nextInt();
        int n_r= n-r;

        if (n < 0 || r < 0 || r > n) {
            System.err.println("Invalid input: ensure 0 ≤ r ≤ n");
            System.exit(1);
        }

        int n_fact = factorial(n);
        int r_fact = factorial(r);
        int n_rfact = factorial(n_r);

        System.out.println(n_fact);

        System.out.println(n_fact/n_rfact);

        int npr = n_fact /(r_fact*n_rfact);
        System.out.println(npr);


    }

    public static int factorial(int n){
        int ans = 1 ;

        for(int i=1;i<=n;i++){
            ans = ans*i;
        }
        return ans;
    }
}