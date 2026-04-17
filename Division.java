package hello;

import java.util.Scanner;

public class Division {

	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter a number:");
		int num=s.nextInt();
		if(num%10==0) {
			System.out.println("Number is divisible by 10");
		}
		else {
			System.out.println("Number is not divisible by 10");
		}

	}

}
