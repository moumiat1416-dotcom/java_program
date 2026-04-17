package hello;

import java.util.Scanner;

public class Exam {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter your choice:");
		int choice=s.nextInt();
		if(choice==1) {
			System.out.println("The exam will be easy");
		}
		else {
			System.out.println("The exam will be difficult");
		}

	}

}
