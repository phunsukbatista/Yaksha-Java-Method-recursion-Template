package com.yaksha.assignment;

public class Recursion {

	public static void main(String[] args) {
		// **Demonstrating Recursion**

		// Task 1: Calling a method that demonstrates factorial calculation using
		// recursion
		int factorialResult = calculateFactorial(5);
		System.out.println("Factorial of 5: " + factorialResult);

		// Task 2: Calling a method that demonstrates Fibonacci calculation using
		// recursion
		int fibonacciResult = calculateFibonacci(6);
		System.out.println("Fibonacci of 6: " + fibonacciResult);

		// Task 3: Calling a method that demonstrates sum of numbers from 1 to N using
		// recursion
		int sumResult = calculateSum(5);
		System.out.println("Sum of numbers from 1 to 5: " + sumResult);

		// Task 4: Calling a method that demonstrates reverse a string using recursion
		String reversedString = reverseString("recursion");
		System.out.println("Reversed string: " + reversedString);
	}

	// **Demonstrating Factorial Calculation using Recursion**
	public static int calculateFactorial(int n) {
		if (n == 0 || n == 1) {
			return 1;
		} else {
			return n * calculateFactorial(n - 1);
		}
	}

	// **Demonstrating Fibonacci Calculation using Recursion**
	public static int calculateFibonacci(int n) {
		if (n <= 1) {
			return n;
		} else {
			return calculateFibonacci(n - 1) + calculateFibonacci(n - 2);
		}
	}

	// **Demonstrating Sum of Numbers using Recursion**
	public static int calculateSum(int n) {
		if (n == 1) {
			return 1;
		} else {
			return n + calculateSum(n - 1);
		}
	}

	// **Demonstrating String Reversal using Recursion**
	public static String reverseString(String str) {
		if (str.isEmpty()) {
			return str;
		} else {
			return reverseString(str.substring(1)) + str.charAt(0);
		}
	}
}
