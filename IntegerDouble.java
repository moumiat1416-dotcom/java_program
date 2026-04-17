package hello;

import java.util.Scanner;

public class IntegerDouble {
    public static void sum(int a,double b) {
    	double result =a+b;
    	System.out.println("Sum="+result);
    }
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter an integer:");
		int x=s.nextInt();
		System.out.println("Enter a double value:");
		double y=s.nextDouble();
		sum(x,y);

	}

}
