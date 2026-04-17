package hello;

import java.util.Scanner;

public class ForLoop {

	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter your tables:");
		int num=s.nextInt();
		for(int i=1; i<=10; i++) {
			System.out.println(i+"*"+num+"="+num*i);
			
		}
		}

	}


