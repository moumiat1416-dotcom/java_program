package hello;

import java.util.Scanner;

public class Duplicate {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		
		int a[]= {21,22,23,24,25,26,26,28,30,30};
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]==a[j]) {
					System.out.println("Duplicate="+a[i]);
				}
			}
		}
	}

}
