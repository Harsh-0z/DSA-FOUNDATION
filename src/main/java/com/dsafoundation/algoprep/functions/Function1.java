package com.dsafoundation.algoprep.functions;
//factorial code o(n)
import java.util.Scanner;

 class Function1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        int factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        System.out.println(factorial);
    }
}
