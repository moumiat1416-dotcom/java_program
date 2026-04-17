package hello;

import java.util.Scanner;

public class CountDigit {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter number:");
		int n,count=0;
		n =s.nextInt();
		while(n>0) {
			n=n/10;
			count++;
		}
		System.out.println(count);

	}

}
