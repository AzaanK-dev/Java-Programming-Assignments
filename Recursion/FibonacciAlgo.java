// QUESTION 1: Fibonacci algorithm

import java.util.Scanner;           
public class FibonacciAlgo {
    public static int fib(int n) {
        if (n == 0) return 1;
        else if (n == 1) return 1;
        else return fib(n - 1) + fib(n - 2);
    }
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        System.out.print("Enter how many Fibonacci numbers to print: ");
        int n = read.nextInt();

        System.out.println("First " + n + " Fibonacci numbers:");
        for (int i = 0; i < n; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
        read.close();
    }
}