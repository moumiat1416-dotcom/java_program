package hello;


import java.util.Arrays;
import java.util.Scanner;

public class Ascending {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter your numbers:");
		int a[]= new int[7];
		for(int i=0;i<a.length;i++) {
		a[i]=s.nextInt();
	}
		Arrays.sort(a);
		System.out.println("Ascending order:");
		for(int k:a) {
			System.out.println(k);
		}

}
}