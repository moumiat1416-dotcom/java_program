package hello;

import java.util.Scanner;

public class BiggestDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a two-digit number:");
		int num=s.nextInt();
		int digit1=num/10;
		int digit2=num%10;
		if(digit1>digit2) {
			System.out.println("Biggest digit is:"+digit1);
		}
		else {
			System.out.println("Biggest digit is:"+digit2);
		}

	}

}
