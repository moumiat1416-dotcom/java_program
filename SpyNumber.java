package hello;

import java.util.Scanner;

public class SpyNumber {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=s.nextInt();
		int sum=0;
		int product=1;
		int digit;
		while(n>0) {
			digit =n%10;
			sum=sum+digit;
			product=product*digit;
			n=n/10;
		}
		if(sum==product) {
			System.out.println("Number is spy");
		}else {
			System.out.println("Not a spy number");
		}

	}

}
