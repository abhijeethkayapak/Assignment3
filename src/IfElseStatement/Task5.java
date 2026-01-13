package IfElseStatement;

import java.util.Scanner;


public class Task5 {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		System.out.print("Enter the integer: ");
		int integer = read.nextInt();
		
		for(int i = 1;integer >= i; i++) {
			System.out.print(i +  " ");
		}

	}
}
