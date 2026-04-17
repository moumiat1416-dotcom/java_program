package hello;

import java.util.Scanner;

public class Playing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a value:");
		int value=s.nextInt();
		if(value==1) {
			System.out.println("You can go out and play");
		}
		else {
			System.out.println("You cannot go out and play");
		}

	}

}
