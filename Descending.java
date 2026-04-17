package hello;

import java.util.Arrays;
import java.util.Scanner;

public class Descending {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter your numbers:");
		int a[]= new int[6];
		for(int i=0;i<a.length;i++) {
			a[i]=s.nextInt();		
		}
		Arrays.sort(a);
		System.out.println("Descending order:");
		for(int k=a.length-1;k>=0;k--) {
			System.out.println(a[k]);
		}
	}

}
