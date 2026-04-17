package hello;

import java.util.Arrays;
import java.util.Scanner;

public class DoWhile {
	public static void main(String[] args) {
		 Scanner s=new Scanner(System.in);
		 
		int a[]=new int[20];
		int sum=0;
		System.out.println("Enter 20 integers:");
		for(int i=0;i<20;i++) {
			a[i]=s.nextInt();
		}
		
		int max=a[0];
		int min=a[0];
		
		for(int i=0;i<20;i++) {
			if(a[i]>max) {
				max=a[i];
			}
			if(a[i]<min) {
				min=a[i];
				
			}
			sum=sum+a[i];
		}
		System.out.println("Largest number="+max);
		System.out.println("Smallest number="+min);
		System.out.println("Sum of elements="+sum);
   }
}

