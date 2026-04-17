package hello;

import java.util.Scanner;

public class CSmarks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter your Computer Science Mark:");
		int mark=s.nextInt();
		if(mark>=50) {
			System.out.println("Student has passed");
		}
		else {
			System.out.println("Student has failed");
		}

	}

}
